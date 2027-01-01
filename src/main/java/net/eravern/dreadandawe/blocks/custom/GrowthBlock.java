package net.eravern.dreadandawe.blocks.custom;

import net.eravern.dreadandawe.blocks.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;

public class GrowthBlock extends Block implements BonemealableBlock {
    public GrowthBlock(Properties properties) {
        super(properties);
    }

    private static boolean canBeGrowth(LevelReader reader, BlockPos pos) {
        BlockPos blockpos = pos.above();
        BlockState blockstate = reader.getBlockState(blockpos);
        return blockstate.isAir() || blockstate.is(Blocks.WATER) || !blockstate.isCollisionShapeFullBlock(reader, blockpos);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!canBeGrowth(level, pos)) {
            level.setBlockAndUpdate(pos, ModBlocks.MOONSTONE.get().defaultBlockState());
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return level.getBlockState(pos.above()).isAir() || level.getBlockState(pos.above()).is(Blocks.WATER);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return random.nextFloat() < 0.4f;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos abovePos = pos.above();
        BlockState blockState = level.getBlockState(abovePos);
        BlockState resultState = ModBlocks.UMBRA_CORAL.get().defaultBlockState();
        if (random.nextFloat() > 0.8f){
            resultState = ModBlocks.UMBRA_SPROUTS.get().defaultBlockState();
        }
        if (blockState.isAir()){
            level.setBlock(abovePos, resultState, 3);
        }else if (blockState.is(Blocks.WATER)){
            level.setBlock(abovePos, resultState.setValue(UmbraCoralBlock.WATERLOGGED, true), 3);
        }
    }
}
