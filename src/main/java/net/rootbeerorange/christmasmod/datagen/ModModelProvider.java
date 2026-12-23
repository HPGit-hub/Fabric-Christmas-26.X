package net.rootbeerorange.christmasmod.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.rootbeerorange.christmasmod.blocks.ModBlocks;
import net.rootbeerorange.christmasmod.blocks.custom.GingerCropBlock;
import net.rootbeerorange.christmasmod.blocks.custom.MintBushBlock;
import net.rootbeerorange.christmasmod.item.ModItems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        blockModelGenerators.createMultiface(ModBlocks.RED_GREEN_LIGHTS);
        blockModelGenerators.createMultiface(ModBlocks.YELLOW_BLUE_LIGHTS);
        blockModelGenerators.createMultiface(ModBlocks.BLUE_LIGHTS);
        blockModelGenerators.createMultiface(ModBlocks.GREEN_LIGHTS);
        blockModelGenerators.createMultiface(ModBlocks.RED_LIGHTS);
        blockModelGenerators.createMultiface(ModBlocks.YELLOW_LIGHTS);

        blockModelGenerators.createCropBlock(ModBlocks.GINGER_CROP, GingerCropBlock.AGE, 0, 1, 2, 3);

        blockModelGenerators.createCrossBlock(ModBlocks.MINT_BUSH, BlockModelGenerators.PlantType.NOT_TINTED,
                MintBushBlock.AGE, 0, 1, 2 ,3);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.JINGLE_BELL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GINGERBREAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GINGERBREAD_MAN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PEPPERMINT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CANDY_CANE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.HOT_COCOA, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.EGGNOG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.APPLE_CIDER, ModelTemplates.FLAT_ITEM);
    }
}
