package com.reicao.leaguecraft;

import com.reicao.leaguecraft.block.ModBlock;
import com.reicao.leaguecraft.item.ModItemGroups;
import com.reicao.leaguecraft.item.ModItems;
import com.reicao.leaguecraft.util.ModCustomTrades;
import com.reicao.leaguecraft.util.ModLootTableModifiers;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LeagueCraft implements ModInitializer {
	public static final String MOD_ID = "leaguecraft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModItems.resgisterModItems();

		ModBlock.registerModBlocks();

		ModLootTableModifiers.modifyLootTables();
		ModCustomTrades.registerCustomTrades();
	}
}