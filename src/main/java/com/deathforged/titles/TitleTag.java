package com.deathforged.titles;

import lombok.Data;

/** One player's shown title, as the dashboard sends it (GET /api/v1/integration/titles). */
@Data
public class TitleTag
{
	private String id;
	/** The title words alone, e.g. "the Reaper", "Chef", "THE DEATH FORGED". */
	private String text;
	/** Exactly what goes before and after the name, spaces included. */
	private String prefix;
	private String suffix;
	/** "#rrggbb". */
	private String color;
	private boolean golden;
	/** Shown on its own (THE DEATH FORGED) rather than beside the name. */
	private boolean banner;
}
