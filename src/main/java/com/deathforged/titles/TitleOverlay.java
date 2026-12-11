package com.deathforged.titles;

import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.Player;
import net.runelite.api.Point;
import net.runelite.client.ui.FontManager;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayUtil;

/** Your title above your character. Drawn on your screen only. */
class TitleOverlay extends Overlay
{
	private final Client client;
	private final DeathforgedTitlesPlugin plugin;
	private final DeathforgedTitlesConfig config;

	@Inject
	TitleOverlay(Client client, DeathforgedTitlesPlugin plugin, DeathforgedTitlesConfig config)
	{
		this.client = client;
		this.plugin = plugin;
		this.config = config;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ABOVE_SCENE);
	}

	@Override
	public Dimension render(Graphics2D g)
	{
		TitleTag title = plugin.getTitle();
		Player me = client.getLocalPlayer();
		if (!config.aboveHead() || title == null || me == null)
		{
			return null;
		}
		String text = TitleFormatter.headText(title);
		if (text.isEmpty())
		{
			return null;
		}
		g.setFont(title.isBanner() ? FontManager.getRunescapeBoldFont() : FontManager.getRunescapeFont());
		Point at = me.getCanvasTextLocation(g, text, me.getLogicalHeight() + config.headHeight());
		if (at != null)
		{
			OverlayUtil.renderTextLocation(g, at, text, TitleFormatter.color(title));
		}
		return null;
	}
}
