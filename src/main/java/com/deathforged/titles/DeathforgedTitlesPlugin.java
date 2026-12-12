package com.deathforged.titles;

import com.google.gson.Gson;
import com.google.inject.Provides;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.MessageNode;
import net.runelite.api.Player;
import net.runelite.api.events.ChatMessage;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import okhttp3.OkHttpClient;

/**
 * Shows the title you chose in your Deathforged dashboard above your head and in chat. Cosmetic and local:
 * it only draws on your own screen, reads one thing (your shown title) from the dashboard on this computer,
 * and sends nothing about the game anywhere.
 */
@Slf4j
@PluginDescriptor(
	name = "Deathforged Titles",
	description = "Shows the title you earned and chose in your Deathforged dashboard above your head and in chat. Only you see it.",
	tags = {"title", "titles", "cosmetic", "dashboard", "deathforged"}
)
public class DeathforgedTitlesPlugin extends Plugin
{
	private static final long REFRESH_SECONDS = 60;

	@Inject
	private Client client;

	@Inject
	private DeathforgedTitlesConfig config;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private TitleOverlay overlay;

	@Inject
	private ScheduledExecutorService executor;

	@Inject
	private OkHttpClient okHttpClient;

	@Inject
	private Gson gson;

	private TitleSource source;
	private ScheduledFuture<?> refreshTask;
	private volatile String myName;
	private volatile TitleTag title;

	@Provides
	DeathforgedTitlesConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(DeathforgedTitlesConfig.class);
	}

	@Override
	protected void startUp()
	{
		source = new LocalDashboardSource(okHttpClient, gson, config);
		overlayManager.add(overlay);
		refreshTask = executor.scheduleWithFixedDelay(this::refresh, 5, REFRESH_SECONDS, TimeUnit.SECONDS);
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(overlay);
		if (refreshTask != null)
		{
			refreshTask.cancel(false);
			refreshTask = null;
		}
		myName = null;
		title = null;
	}

	TitleTag getTitle()
	{
		return title;
	}

	@Subscribe
	public void onGameTick(GameTick tick)
	{
		Player me = client.getLocalPlayer();
		String name = me == null ? null : me.getName();
		if (name != null && !name.equals(myName))
		{
			myName = name;
			title = null;
			executor.execute(this::refresh);
		}
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged e)
	{
		if (e.getGameState() == GameState.LOGIN_SCREEN)
		{
			myName = null;
			title = null;
		}
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged e)
	{
		if (DeathforgedTitlesConfig.GROUP.equals(e.getGroup()))
		{
			executor.execute(this::refresh);
		}
	}

	@Subscribe
	public void onChatMessage(ChatMessage e)
	{
		TitleTag t = title;
		String me = myName;
		if (t == null || me == null || !showsIn(e.getType(), config))
		{
			return;
		}
		if (!Names.key(e.getName()).equals(Names.key(me)))
		{
			return;
		}
		MessageNode node = e.getMessageNode();
		node.setName(TitleFormatter.chatName(node.getName(), t));
	}

	/** Whether your title goes on your name in this kind of chat line, per the "Where it shows" settings. */
	static boolean showsIn(ChatMessageType type, DeathforgedTitlesConfig config)
	{
		if (type == null)
		{
			return false;
		}
		switch (type)
		{
			case PUBLICCHAT:
			case MODCHAT:
				return config.publicChat();
			case FRIENDSCHAT:
				return config.friendsChat();
			case CLAN_CHAT:
				return config.clanChat();
			case CLAN_GUEST_CHAT:
				return config.guestClanChat();
			case CLAN_GIM_CHAT:
				return config.groupChat();
			default:
				return false;
		}
	}

	private void refresh()
	{
		String name = myName;
		if (name == null || source == null)
		{
			return;
		}
		source.lookup(Collections.singletonList(name),
			titles ->
			{
				if (name.equals(myName))
				{
					title = titles.get(Names.key(name));
				}
			},
			error -> log.debug("Deathforged Titles: {}", error));
	}
}
