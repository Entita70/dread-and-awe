package net.eravern.dreadandawe.mob_effects;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.mob_effects.custom.ShadowedMobEffect;
import net.eravern.dreadandawe.mob_effects.custom.SproutedMobEffect;
import net.eravern.dreadandawe.particle.ModParticles;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, DreadAndAwe.MODID);

    public static final DeferredHolder<MobEffect, MobEffect> SPROUTED = MOB_EFFECTS.register("sprouted",
            () -> new SproutedMobEffect(MobEffectCategory.HARMFUL, 4597006));

    public static final DeferredHolder<MobEffect, MobEffect> SHADOWED = MOB_EFFECTS.register("shadowed",
            () -> new ShadowedMobEffect(MobEffectCategory.HARMFUL, 3342387));

    public static void registerMobEffects(IEventBus eventBus){
        MOB_EFFECTS.register(eventBus);
    }
}
