package net.eravern.dreadandawe.entities.entities;

import net.eravern.dreadandawe.entities.ModEntities;
import net.eravern.dreadandawe.entities.goals.DwellerSproutSummoningGoal;
import net.eravern.dreadandawe.mob_effects.ModMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class DwellerEntity extends Monster {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackingAnimationState = new AnimationState();
    public final AnimationState summoningAnimationState = new AnimationState();
    private int idleAnimationStateCooldown = 0;
    private int attackingAnimationStateCooldown = 0;
    private int summoningAnimationStateCooldown = 0;
    private static final EntityDataAccessor<Boolean> ATTACKING = SynchedEntityData.defineId(DwellerEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SUMMONING = SynchedEntityData.defineId(DwellerEntity.class, EntityDataSerializers.BOOLEAN);

    private static final float SPROUT_CHANCE = 0.3f;

    public DwellerEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new DwellerSproutSummoningGoal(this));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(4, new DwellerAttackGoal(this));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this, new Class[0])).setAlertOthers(new Class[]{DwellerEntity.class, DwellerSproutEntity.class}));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Zombie.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.FOLLOW_RANGE, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.24200000417232513)
                .add(Attributes.ATTACK_DAMAGE, 4.0)
                .add(Attributes.MAX_HEALTH, 20.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ATTACKING, false);
        builder.define(SUMMONING, false);

    }

    public boolean getAttacking() {
        return this.entityData.get(ATTACKING);
    }

    public DwellerEntity setAttacking(boolean atk) {
        this.entityData.set(ATTACKING, atk);
        return this;
    }

    public boolean getSummoning() {
        return this.entityData.get(SUMMONING);
    }

    public DwellerEntity setSummoning(boolean smn) {
        this.entityData.set(SUMMONING, smn);
        return this;
    }

    @Override
    public void die(DamageSource damageSource) {
        setAttacking(false);
        setSummoning(false);
        super.die(damageSource);
    }

    @Override
    protected int decreaseAirSupply(int currentAir) {
        return currentAir;
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.ZOMBIE_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.WOOD_HIT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.WOOD_BREAK;
    }

    public boolean doHurtTarget(@NotNull Entity entity) {
        boolean sprouting = true;
        if (super.doHurtTarget(entity)) {
            if (entity instanceof LivingEntity) {
                if (this.level().getDifficulty() == Difficulty.EASY){
                    sprouting = false;
                }
                int i = 3;
                if (this.level().getDifficulty() == Difficulty.NORMAL) {
                    i = 7;
                } else if (this.level().getDifficulty() == Difficulty.HARD) {
                    i = 15;
                }
                if (((LivingEntity) entity).hasEffect(ModMobEffects.SPROUTED)){
                    if (Objects.requireNonNull(((LivingEntity) entity).getEffect(ModMobEffects.SPROUTED)).getAmplifier() == 0){
                        ((LivingEntity)entity).addEffect(new MobEffectInstance(ModMobEffects.SPROUTED, i * 20, 1));
                    }else{
                        ((LivingEntity)entity).addEffect(new MobEffectInstance(ModMobEffects.SPROUTED, i * 20, 2));
                    }}else{
                    ((LivingEntity)entity).addEffect(new MobEffectInstance(ModMobEffects.SPROUTED, i * 20, 0));
                }
                if (sprouting){
                    if (entity.getType().is(EntityTypeTags.ZOMBIES)){
                        if (random.nextFloat() > 0.4f){
                            summonSprout(level(), entity.getX(), entity.getY(), entity.getZ());
                            if (this.level().getDifficulty() == Difficulty.HARD){
                                summonSprout(level(), entity.getX(), entity.getY(), entity.getZ());
                            }
                        }
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public static void summonSprout(Level level, double x, double y, double z){
        RandomSource random = level.getRandom();
        x += random.nextIntBetweenInclusive(-1, 1);
        z += random.nextIntBetweenInclusive(-1, 1);
        DwellerSproutEntity dwellerSprout = ModEntities.DWELLER_SPROUT.get().create(level);
        if (random.nextFloat() < SPROUT_CHANCE){
            if (level.getBlockState(new BlockPos((int) x, (int) y, (int) z)).isAir()){
                if (dwellerSprout != null) {
                    level.playSound(null, x, y, z, SoundEvents.GROWING_PLANT_CROP, SoundSource.HOSTILE);
                    dwellerSprout.moveTo(x, y, z, level.getRandom().nextFloat() * 360.0F, 0.0F);
                    level.addFreshEntity(dwellerSprout);
                }
            }
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() != null){
            if (source.getEntity().getType().is(EntityTypeTags.ZOMBIES)){
                return super.hurt(source, amount*0.5f);
            }
        }
        return super.hurt(source, amount);
    }

    @Override
    protected @NotNull AABB getAttackBoundingBox() {
        AABB boundingBox = super.getAttackBoundingBox();
        return boundingBox.inflate(0.4);
    }

    public void setupAnimationStates(){
        if (this.idleAnimationStateCooldown <= 0){
            this.idleAnimationStateCooldown = 40;
            this.idleAnimationState.start(this.tickCount);
        }else{
            --this.idleAnimationStateCooldown;
        }

        if (this.getAttacking() && attackingAnimationStateCooldown <= 0){
            this.attackingAnimationStateCooldown = 20;
            this.attackingAnimationState.start(tickCount);
        }else{
            --this.attackingAnimationStateCooldown;
        }
        if (!this.getAttacking()){
            attackingAnimationState.stop();
        }
        if (this.getSummoning() && summoningAnimationStateCooldown <= 0){
            this.summoningAnimationStateCooldown = 40;
            this.summoningAnimationState.start(tickCount);
        }else{
            --this.summoningAnimationStateCooldown;
        }
        if (!this.getAttacking()){
            summoningAnimationState.stop();
        }
    }

    public void stopAnimations(){
        idleAnimationState.stop();
        attackingAnimationState.stop();
        summoningAnimationState.stop();
    }

    @Override
    public void swing(@NotNull InteractionHand hand) {
        this.setAttacking(true);
        super.swing(hand);
    }

    @Override
    public int getCurrentSwingDuration() {
        return 20;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()){
            setupAnimationStates();
        }
        if (!this.swinging){
            setAttacking(false);
        }

    }

    static class DwellerAttackGoal extends MeleeAttackGoal {
        DwellerEntity dweller;
        public DwellerAttackGoal(DwellerEntity dweller) {
            super(dweller, 1.2, true);
            this.dweller = dweller;
        }

        @Override
        public void start() {
            super.start();
        }

        @Override
        public void stop() {
            super.stop();
        }
    }

}
