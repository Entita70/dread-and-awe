package net.eravern.dreadandawe.items.custom;

import net.eravern.dreadandawe.mob_effects.ModMobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;

import java.util.function.Supplier;

public class ModFoodProperties {
    public static Supplier<MobEffectInstance> sprouted = () -> {return new MobEffectInstance(ModMobEffects.SPROUTED, 400, 1);};

    public static final FoodProperties DWELLER_ROOT = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.1f).effect(sprouted, 0.75f).build();
    public static final FoodProperties COOKED_UMBRA_CORAL = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.5f).build();

    public static final FoodProperties RAW_ALIEN_CHOP = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.2f).build();
    public static final FoodProperties COOKED_ALIEN_CHOP = (new FoodProperties.Builder()).nutrition(7).saturationModifier(0.8f).build();

    public static final FoodProperties FARENUT = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.0f).build();
    public static final FoodProperties ROASTED_FARENUT = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.5f).build();


}
