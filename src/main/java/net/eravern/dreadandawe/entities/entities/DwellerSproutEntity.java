package net.eravern.dreadandawe.entities.entities;

import net.eravern.dreadandawe.entities.ModEntities;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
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

public class DwellerSproutEntity extends Monster {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackingAnimationState = new AnimationState();
    private int idleAnimationStateCooldown = 0;
    private int attackingAnimationStateCooldown = 0;
    private static final EntityDataAccessor<Boolean> ATTACKING = SynchedEntityData.defineId(DwellerSproutEntity.class, EntityDataSerializers.BOOLEAN);


    public DwellerSproutEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(4, new DwellerSproutAttackGoal(this));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this, new Class[0])).setAlertOthers(new Class[]{DwellerEntity.class, DwellerSproutEntity.class}));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Zombie.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.FOLLOW_RANGE, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.29700000417232513)
                .add(Attributes.ATTACK_DAMAGE, 2.0)
                .add(Attributes.MAX_HEALTH, 6.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ATTACKING, false);
    }

    private boolean getAttacking() {
        return this.entityData.get(ATTACKING);
    }

    private DwellerSproutEntity setAttacking(boolean atk) {
        this.entityData.set(ATTACKING, atk);
        return this;
    }

    @Override
    protected @NotNull AABB getAttackBoundingBox() {
        AABB boundingBox = super.getAttackBoundingBox();
        return boundingBox.inflate(0.1);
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

    protected SoundEvent getStepSound() {
        return SoundEvents.WOOD_STEP;
    }

    public void setupAnimationStates(){
        if (this.idleAnimationStateCooldown <= 0){
            this.idleAnimationStateCooldown = 30;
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
    }

    public void stopAnimations(){
        idleAnimationState.stop();
        attackingAnimationState.stop();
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

    static class DwellerSproutAttackGoal extends MeleeAttackGoal {
        public DwellerSproutAttackGoal(DwellerSproutEntity dwellerSprout) {
            super(dwellerSprout, 1.1, true);
        }

        public boolean canUse() {
            return super.canUse();
        }

        public boolean canContinueToUse() {
                return super.canContinueToUse();
        }
    }
}
