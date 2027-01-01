package net.eravern.dreadandawe.entities.entities;


import net.eravern.dreadandawe.blocks.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;


public class ScoundrelEntity extends Monster{

    private static final EntityDataAccessor<Boolean> SHELLED = SynchedEntityData.defineId(ScoundrelEntity.class, EntityDataSerializers.BOOLEAN);

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackingAnimationState = new AnimationState();
    private int idleAnimationStateCooldown = 0;

    public ScoundrelEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
        this.goalSelector.addGoal(2, new MoveTowardsTargetGoal(this, 1.4, 48.0F));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, ScuttlerEntity.class, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
    }


    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 15.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6f)
                .add(Attributes.ARMOR, 10.0)
                .add(Attributes.MOVEMENT_SPEED, 0.15)
                .add(Attributes.ATTACK_DAMAGE, 5.0)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    public static boolean checkScoundrelSpawnRules(
            EntityType<ScoundrelEntity> scoundrel, ServerLevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random
    ) {
        return (checkMonsterSpawnRules(scoundrel, level, spawnType, pos, random)) || level.getBlockState(pos.below()).is(ModBlocks.UMBRAL_GROWTH);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SHELLED, true);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("Shelled", this.isShelled());

    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setShelled(compound.getBoolean("Shelled"));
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
    protected void playStepSound(BlockPos pos, BlockState block) {
        this.playSound(SoundEvents.SPIDER_STEP, 1.0f, 1.5f);
    }

    public boolean isShelled(){
        return this.entityData.get(SHELLED);
    }

    public ScoundrelEntity setShelled(boolean shell){
        this.entityData.set(SHELLED, shell);
        return this;
    }

    public ScoundrelEntity removeShell(){
        setShelled(false);
        Objects.requireNonNull(this.getAttribute(Attributes.ARMOR)).setBaseValue(0.0f);
        Objects.requireNonNull(this.getAttribute(Attributes.MOVEMENT_SPEED)).setBaseValue(0.25f);
        Objects.requireNonNull(this.getAttribute(Attributes.KNOCKBACK_RESISTANCE)).setBaseValue(0.0f);
        level().playSound(this, this.blockPosition(), SoundEvents.SHIELD_BREAK, SoundSource.NEUTRAL, 1.0f, 0.8f);
        return this;
    }

    public void breakShell(){
        setShelled(false);
        Objects.requireNonNull(this.getAttribute(Attributes.ARMOR)).setBaseValue(0.0f);
        Objects.requireNonNull(this.getAttribute(Attributes.MOVEMENT_SPEED)).setBaseValue(0.25f);
        Objects.requireNonNull(this.getAttribute(Attributes.KNOCKBACK_RESISTANCE)).setBaseValue(0.0f);
        level().playSound(this, this.blockPosition(), SoundEvents.SHIELD_BREAK, SoundSource.NEUTRAL, 1.0f, 0.8f);
    }

    public void growShell(){
        setShelled(true);
        Objects.requireNonNull(this.getAttribute(Attributes.ARMOR)).setBaseValue(15.0f);
        Objects.requireNonNull(this.getAttribute(Attributes.MOVEMENT_SPEED)).setBaseValue(0.15f);
        Objects.requireNonNull(this.getAttribute(Attributes.KNOCKBACK_RESISTANCE)).setBaseValue(0.6f);

    }


    public void setupAnimationStates(){
        if (this.idleAnimationStateCooldown <= 0){
            this.idleAnimationStateCooldown = 30;
            this.idleAnimationState.start(this.tickCount);
        }else{
            --this.idleAnimationStateCooldown;
        }
    }

    @Override
    public void tick() {
        if (this.level().isClientSide()){
            setupAnimationStates();
        }
        super.tick();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() != null){
            if (source.getWeaponItem() != null){
                if (source.getWeaponItem().is(ItemTags.AXES) && isShelled()){
                    breakShell();
                    return false;
                }
            }
        }
        return super.hurt(source, amount);
    }

    @Override
    protected int decreaseAirSupply(int currentAir) {
        return currentAir;
    }

    @Override
    protected @NotNull AABB getAttackBoundingBox() {
        AABB boundingBox = super.getAttackBoundingBox();
        return boundingBox.inflate(0.2);
    }

    @Override
    public void handleEntityEvent(byte state) {
        if (state == 60){
            this.attackingAnimationState.stop();
            this.attackingAnimationState.startIfStopped(this.tickCount);
        }
        else super.handleEntityEvent(state);
    }
    @Override
    public boolean doHurtTarget(Entity entity) {
        if(!level().isClientSide){
            this.level().broadcastEntityEvent(this, (byte) 60);
        }
        return super.doHurtTarget(entity);
    }

}
