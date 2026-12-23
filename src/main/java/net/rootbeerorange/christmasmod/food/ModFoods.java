package net.rootbeerorange.christmasmod.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties GINGERBREAD = new FoodProperties.Builder().nutrition(7).saturationModifier(0.4f).build();
    public static final FoodProperties GINGERBREAD_MAN = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1f).build();
    public static final FoodProperties PEPPERMINT = new FoodProperties.Builder().nutrition(5).saturationModifier(0.2f).build();
    public static final FoodProperties CANDY_CANE = new FoodProperties.Builder().nutrition(5).saturationModifier(0.2f).build();
    public static final FoodProperties MINT = new FoodProperties.Builder().nutrition(3).saturationModifier(0.5f).build();
    public static final FoodProperties GINGER = new FoodProperties.Builder().nutrition(3).saturationModifier(0.7f).build();
    public static final FoodProperties HOT_COCOA = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f).build();
    public static final FoodProperties EGGNOG = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f).build();
    public static final FoodProperties APPLE_CIDER = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f).build();

    public static final Consumable GINGERBREAD_MAN_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 100), 0.5f)).build();
    public static final Consumable CANDY_CANE_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.STRENGTH, 100), 0.5f)).build();
}
