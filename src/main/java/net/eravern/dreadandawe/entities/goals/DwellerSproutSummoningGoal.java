package net.eravern.dreadandawe.entities.goals;

import net.eravern.dreadandawe.entities.ModEntities;
import net.eravern.dreadandawe.entities.entities.DwellerEntity;
import net.eravern.dreadandawe.entities.entities.DwellerSproutEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;

public class DwellerSproutSummoningGoal extends Goal {

    private static final int MAX_SUMMONS = 3;
    private static final int ANIMATION_DURATION = 40;
    private int SUMMONING;

    private static final int PARTICLES = 20;
    private static final int MIN_DISTANCE = 1;

    private int cooldown = 0;
    private final int COOLDOWN_SECONDS = 30;

    DwellerEntity summoner;
    LivingEntity target;


    public DwellerSproutSummoningGoal(DwellerEntity summoner){
        this.summoner = summoner;
    }

    @Override
    public boolean canUse() {
        LivingEntity target = summoner.getTarget();
        if (target == null || !target.isAlive() || summoner.onGround()){
             return false;
         }
        if (this.cooldown > 0){
            --this.cooldown;
            return false;
        }
        if (summoner.distanceToSqr(target) < MIN_DISTANCE){
            return false;
        }
        this.target = target;
        return true;
    }

    @Override
    public boolean isInterruptable() {
        return false;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        return SUMMONING <= ANIMATION_DURATION && !summoner.isDeadOrDying();
    }

    @Override
    public void start() {
        SUMMONING = 0;
        summoner.setSummoning(true);
        this.summoner.getNavigation().stop();
        super.start();
    }

    @Override
    public void stop() {
        summoner.setSummoning(false);
        super.stop();
    }

    @Override
    public void tick() {
        if (SUMMONING <= ANIMATION_DURATION){
            ++SUMMONING;
        }else{
            summon(summoner.level(), summoner.getOnPos().above(), MAX_SUMMONS);
            stop();
        }
        super.tick();
    }

    public void summon(Level level, BlockPos pos, int tries){
        RandomSource random = level.getRandom();
        for (int i = 0; i < tries; i++){
            DwellerSproutEntity sprout = ModEntities.DWELLER_SPROUT.get().create(level);
            BlockPos randompos = new BlockPos(random.nextIntBetweenInclusive(-1, 1), pos.getY(), random.nextIntBetweenInclusive(-1, 1));
            if (level.getBlockState(randompos).isAir() && !level.getBlockState(pos.below()).isAir()){
                if (sprout != null){
                    sprout.setAbsorptionAmount(4f);
                    level.playSound(null, randompos, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.HOSTILE);
                    sprout.moveTo(randompos, level.getRandom().nextFloat() * 360.0F, 0.0F);
                    spawnParticles(level, summoner.getX(), summoner.getY(), summoner.getZ(), ParticleTypes.HAPPY_VILLAGER, PARTICLES);
                    level.addFreshEntity(sprout);
                }
            }
        }
    }

    public static void spawnParticles(Level level, double x, double y, double z, ParticleOptions particleData, int particles){
        RandomSource random = level.getRandom();
        for (int i = 0; i < particles; i++){
            double Nx = x+(random.nextFloat()*2);
            if (random.nextBoolean()){
                Nx *= -1;
            }
            double Ny = y+(random.nextFloat()*2);
            double Nz = z+(random.nextFloat()*2);
            if (random.nextBoolean()){
                Nz *= -1;
            }
            level.addAlwaysVisibleParticle(particleData,Nx, Ny, Nz, 0, 0, 0);
        }
    }


}