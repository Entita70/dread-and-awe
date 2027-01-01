package net.eravern.dreadandawe.mob_effects.custom;


import net.eravern.dreadandawe.damage_types.ModDamageTypes;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;


public class ShadowedMobEffect extends MobEffect{
    public ShadowedMobEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public ParticleOptions createParticleOptions(MobEffectInstance effect) {
        return super.createParticleOptions(effect);
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        Level level = livingEntity.level();
        float light = livingEntity.getLightLevelDependentMagicValue();
        if (light >= 0.2f){
            livingEntity.hurt(ModDamageTypes.create(livingEntity.getCommandSenderWorld(), ModDamageTypes.SHADOW), 1 + amplifier/2f);
        }
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        int i = 15;
        return duration % i == 0;
    }

}
