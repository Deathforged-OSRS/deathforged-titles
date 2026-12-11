package com.deathforged.titles;

import java.util.Locale;

final class Names
{
	private Names()
	{
	}

	/** OSRS treats spaces, underscores, hyphens and non-breaking spaces in names alike, and ignores case. */
	static String key(String name)
	{
		if (name == null)
		{
			return "";
		}
		return name.replaceAll("<[^>]*>", "").replaceAll("[\\s_\\-\\u00a0]+", " ").trim().toLowerCase(Locale.ROOT);
	}
}
