package net.eravern.dreadandawe.entities.entities;

import com.mojang.serialization.Codec;
import net.eravern.dreadandawe.entities.ModEntities;
import net.eravern.dreadandawe.entities.goals.LickSaltGoal;
import net.eravern.dreadandawe.util.ModBlockTags;
import net.eravern.dreadandawe.util.ModItemTags;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.IntFunction;

public class LickerEntity extends Animal {
    private static final EntityDimensions BABY_DIMENSIONS = ModEntities.LICKER.get().getDimensions().scale(0.5F).withEyeHeight(0.665F);

    private static final EntityDataAccessor<Boolean> LICKING = SynchedEntityData.defineId(LickerEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SALTY = SynchedEntityData.defineId(LickerEntity.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Integer> DATA_VARIANT_ID = SynchedEntityData.defineId(LickerEntity.class, EntityDataSerializers.INT);


    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationStateCooldown = 0;

    public final AnimationState lickAnimationState = new AnimationState();
    private int lickAnimationStateCooldown = 0;


    private LickSaltGoal lickSaltGoal;


    public LickerEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.lickSaltGoal = new LickSaltGoal(this);
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.8));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.25, f -> f.is(ModItemTags.LICKER_FOOD), false));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.25));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(5, this.lickSaltGoal);
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.15F);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(LICKING, false);
        builder.define(SALTY, 0);
        builder.define(DATA_VARIANT_ID, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Variant", this.getVariant().id);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setVariant(Variant.byId(compound.getInt("Variant")));
    }

    public Variant getVariant() {
        return Variant.byId(this.entityData.get(DATA_VARIANT_ID));
    }

    public void setVariant(Variant variant) {
        this.entityData.set(DATA_VARIANT_ID, variant.id);
    }


    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(ModItemTags.LICKER_FOOD);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.COW_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.AXOLOTL_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState block) {
        this.playSound(SoundEvents.SNIFFER_STEP, 0.10F, 0.8F);
    }
    public void setupAnimationStates(){
        if (this.idleAnimationStateCooldown <= 0){
            this.idleAnimationStateCooldown = 30;
            this.idleAnimationState.start(this.tickCount);
        }else{
            --this.idleAnimationStateCooldown;
        }
        if (this.getLicking()){
            this.idleAnimationState.stop();
        }

        if (this.getLicking()){
                if (this.lickAnimationStateCooldown <= 0){
                    this.lickAnimationStateCooldown = 30;
                    this.lickAnimationState.start(this.tickCount);
                }else{
                    --this.lickAnimationStateCooldown;}
        }
        if (!this.getLicking()){
            this.lickAnimationStateCooldown = 0;
            this.lickAnimationState.stop();
        }
    }

    public boolean getLicking() {
        return this.entityData.get(LICKING);
    }

    public LickerEntity setLicking(boolean lick) {
        this.entityData.set(LICKING, lick);
        return this;
    }

    public int getSalty() {
        return this.entityData.get(SALTY);
    }

    public LickerEntity setSalty(int salt) {
        this.entityData.set(SALTY, salt);
        return this;
    }

    public void lessSalty() {
        this.entityData.set(SALTY, getSalty()-1);
    }

    @Override
    public void tick() {
        if (this.level().isClientSide()){
            setupAnimationStates();
        }
        if (getSalty() > 0){
            lessSalty();
        }
        super.tick();
    }

    public static boolean checkLickerSpawnRules(
            EntityType<? extends LickerEntity> licker, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random
    ) {
        boolean flag = isBrightEnoughToSpawn(level, pos);
        return level.getBlockState(pos.below()).is(ModBlockTags.LUNA_ANIMALS_SPAWN_ON) && flag;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        LickerEntity baby = ModEntities.LICKER.get().create(level);
        if (baby != null && otherParent instanceof LickerEntity licker){
            if (random.nextBoolean()){
                baby.setVariant(this.getVariant());
            }else{
                baby.setVariant(licker.getVariant());
            }
        }
        return baby;
    }

    @Override
    public @NotNull EntityDimensions getDefaultDimensions(@NotNull Pose pose) {
        return this.isBaby() ? BABY_DIMENSIONS : super.getDefaultDimensions(pose);
    }

    public enum Variant implements StringRepresentable {
        BLUE_SPOTTED(0, "blue_spotted"),
        RED_SPOTTED(1, "red_spotted");

        public static final Codec<Variant> CODEC = StringRepresentable.fromEnum(Variant::values);
        private static final IntFunction<Variant> BY_ID = ByIdMap.continuous(Variant::getId, values(), ByIdMap.OutOfBoundsStrategy.CLAMP);
        final int id;
        private final String name;

        private Variant(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return this.id;
        }

        public static Variant byId(int id) {
            return BY_ID.apply(id);
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        this.setVariant(Util.getRandom(Variant.values(), level.getRandom()));
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }
}
