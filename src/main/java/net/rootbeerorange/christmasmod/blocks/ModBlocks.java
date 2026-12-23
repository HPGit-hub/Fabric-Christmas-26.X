package net.rootbeerorange.christmasmod.blocks;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.rootbeerorange.christmasmod.ChristmasMod;
import net.rootbeerorange.christmasmod.blocks.custom.GingerCropBlock;
import net.rootbeerorange.christmasmod.blocks.custom.MintBushBlock;

import java.util.function.Function;

public class ModBlocks {

    public static final Block RED_GREEN_LIGHTS = registerBlock("red_green_lights",
            properties -> new MultifaceBlock(properties
                    .noCollision().instabreak().sound(SoundType.GLASS).lightLevel(statex -> 5)));
    public static final Block YELLOW_BLUE_LIGHTS = registerBlock("yellow_blue_lights",
            properties -> new MultifaceBlock(properties
                    .noCollision().instabreak().sound(SoundType.GLASS).lightLevel(statex -> 5)));
    public static final Block BLUE_LIGHTS = registerBlock("blue_lights",
            properties -> new MultifaceBlock(properties
                    .noCollision().instabreak().sound(SoundType.GLASS).lightLevel(statex -> 5)));
    public static final Block YELLOW_LIGHTS = registerBlock("yellow_lights",
            properties -> new MultifaceBlock(properties
                    .noCollision().instabreak().sound(SoundType.GLASS).lightLevel(statex -> 5)));
    public static final Block RED_LIGHTS = registerBlock("red_lights",
            properties -> new MultifaceBlock(properties
                    .noCollision().instabreak().sound(SoundType.GLASS).lightLevel(statex -> 5)));
    public static final Block GREEN_LIGHTS = registerBlock("green_lights",
            properties -> new MultifaceBlock(properties
                    .noCollision().instabreak().sound(SoundType.GLASS).lightLevel(statex -> 5)));

    public static final Block GINGER_CROP = registerBlockWithoutBlockItem("ginger_crop",
            properties -> new GingerCropBlock(properties.noCollision().randomTicks().instabreak().sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block MINT_BUSH = registerBlockWithoutBlockItem("mint_bush",
            properties -> new MintBushBlock(properties.noCollision().randomTicks().sound(SoundType.SWEET_BERRY_BUSH)
                    .pushReaction(PushReaction.DESTROY)));



    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name), toRegister);
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name))));
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block){
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name)))));
    }


    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }


    public static void registerModBlocks() {
        ChristmasMod.LOGGER.info("Registering Mod Blocks for " + ChristmasMod.MOD_ID);
    }
}
