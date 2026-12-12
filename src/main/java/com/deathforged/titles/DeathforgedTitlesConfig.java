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

	@ConfigItem(keyName = "publicChat", name = "Public chat", description = "Add your title to your name in public chat", section = display, position = 2)
	default boolean publicChat()
	{
		return true;
	}

	@ConfigItem(keyName = "friendsChat", name = "Friends chat", description = "Add your title to your name in friends chat (chat-channel)", section = display, position = 3)
	default boolean friendsChat()
	{
		return true;
	}

	@ConfigItem(keyName = "clanChat", name = "Clan chat", description = "Add your title to your name in your clan's chat", section = display, position = 4)
	default boolean clanChat()
	{
		return true;
	}

	@ConfigItem(keyName = "guestClanChat", name = "Guest clan chat", description = "Add your title to your name in a clan chat you visit as a guest", section = display, position = 5)
	default boolean guestClanChat()
	{
		return true;
	}

	@ConfigItem(keyName = "groupChat", name = "Group Ironman chat", description = "Add your title to your name in your Group Ironman group's chat", section = display, position = 6)
	default boolean groupChat()
	{
		return true;
	}
}
