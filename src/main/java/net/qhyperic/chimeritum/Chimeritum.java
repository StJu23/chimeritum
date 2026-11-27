package net.qhyperic.chimeritum;

import net.fabricmc.api.ModInitializer;

import net.qhyperic.chimeritum.block.ModBlocks;
import net.qhyperic.chimeritum.enchantment.ModEnchantments;
import net.qhyperic.chimeritum.enchantment.ModEnchantmentsEffects;
import net.qhyperic.chimeritum.item.ModItemGroups;
import net.qhyperic.chimeritum.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Chimeritum implements ModInitializer {
	public static final String MOD_ID = "chimeritum";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModBlocks.registerModBlocks();
		ModItems.registerModItems();
		ModEnchantmentsEffects.registerEnchantmentEffects();
	}
}
