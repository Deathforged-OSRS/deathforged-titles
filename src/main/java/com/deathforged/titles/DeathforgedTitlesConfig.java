package com.deathforged.titles;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Range;

@ConfigGroup(DeathforgedTitlesConfig.GROUP)
public interface DeathforgedTitlesConfig extends Config
{
	String GROUP = "deathforgedtitles";

	@ConfigSection(name = "Dashboard", description = "Your Deathforged dashboard on this computer", position = 0)
	String dashboard = "dashboard";

	@ConfigSection(name = "Where it shows", description = "Where your title appears", position = 1)
	String display = "display";

	@ConfigItem(
		keyName = "port",
		name = "Dashboard port",
		description = "The port your dashboard runs on. It is always this computer (127.0.0.1); the plugin never contacts anything else.",
		section = dashboard,
		position = 0
	)
	@Range(min = 1, max = 65535)
	default int port()
	{
		return 4310;
	}

	@ConfigItem(
		keyName = "token",
		name = "Dashboard token",
		description = "Copy it from the dashboard: Settings, RuneLite integration, Integration token (the same token that is in your Dink URL).",
		secret = true,
		section = dashboard,
		position = 1
	)
	default String token()
	{
		return "";
	}

	@ConfigItem(keyName = "aboveHead", name = "Above your head", description = "Show your title above your character", section = display, position = 0)
	default boolean aboveHead()
	{
		return true;
	}

	@ConfigItem(keyName = "headHeight", name = "Height above head", description = "How far above your character the title sits", section = display, position = 1)
	@Range(min = 0, max = 300)
	default int headHeight()
	{
		return 40;
	}

	@ConfigItem(keyName = "inChat", name = "In chat", description = "Add your title to your name in public, friends and clan chat", section = display, position = 2)
	default boolean inChat()
	{
		return true;
	}
}
