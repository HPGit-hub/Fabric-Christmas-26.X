package net.rootbeerorange.christmasmod.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.rootbeerorange.christmasmod.ChristmasMod;

import java.util.function.Function;

public class ModItems {

    public static final Item JINGLE_BELL = registerItem("jingle_bell", Item::new);

    private static Item registerItem(String name, Function<Item.Properties, Item> function)
    {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name)))));
    }

    public static void registerModItems(){
        ChristmasMod.LOGGER.info("Registering Mod Items for " + ChristmasMod.MOD_ID);
    }
}
