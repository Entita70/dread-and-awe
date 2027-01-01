package net.eravern.dreadandawe.entities.entities;

import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.mob_effects.ModMobEffects;
import net.eravern.dreadandawe.particle.ModParticles;
import net.eravern.dreadandawe.worldgen.dimension.effects.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class UmbralEntity extends Zombie {
    public UmbralEntity(EntityType<? extends Zombie> entityType, Level level) {
        super(entityType, level);
    }

    public static boolean checkUmbralSpawnRules(
            EntityType<UmbralEntity> umbral, ServerLevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random
    ) {
        return (checkMonsterSpawnRules(umbral, level, spawnType, pos, random) || level.getBlockState(pos.below()).is(ModBlocks.UMBRAL_GROWTH));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.FOLLOW_RANGE, 35.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23f)
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.ARMOR, 2.0)
                .add(Attributes.ATTACK_DAMAGE, 3.0)
                .add(Attributes.SPAWN_REINFORCEMENTS_CHANCE);

    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.DROWNED_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.DROWNED_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.DROWNED_DEATH;
    }

    @Override
    protected SoundEvent getStepSound() {
        return SoundEvents.DROWNED_STEP;
    }

    @Override
    protected boolean isSunSensitive() {
        return false;
    }

    @Override
    protected boolean convertsInWater() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getLightLevelDependentMagicValue() <= 0.2f){
            BlockPos pos = this.blockPosition().above();
            if (random.nextFloat() > 0.5f){
                spawnParticleCloud(level(), pos.getX(), pos.getY(), pos.getZ());
            }
        }
    }

    @Override
    public float getSpeed() {
        if (this.getLightLevelDependentMagicValue() <= 0.2f){
            if (this.isBaby()){
                return super.getSpeed() + super.getSpeed()*0.05f;
            }
            return super.getSpeed() + super.getSpeed()*0.15f;
        }
        return super.getSpeed();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.getLightLevelDependentMagicValue() <= 0.2f){
            return super.hurt(source, amount*0.8f);
        }
        return super.hurt(source, amount);
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        boolean flag = super.doHurtTarget(entity);
        if (flag && this.getMainHandItem().isEmpty() && entity instanceof LivingEntity) {
            float f = this.level().getCurrentDifficultyAt(this.blockPosition()).getEffectiveDifficulty();
            ((LivingEntity)entity).addEffect(new MobEffectInstance(ModMobEffects.SHADOWED, 80 * (int)f), this);
        }
        return flag;
    }

    @Override
    protected @NotNull ItemStack getSkull() {
        return ItemStack.EMPTY;
    }

    private void spawnParticleCloud(Level level, double x, double y, double z){
        for (int i = 0; i < level.random.nextIntBetweenInclusive(1, 3); i++){
            if (level.getBlockState(new BlockPos((int) x, (int) y, (int) z)).isAir()){
                level.addParticle(ModParticles.SHADOW.get(), true, x+getRandomValue(random), y-0.5f, z+getRandomValue(random), 0, 0, 0);
            }
        }
    }

    private double getRandomValue(RandomSource random){
        double retValue = 0+random.nextFloat()*1.5;
        if (random.nextBoolean()){
            retValue *= -1;
        }
        return retValue;
    }
}
