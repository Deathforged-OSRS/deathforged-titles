package com.deathforged.titles;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import com.google.gson.Gson;
import java.awt.Color;
import java.util.Map;
import org.junit.Test;

public class TitleFormatterTest
{
	private static TitleTag tag(String text, String prefix, String suffix, String color, boolean banner)
	{
		TitleTag t = new TitleTag();
		t.setId("x");
		t.setText(text);
		t.setPrefix(prefix);
		t.setSuffix(suffix);
		t.setColor(color);
		t.setBanner(banner);
		return t;
	}

	@Test
	public void suffixTitleGoesAfterTheName()
	{
		assertEquals("Deathforged<col=c4cad3> the Reaper</col>",
			TitleFormatter.chatName("Deathforged", tag("the Reaper", "", " the Reaper", "#C4CAD3", false)));
	}

	@Test
	public void prefixTitleKeepsTheAccountIconInFront()
	{
		assertEquals("<img=2><col=8db8ff>Chef </col>Deathforged",
			TitleFormatter.chatName("<img=2>Deathforged", tag("Chef", "Chef ", "", "#8db8ff", false)));
	}

	@Test
	public void titleTextCannotInjectTags()
	{
		String out = TitleFormatter.chatName("Me", tag("x", "", " <col=ff0000>evil", "#ffffff", false));
		assertFalse(out.contains("<col=ff0000>"));
		assertFalse(TitleFormatter.headText(tag("<b>evil</b>", "", "", "#fff", false)).contains("<"));
	}

	@Test
	public void badColoursFallBackToSilver()
	{
		assertEquals("c4cad3", TitleFormatter.hex("red"));
		assertEquals(new Color(0xff6a1f), TitleFormatter.color(tag("THE DEATH FORGED", "", " THE DEATH FORGED", "#ff6a1f", true)));
	}

	@Test
	public void namesMatchLikeTheGameDoes()
	{
		assertEquals(Names.key("Iron_Man-1"), Names.key("iron man 1"));
		assertEquals("deathforged", Names.key("<img=2>Deathforged"));
	}

	@Test
	public void parsesTheDashboardAnswer()
	{
		String json = "{\"schemaVersion\":1,\"source\":\"local\",\"players\":[{\"name\":\"Deathforged\",\"title\":{\"id\":\"chef\",\"text\":\"Chef\",\"prefix\":\"Chef \",\"suffix\":\"\",\"color\":\"#8db8ff\",\"golden\":false,\"banner\":false}},{\"name\":\"bad\"}]}";
		Map<String, TitleTag> m = LocalDashboardSource.parse(new Gson(), json);
		assertEquals(1, m.size());
		assertTrue(m.containsKey("deathforged"));
		assertEquals("Chef ", m.get("deathforged").getPrefix());
		assertTrue(LocalDashboardSource.parse(new Gson(), "{}").isEmpty());
	}
}
