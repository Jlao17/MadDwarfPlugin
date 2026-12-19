package com.maddwarf;

import net.runelite.api.gameval.ItemID;
import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class MadDwarfPluginTest
{
	@Test
	public void detectsDwarfItemDrop()
	{
		assertTrue(MadDwarfPlugin.isDwarfItemDrop(ItemID.KEBAB, new String("Drop")));
		assertTrue(MadDwarfPlugin.isDwarfItemDrop(ItemID.BEER, "Drop"));
	}

	@Test
	public void ignoresOtherDropsAndMenuOptions()
	{
		assertFalse(MadDwarfPlugin.isDwarfItemDrop(-1, "Drop"));
		assertFalse(MadDwarfPlugin.isDwarfItemDrop(ItemID.KEBAB, "Eat"));
		assertFalse(MadDwarfPlugin.isDwarfItemDrop(ItemID.BEER, "Take"));
		assertFalse(MadDwarfPlugin.isDwarfItemDrop(ItemID.BEER, null));
	}

	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(MadDwarfPlugin.class);
		RuneLite.main(args);
	}
}