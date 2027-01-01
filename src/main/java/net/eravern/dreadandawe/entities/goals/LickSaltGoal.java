package net.eravern.dreadandawe.entities.goals;

import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.entities.entities.LickerEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;

import java.util.EnumSet;

public class LickSaltGoal extends Goal {
    private static final float SALT_CHANCE = 0.005f;

    private final int MAX_LICK_ANIMATION_TICKS = 30;
    private int LICK_ANIMATION_TICKS = 0;

    private final Mob mob;
    private final Level level;

    private BlockPos lookAt = BlockPos.ZERO;

    public LickSaltGoal(Mob mob){
        this.mob = mob;
        this.level = mob.level();
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Goal.Flag.JUMP));
    }


    @Override
    public boolean canUse() {
        if (this.mob instanceof LickerEntity licker){
            if (licker.getSalty() > 0){
                return false;
            }
        }
        BlockPos pos = mob.blockPosition();
        if (level.getBlockState(pos.north().north()).is(ModBlocks.RAW_LUNA_SALT) || level.getBlockState(pos.north()).is(ModBlocks.RAW_LUNA_SALT) || level.getBlockState(pos.north().above()).is(ModBlocks.RAW_LUNA_SALT)){
            pos = pos.north().above();
        }
        if (level.getBlockState(pos.south().south()).is(ModBlocks.RAW_LUNA_SALT) || level.getBlockState(pos.south()).is(ModBlocks.RAW_LUNA_SALT) || level.getBlockState(pos.south().above()).is(ModBlocks.RAW_LUNA_SALT)){
            pos = pos.south().above();
        }
        if (level.getBlockState(pos.east().east()).is(ModBlocks.RAW_LUNA_SALT) || level.getBlockState(pos.east()).is(ModBlocks.RAW_LUNA_SALT) || level.getBlockState(pos.east().above()).is(ModBlocks.RAW_LUNA_SALT)){
            pos = pos.east().above();
        }
        if (level.getBlockState(pos.west().west()).is(ModBlocks.RAW_LUNA_SALT) || level.getBlockState(pos.west()).is(ModBlocks.RAW_LUNA_SALT) || level.getBlockState(pos.west().above()).is(ModBlocks.RAW_LUNA_SALT)){
            pos = pos.west().above();
        }
        if (pos != mob.blockPosition()){
            lookAt = pos;
            return true;
        }
        return false;
    }

    @Override
    public void start() {
        this.level.broadcastEntityEvent(this.mob, (byte)10);
        this.mob.getNavigation().stop();
        if (this.mob instanceof LickerEntity licker){
            licker.setLicking(true);
        }
        this.LICK_ANIMATION_TICKS = 0;
    }

    @Override
    public void stop() {
        if (this.mob instanceof LickerEntity licker){
            licker.setLicking(false);
        }

    }

    @Override
    public boolean canContinueToUse() {
        if (this.mob instanceof LickerEntity licker){
            return LICK_ANIMATION_TICKS < 30 || licker.getSalty() == 0;
        }
        return true;
    }

    @Override
    public void tick() {
        this.mob.getLookControl().setLookAt(lookAt.getX(), lookAt.getY(), lookAt.getZ());
        if (this.mob instanceof LickerEntity licker){
            if (this.level.getRandom().nextFloat() < SALT_CHANCE || !this.level.getBlockState(lookAt).is(ModBlocks.RAW_LUNA_SALT)){
                licker.setSalty(300);
            }
        }
        if (this.LICK_ANIMATION_TICKS < MAX_LICK_ANIMATION_TICKS){
            ++this.LICK_ANIMATION_TICKS;
        }else{
            this.LICK_ANIMATION_TICKS = MAX_LICK_ANIMATION_TICKS;
        }

    }
}
