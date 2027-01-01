package net.eravern.dreadandawe.potions;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.mob_effects.ModMobEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(Registries.POTION, DreadAndAwe.MODID);


    public static final Holder<Potion> SPROUTED_POTION = POTIONS.register("sprouted_potion",
            ()-> new Potion(new MobEffectInstance(ModMobEffects.SPROUTED, 2400, 0)));

    public static final Holder<Potion> STRONG_SPROUTED_POTION = POTIONS.register("strong_sprouted_potion",
            ()-> new Potion(new MobEffectInstance(ModMobEffects.SPROUTED, 2400, 1)));

    public static final Holder<Potion> LONG_SPROUTED_POTION = POTIONS.register("long_sprouted_potion",
            ()-> new Potion(new MobEffectInstance(ModMobEffects.SPROUTED, 4800, 0)));


    public static void registerPotions(IEventBus eventBus){
        POTIONS.register(eventBus);
    }
}
