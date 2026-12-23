package net.rootbeerorange.christmasmod;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.rootbeerorange.christmasmod.blocks.ModBlocks;
import net.rootbeerorange.christmasmod.creativemodetab.ModCreativeModeTabs;
import net.rootbeerorange.christmasmod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChristmasMod implements ModInitializer {
	public static final String MOD_ID = "christmasmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
