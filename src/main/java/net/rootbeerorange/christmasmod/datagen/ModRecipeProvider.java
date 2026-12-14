package net.rootbeerorange.christmasmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.rootbeerorange.christmasmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.MISC, ModItems.JINGLE_BELL)
                        .pattern("GGG")
                        .pattern("G G")
                        .pattern("GGG")
                        .define('G', Items.GOLD_NUGGET)
                        .unlockedBy(getHasName(Items.GOLD_NUGGET), has(Items.GOLD_NUGGET))
                        .group("bells")
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.GINGERBREAD_MAN, 4)
                        .requires(ModItems.GINGERBREAD)
                        .unlockedBy(getHasName(ModItems.GINGERBREAD), has(ModItems.GINGERBREAD))
                        .group("gingerbread")
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.CANDY_CANE, 3)
                        .pattern("P")
                        .pattern("P")
                        .pattern("P")
                        .define('P', ModItems.PEPPERMINT)
                        .unlockedBy(getHasName(ModItems.PEPPERMINT), has(ModItems.PEPPERMINT))
                        .group("candy")
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.PEPPERMINT, 4)
                        .requires(ModItems.MINT)
                        .requires(Items.SUGAR)
                        .requires(Items.DYE.red())
                        .requires(Items.DYE.white())
                        .unlockedBy(getHasName(ModItems.MINT), has(ModItems.MINT))
                        .save(output);
                shapeless(RecipeCategory.FOOD, ModItems.GINGERBREAD)
                        .requires(ModItems.GINGER)
                        .requires(Items.SUGAR)
                        .requires(Items.WHEAT)
                        .unlockedBy(getHasName(ModItems.GINGER), has(ModItems.GINGER))
                        .save(output);
            }
        };
    }


    @Override
    public String getName() {
        return "Christmas Mod Recipes";
    }
}

