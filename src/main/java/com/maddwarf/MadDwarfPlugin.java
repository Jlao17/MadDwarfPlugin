package com.maddwarf;

import java.util.concurrent.ThreadLocalRandom;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.NPC;
import net.runelite.api.WorldView;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.MenuOptionClicked;
import net.runelite.api.events.NpcDespawned;
import net.runelite.api.gameval.ItemID;
import net.runelite.api.gameval.NpcID;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

@Slf4j
@PluginDescriptor(
	name = "Mad Dwarf"
)
public class MadDwarfPlugin extends Plugin
{
	private static final int[] DWARF_IDS = {
		NpcID.MACRO_DWARF,
		NpcID.DWARF_CITY_DRUNKEN_DWARF,
		NpcID.DWARF_CITY_DRUNKEN_KEBAB,
		NpcID.FORGET_CUTSCENE_DRUNKEN_DWARF,
		NpcID.SWAN_DRUNKENDWARF
	};
	private static final int INSULT_INTERVAL_TICKS = 8;
	private static final String[] INSULTS = Insults.getInsults();

	@Inject
	private Client client;

	private boolean insultActive;

	@Override
	protected void startUp()
	{
		insultActive = false;
		log.info("Mad Dwarf started!");
	}

	@Override
	protected void shutDown()
	{
		insultActive = false;
		log.info("Mad Dwarf stopped!");
	}

	@Subscribe
	public void onGameTick(GameTick gameTick)
	{
		if (!insultActive || client.getTickCount() % INSULT_INTERVAL_TICKS != 0)
		{
			return;
		}

		WorldView worldView = client.getTopLevelWorldView();
		if (worldView == null)
		{
			return;
		}

		for (NPC npc : worldView.npcs())
		{
			if (isDrunkenDwarf(npc.getId()))
			{
				npc.setOverheadText(INSULTS[ThreadLocalRandom.current().nextInt(INSULTS.length)]);
			}
		}
	}

	@Subscribe
	public void onNpcDespawned(NpcDespawned npcDespawned)
	{
		if (isDrunkenDwarf(npcDespawned.getNpc().getId()))
		{
			insultActive = false;
		}
	}

	@Subscribe
	public void onMenuOptionClicked(MenuOptionClicked menuOptionClicked)
	{
		if (isDwarfItemDrop(menuOptionClicked.getItemId(), menuOptionClicked.getMenuOption()))
		{
			insultActive = true;
		}
	}

	static boolean isDwarfItemDrop(int itemId, String option)
	{
		return (itemId == ItemID.KEBAB || itemId == ItemID.BEER) && "Drop".equals(option);
	}

	static boolean isDrunkenDwarf(int npcId)
	{
		for (int dwarfId : DWARF_IDS)
		{
			if (npcId == dwarfId)
			{
				return true;
			}
		}

		return false;
	}
}
