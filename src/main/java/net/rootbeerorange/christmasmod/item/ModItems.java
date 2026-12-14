package net.rootbeerorange.christmasmod.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.rootbeerorange.christmasmod.ChristmasMod;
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
    public static final Item MINT = registerItem("mint", properties -> new Item(properties
            .food(ModFoods.MINT)));
    public static final Item GINGER = registerItem("ginger", properties -> new Item(properties
            .food(ModFoods.GINGER)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function)
    {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name)))));
    }

    public static void registerModItems(){
        ChristmasMod.LOGGER.info("Registering Mod Items for " + ChristmasMod.MOD_ID);
    }
}
