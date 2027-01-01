package net.eravern.dreadandawe.mob_effects.custom;

import net.eravern.dreadandawe.damage_types.ModDamageTypes;
import net.eravern.dreadandawe.entities.ModEntities;
import net.eravern.dreadandawe.entities.entities.DwellerSproutEntity;
import net.eravern.dreadandawe.util.ModEntityTags;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class SproutedMobEffect extends MobEffect{
    public SproutedMobEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
    private float SPROUTING_CHANCE = 0.2f;

    @Override
    public void onMobRemoved(@NotNull LivingEntity livingEntity, int amplifier, Entity.@NotNull RemovalReason reason) {
        Level entityLevel = livingEntity.level();
        if (!livingEntity.getType().is(ModEntityTags.SPROUT_IMMUNE)){
            if (reason == Entity.RemovalReason.KILLED && !Objects.requireNonNull(livingEntity.getLastDamageSource()).is(DamageTypeTags.IS_FIRE)) {
                spawnSprouts(entityLevel, livingEntity.getX()+randomSmallDouble(entityLevel.getRandom()), livingEntity.getY()+1+randomSmallDouble(entityLevel.getRandom()), livingEntity.getZ()+randomSmallDouble(entityLevel.getRandom()), ParticleTypes.HAPPY_VILLAGER);
                this.spawnDwellerSprout(livingEntity.level(), livingEntity.getX(), livingEntity.getY(), livingEntity.getZ());
                for (int i = 0; i < amplifier; i++){
                    if (entityLevel.random.nextBoolean()){
                        this.spawnDwellerSprout(livingEntity.level(), livingEntity.getX(), livingEntity.getY(), livingEntity.getZ());
                    }
                }
            }
        }

    }


    private void spawnDwellerSprout(Level level, double x, double y, double z) {
        DwellerSproutEntity dwellerSprout = ModEntities.DWELLER_SPROUT.get().create(level);
        if (dwellerSprout != null) {
            level.playSound(null, x, y, z, SoundEvents.GROWING_PLANT_CROP, SoundSource.HOSTILE);
            dwellerSprout.moveTo(x, y, z, level.getRandom().nextFloat() * 360.0F, 0.0F);
            level.addFreshEntity(dwellerSprout);
        }
    }

    @Override
    public void onMobHurt(@NotNull LivingEntity livingEntity, int amplifier, @NotNull DamageSource damageSource, float amount) {
        super.onMobHurt(livingEntity, amplifier, damageSource, amount);
        Level level = livingEntity.level();
        if (level.random.nextFloat() < SPROUTING_CHANCE){
            spawnDwellerSprout(level, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ());
        }
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        float max = 10.0f - (1 + amplifier*2);
        if (!livingEntity.getType().is(ModEntityTags.SPROUT_IMMUNE)){
            if (livingEntity.getHealth() > max){
                if (amplifier > 1){
                    livingEntity.hurt(ModDamageTypes.create(livingEntity.getCommandSenderWorld(), ModDamageTypes.SPROUT), 1);
                }
            }
        }

        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        int i = 45 - amplifier*5;
        return i <= 0 || duration % i == 0;
    }

    public static void spawnSprouts(Level level, double x, double y, double z, ParticleOptions particleData){
        RandomSource random = level.getRandom();
        for (int i = 0; i < 60; i++){
            level.addParticle(particleData,x+randomDouble(random), y+randomYDouble(random), z+randomDouble(random), 0, 0, 0);
        }
    }


    public static double randomDouble(RandomSource random){
        double number = random.nextDouble();
        boolean negative = random.nextBoolean();
        if (number > 0.8){
            number = randomDouble(random);
        }
        if (negative){
            number = -number;
        }
        return number;
    }

    public static double randomSmallDouble(RandomSource random){
        double number = random.nextDouble();
        boolean negative = random.nextBoolean();
        if (number > 0.15){
            number = randomDouble(random);
        }
        if (negative){
            number = -number;
        }
        return number;
    }

    public static double randomYDouble(RandomSource random){
        double number = random.nextDouble();
        if (number > 0.4){
            number = randomYDouble(random);
        }
        return number;
    }
}
