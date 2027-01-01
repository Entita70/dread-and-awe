package net.eravern.dreadandawe.entities.entities;

import com.mojang.serialization.Codec;
import net.eravern.dreadandawe.entities.ModEntities;
import net.eravern.dreadandawe.util.ModBiomes;
import net.eravern.dreadandawe.util.ModBlockTags;
import net.eravern.dreadandawe.util.ModItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.UUID;
import java.util.function.IntFunction;


public class ScuttlerEntity extends Animal implements NeutralMob {
    private static final EntityDimensions BABY_DIMENSIONS = ModEntities.SCUTTLER.get().getDimensions().scale(0.5F).withEyeHeight(0.665F);


    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);
    private int remainingPersistentAngerTime;
    @javax.annotation.Nullable
    private UUID persistentAngerTarget;

    private static final EntityDataAccessor<Integer> DATA_VARIANT_ID = SynchedEntityData.defineId(ScuttlerEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SHELLED = SynchedEntityData.defineId(ScuttlerEntity.class, EntityDataSerializers.BOOLEAN);

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackingAnimationState = new AnimationState();
    private int idleAnimationStateCooldown = 0;

    public ScuttlerEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
        this.goalSelector.addGoal(2, new MoveTowardsTargetGoal(this, 1.4, 48.0F));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.25, f -> f.is(ModItemTags.LICKER_FOOD), false));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.25));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this).setAlertOthers());
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, this::isAngryAt));
        this.targetSelector.addGoal(4, new ResetUniversalAngerTargetGoal<>(this, false));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
    }


    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 15.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6f)
                .add(Attributes.ARMOR, 15.0)
                .add(Attributes.MOVEMENT_SPEED, 0.20)
                .add(Attributes.ATTACK_DAMAGE, 4.0)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SHELLED, true);
        builder.define(DATA_VARIANT_ID, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("Shelled", this.isShelled());
        compound.putInt("Variant", this.getVariant().id);

    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setShelled(compound.getBoolean("Shelled"));
        this.setVariant(ScuttlerEntity.Variant.byId(compound.getInt("Variant")));
    }

    public ScuttlerEntity.Variant getVariant() {
        return ScuttlerEntity.Variant.byId(this.entityData.get(DATA_VARIANT_ID));
    }

    public void setVariant(ScuttlerEntity.Variant variant) {
        this.entityData.set(DATA_VARIANT_ID, variant.id);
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

    public static boolean checkScuttlerSpawnRules(
            EntityType<? extends ScuttlerEntity> scuttler, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random
    ) {
        boolean flag = isBrightEnoughToSpawn(level, pos);
        return level.getBlockState(pos.below()).is(ModBlockTags.LUNA_ANIMALS_SPAWN_ON) && flag;
    }

    public boolean isShelled(){
        return this.entityData.get(SHELLED);
    }

    public ScuttlerEntity setShelled(boolean shell){
        this.entityData.set(SHELLED, shell);
        return this;
    }

    public ScuttlerEntity removeShell(){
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
    protected void ageBoundaryReached() {
        super.ageBoundaryReached();
        if (this.isBaby()){
            removeShell();
        }else{
            growShell();
        }
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        ScuttlerEntity baby = ModEntities.SCUTTLER.get().create(level);
        if (baby != null && otherParent instanceof ScuttlerEntity scuttler){
            if (random.nextBoolean()){
                baby.setVariant(this.getVariant());
            }else{
                baby.setVariant(scuttler.getVariant());
            }
        }
        assert baby != null;
        return baby.removeShell();
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(ModItemTags.SCUTTLER_FOOD);
    }

    @javax.annotation.Nullable
    @Override
    public UUID getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(this.random));
    }

    @Override
    public void setRemainingPersistentAngerTime(int time) {
        this.remainingPersistentAngerTime = time;
    }

    @Override
    public int getRemainingPersistentAngerTime() {
        return this.remainingPersistentAngerTime;
    }

    @Override
    public void setPersistentAngerTarget(@javax.annotation.Nullable UUID target) {
        this.persistentAngerTarget = target;
    }

    @Override
    protected @NotNull AABB getAttackBoundingBox() {
        AABB boundingBox = super.getAttackBoundingBox();
        return boundingBox.inflate(0.2);
    }

    @Override
    public @NotNull EntityDimensions getDefaultDimensions(@NotNull Pose pose) {
        return this.isBaby() ? BABY_DIMENSIONS : super.getDefaultDimensions(pose);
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

    public enum Variant implements StringRepresentable {
        WASTES(0, "wastes"),
        TUFF(1, "tuff");

        public static final Codec<ScuttlerEntity.Variant> CODEC = StringRepresentable.fromEnum(ScuttlerEntity.Variant::values);
        private static final IntFunction<ScuttlerEntity.Variant> BY_ID = ByIdMap.continuous(ScuttlerEntity.Variant::getId, values(), ByIdMap.OutOfBoundsStrategy.CLAMP);
        final int id;
        private final String name;

        private Variant(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return this.id;
        }

        public static ScuttlerEntity.Variant byId(int id) {
            return BY_ID.apply(id);
        }

        @Override
        public @NotNull String getSerializedName() {
            return this.name;
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        Holder<Biome> biome = level.getBiome(this.blockPosition());
        if (biome.is(ModBiomes.SKYREACH)){
            this.setVariant(Variant.TUFF);
        }else{
            this.setVariant(Variant.WASTES);
        }
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }

}
