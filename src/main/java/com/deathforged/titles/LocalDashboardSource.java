package com.deathforged.titles;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import lombok.extern.slf4j.Slf4j;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/** Titles from the dashboard on this computer. Only ever contacts 127.0.0.1, and refuses redirects. */
@Slf4j
class LocalDashboardSource implements TitleSource
{
	private final OkHttpClient http;
	private final Gson gson;
	private final DeathforgedTitlesConfig config;

	LocalDashboardSource(OkHttpClient http, Gson gson, DeathforgedTitlesConfig config)
	{
		this.http = http.newBuilder().followRedirects(false).followSslRedirects(false).build();
		this.gson = gson;
		this.config = config;
	}

	@Override
	public void lookup(Collection<String> names, Consumer<Map<String, TitleTag>> onResult, Consumer<String> onError)
	{
		String token = config.token() == null ? "" : config.token().trim();
		if (token.isEmpty())
		{
			onError.accept("No dashboard token set");
			return;
		}
		if (names.isEmpty())
		{
			onResult.accept(new HashMap<>());
			return;
		}
		HttpUrl url = new HttpUrl.Builder()
			.scheme("http")
			.host("127.0.0.1")
			.port(config.port())
			.addPathSegments("api/v1/integration/titles")
			.addQueryParameter("names", String.join(",", names))
			.build();
		Request req = new Request.Builder()
			.url(url)
			.header("Authorization", "Bearer " + token)
			.header("X-Client", "deathforged-titles/0.1.0")
			.get()
			.build();
		http.newCall(req).enqueue(new Callback()
		{
			@Override
			public void onFailure(Call call, IOException e)
			{
				onError.accept("Dashboard not reachable");
			}

			@Override
			public void onResponse(Call call, Response res)
			{
				try (ResponseBody body = res.body())
				{
					if (res.code() == 401)
					{
						onError.accept("Dashboard token is wrong");
						return;
					}
					if (!res.isSuccessful() || body == null)
					{
						onError.accept("Dashboard answered " + res.code());
						return;
					}
					onResult.accept(parse(gson, body.string()));
				}
				catch (Exception e)
				{
					onError.accept("Couldn't read the dashboard's answer");
				}
			}
		});
	}

	/** {"players":[{"name":..., "title":{...}}]} to a map keyed by {@link Names#key(String)}. */
	static Map<String, TitleTag> parse(Gson gson, String json)
	{
		Map<String, TitleTag> out = new HashMap<>();
		JsonObject root = gson.fromJson(json, JsonObject.class);
		if (root == null || !root.has("players") || !root.get("players").isJsonArray())
		{
			return out;
		}
		JsonArray players = root.getAsJsonArray("players");
		for (JsonElement el : players)
		{
			if (!el.isJsonObject())
			{
				continue;
			}
			JsonObject p = el.getAsJsonObject();
			if (!p.has("name") || !p.has("title") || !p.get("title").isJsonObject())
			{
				continue;
			}
			TitleTag tag = gson.fromJson(p.get("title"), TitleTag.class);
			if (tag != null && tag.getText() != null)
			{
				out.put(Names.key(p.get("name").getAsString()), tag);
			}
		}
		return out;
	}
}
