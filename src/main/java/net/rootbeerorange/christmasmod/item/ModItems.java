package net.rootbeerorange.christmasmod.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumables;
import net.rootbeerorange.christmasmod.ChristmasMod;
import net.rootbeerorange.christmasmod.blocks.ModBlocks;
import net.rootbeerorange.christmasmod.food.ModFoods;

import java.util.function.Function;

public class ModItems {

    public static final Item JINGLE_BELL = registerItem("jingle_bell", Item::new);
    public static final Item GINGERBREAD = registerItem("gingerbread", properties -> new Item(properties
            .food(ModFoods.GINGERBREAD)));
    public static final Item GINGERBREAD_MAN = registerItem("gingerbread_man", properties -> new Item(properties
            .food(ModFoods.GINGERBREAD_MAN, ModFoods.GINGERBREAD_MAN_CONSUMABLE)));
    public static final Item PEPPERMINT = registerItem("peppermint", properties -> new Item(properties
            .food(ModFoods.PEPPERMINT)));
    public static final Item CANDY_CANE = registerItem("candy_cane", properties -> new Item(properties
            .food(ModFoods.CANDY_CANE, ModFoods.CANDY_CANE_CONSUMABLE)));
    public static final Item MINT = registerItem("mint", properties -> new BlockItem(ModBlocks.MINT_BUSH, properties
            .food(ModFoods.MINT).useItemDescriptionPrefix()));
    public static final Item GINGER = registerItem("ginger", properties -> new BlockItem(ModBlocks.GINGER_CROP,
            properties.food(ModFoods.GINGER).useItemDescriptionPrefix()));
    public static final Item MUG = registerItem("mug", Item::new);
    public static final Item HOT_COCOA = registerItem("hot_cocoa", properties -> new Item(properties
            .food(ModFoods.HOT_COCOA, Consumables.defaultDrink().build())
            .stacksTo(1)
            .usingConvertsTo(ModItems.MUG)));
    public static final Item EGGNOG = registerItem("eggnog", properties -> new Item(properties
            .food(ModFoods.EGGNOG, Consumables.defaultDrink().build())
            .stacksTo(1)
            .usingConvertsTo(ModItems.MUG)));
    public static final Item APPLE_CIDER = registerItem("apple_cider", properties -> new Item(properties
            .food(ModFoods.APPLE_CIDER, Consumables.defaultDrink().build())
            .stacksTo(1)
            .usingConvertsTo(ModItems.MUG)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function)
    {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name)))));
    }

    public static void registerModItems(){
        ChristmasMod.LOGGER.info("Registering Mod Items for " + ChristmasMod.MOD_ID);
    }
}
