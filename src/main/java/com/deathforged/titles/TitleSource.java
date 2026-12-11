package com.deathforged.titles;

import java.util.Collection;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Where titles come from. Version 1 has one source: the dashboard on this computer, which only knows your own
 * accounts. A shared title directory (version 2, docs/TITLES_PLUGIN.md) would be a second source with the same shape.
 */
interface TitleSource
{
	/**
	 * Look up the shown titles of these players. Calls back with a map keyed by {@link Names#key(String)};
	 * players without a shown title are left out. Never blocks the calling thread.
	 */
	void lookup(Collection<String> names, Consumer<Map<String, TitleTag>> onResult, Consumer<String> onError);
}
