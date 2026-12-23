package net.rootbeerorange.christmasmod;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.rootbeerorange.christmasmod.datagen.ModBlockLootTableProvider;
import net.rootbeerorange.christmasmod.datagen.ModBlockTagsProvider;
import net.rootbeerorange.christmasmod.datagen.ModModelProvider;
import net.rootbeerorange.christmasmod.datagen.ModRecipeProvider;

public class ChristmasModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
	}
}
