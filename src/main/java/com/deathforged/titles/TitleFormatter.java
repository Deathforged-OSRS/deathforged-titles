package com.deathforged.titles;

import java.awt.Color;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Turns a title into chat text and colours. Pure, so it can be unit tested. */
final class TitleFormatter
{
	private static final Pattern LEADING_ICONS = Pattern.compile("^((?:<img=\\d+>)*)(.*)$", Pattern.DOTALL);
	private static final Pattern HEX = Pattern.compile("^#?([0-9a-fA-F]{6})$");
	private static final String FALLBACK = "c4cad3";

	private TitleFormatter()
	{
	}

	/** The chat name with the title around it, keeping any account icon (ironman and so on) in front. */
	static String chatName(String rawName, TitleTag t)
	{
		if (rawName == null || t == null)
		{
			return rawName;
		}
		Matcher m = LEADING_ICONS.matcher(rawName);
		String icons = "";
		String name = rawName;
		if (m.matches())
		{
			icons = m.group(1);
			name = m.group(2);
		}
		String col = hex(t.getColor());
		String prefix = clean(t.getPrefix());
		String suffix = clean(t.getSuffix());
		StringBuilder sb = new StringBuilder(icons);
		if (!prefix.isEmpty())
		{
			sb.append("<col=").append(col).append('>').append(prefix).append("</col>");
		}
		sb.append(name);
		if (!suffix.isEmpty())
		{
			sb.append("<col=").append(col).append('>').append(suffix).append("</col>");
		}
		return sb.toString();
	}

	/** The text shown above your head: the title words alone. */
	static String headText(TitleTag t)
	{
		return t == null ? "" : clean(t.getText()).trim();
	}

	static Color color(TitleTag t)
	{
		return new Color(Integer.parseInt(hex(t == null ? null : t.getColor()), 16));
	}

	/** Six hex digits, or the silver fallback. */
	static String hex(String color)
	{
		if (color != null)
		{
			Matcher m = HEX.matcher(color.trim());
			if (m.matches())
			{
				return m.group(1).toLowerCase();
			}
		}
		return FALLBACK;
	}

	/** Titles are plain words: drop anything that could act as a chat tag. */
	static String clean(String s)
	{
		return s == null ? "" : s.replace("<", "").replace(">", "");
	}
}
