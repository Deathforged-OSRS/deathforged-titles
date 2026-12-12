package com.deathforged.titles;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import net.runelite.api.ChatMessageType;
import org.junit.Test;

public class ChatPlacesTest
{
	private static final DeathforgedTitlesConfig ALL_ON = new DeathforgedTitlesConfig()
	{
	};

	@Test
	public void everyChatIsOnByDefault()
	{
		assertTrue(DeathforgedTitlesPlugin.showsIn(ChatMessageType.PUBLICCHAT, ALL_ON));
		assertTrue(DeathforgedTitlesPlugin.showsIn(ChatMessageType.MODCHAT, ALL_ON));
		assertTrue(DeathforgedTitlesPlugin.showsIn(ChatMessageType.FRIENDSCHAT, ALL_ON));
		assertTrue(DeathforgedTitlesPlugin.showsIn(ChatMessageType.CLAN_CHAT, ALL_ON));
		assertTrue(DeathforgedTitlesPlugin.showsIn(ChatMessageType.CLAN_GUEST_CHAT, ALL_ON));
		assertTrue(DeathforgedTitlesPlugin.showsIn(ChatMessageType.CLAN_GIM_CHAT, ALL_ON));
	}

	@Test
	public void eachChatCanBeTurnedOffOnItsOwn()
	{
		DeathforgedTitlesConfig noClan = new DeathforgedTitlesConfig()
		{
			@Override
			public boolean clanChat()
			{
				return false;
			}
		};
		assertFalse(DeathforgedTitlesPlugin.showsIn(ChatMessageType.CLAN_CHAT, noClan));
		assertTrue(DeathforgedTitlesPlugin.showsIn(ChatMessageType.CLAN_GUEST_CHAT, noClan));
		assertTrue(DeathforgedTitlesPlugin.showsIn(ChatMessageType.PUBLICCHAT, noClan));

		DeathforgedTitlesConfig noPublic = new DeathforgedTitlesConfig()
		{
			@Override
			public boolean publicChat()
			{
				return false;
			}
		};
		assertFalse(DeathforgedTitlesPlugin.showsIn(ChatMessageType.PUBLICCHAT, noPublic));
		assertFalse(DeathforgedTitlesPlugin.showsIn(ChatMessageType.MODCHAT, noPublic));
		assertTrue(DeathforgedTitlesPlugin.showsIn(ChatMessageType.FRIENDSCHAT, noPublic));
	}

	@Test
	public void otherMessagesNeverGetATitle()
	{
		assertFalse(DeathforgedTitlesPlugin.showsIn(ChatMessageType.PRIVATECHAT, ALL_ON));
		assertFalse(DeathforgedTitlesPlugin.showsIn(ChatMessageType.GAMEMESSAGE, ALL_ON));
		assertFalse(DeathforgedTitlesPlugin.showsIn(ChatMessageType.TRADEREQ, ALL_ON));
		assertFalse(DeathforgedTitlesPlugin.showsIn(null, ALL_ON));
	}
}
