package net.rootbeerorange.christmasmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.rootbeerorange.christmasmod.blocks.ModBlocks;
import net.rootbeerorange.christmasmod.blocks.custom.GingerCropBlock;
import net.rootbeerorange.christmasmod.blocks.custom.MintBushBlock;
import net.rootbeerorange.christmasmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        var enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        dropSelf(ModBlocks.RED_GREEN_LIGHTS);
        dropSelf(ModBlocks.YELLOW_BLUE_LIGHTS);
        dropSelf(ModBlocks.RED_LIGHTS);
        dropSelf(ModBlocks.YELLOW_LIGHTS);
        dropSelf(ModBlocks.GREEN_LIGHTS);
        dropSelf(ModBlocks.BLUE_LIGHTS);

        this.add(ModBlocks.GINGER_CROP, this.createCropDrops(ModBlocks.GINGER_CROP, ModItems.GINGER, ModItems.GINGER,
                LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.GINGER_CROP)
                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(GingerCropBlock.AGE, GingerCropBlock.MAX_AGE))));

        this.add(ModBlocks.MINT_BUSH, block -> this.applyExplosionDecay(block,
                LootTable.lootTable().withPool(LootPool.lootPool()
                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.MINT_BUSH)
                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(MintBushBlock.AGE, 3)))
                        .add(LootItem.lootTableItem(ModItems.MINT))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.MINT_BUSH)
                                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(MintBushBlock.AGE, 2)))
                        .add(LootItem.lootTableItem(ModItems.MINT))
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))))
        );
    }
}
