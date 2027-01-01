package net.eravern.dreadandawe.blocks.custom;

import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.util.ModBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;

public class MoonstoneBlock extends Block implements BonemealableBlock {
    public MoonstoneBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return isNear(level, pos, ModBlockTags.LUNAR_GROWTHS);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
       if (isNear(level, pos, ModBlocks.UMBRAL_GROWTH.get())){
           level.setBlock(pos, ModBlocks.UMBRAL_GROWTH.get().defaultBlockState(), 3);
       }
    }

    public boolean isNear(LevelReader level, BlockPos pos, Block block){
        return level.getBlockState(pos.north()).is(block) || level.getBlockState(pos.east()).is(block) || level.getBlockState(pos.south()).is(block) || level.getBlockState(pos.west()).is(block);
    }

    public boolean isNear(LevelReader level, BlockPos pos, TagKey<Block> block){
        return level.getBlockState(pos.north()).is(block) || level.getBlockState(pos.east()).is(block) || level.getBlockState(pos.south()).is(block) || level.getBlockState(pos.west()).is(block);
    }


}
