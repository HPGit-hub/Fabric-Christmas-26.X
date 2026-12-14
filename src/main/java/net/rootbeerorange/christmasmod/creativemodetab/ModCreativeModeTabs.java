package net.rootbeerorange.christmasmod.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.rootbeerorange.christmasmod.ChristmasMod;
import net.rootbeerorange.christmasmod.item.ModItems;

public class ModCreativeModeTabs {
    public static final CreativeModeTab CHRISTMAS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, "glowshroom_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.JINGLE_BELL))
                    .title(Component.translatable("tab.christmasmod.christmas"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.JINGLE_BELL);
                        output.accept(ModItems.GINGER);
                        output.accept(ModItems.GINGERBREAD);
                        output.accept(ModItems.GINGERBREAD_MAN);
                        output.accept(ModItems.MINT);
                        output.accept(ModItems.PEPPERMINT);
                        output.accept(ModItems.CANDY_CANE);

                    }).build());

    public static void registerModCreativeModeTabs() {
        ChristmasMod.LOGGER.info("Registering Creative Mode Tabs for " + ChristmasMod.MOD_ID);
    }
}




