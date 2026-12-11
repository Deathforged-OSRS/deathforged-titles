package com.deathforged.titles;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

/** `gradlew run` entry point: starts RuneLite (developer mode) with this plugin loaded. Not for your main account. */
public class DeathforgedTitlesPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(DeathforgedTitlesPlugin.class);
		RuneLite.main(args);
	}
}
