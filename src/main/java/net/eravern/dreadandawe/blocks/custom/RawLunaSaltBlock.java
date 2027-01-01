
package net.eravern.dreadandawe.blocks.custom;

import net.eravern.dreadandawe.blocks.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class RawLunaSaltBlock extends Block{
    float CLUSTER_CHANCE = 0.3f;
    public RawLunaSaltBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (findDripstone(level, pos, 5)){
            if (random.nextFloat() < CLUSTER_CHANCE){
                if (level.getBlockState(pos.above()).isAir()){
                    level.setBlock(pos.above(), ModBlocks.LUNA_SALT_CLUSTER.get().defaultBlockState(), 3);
                }
            }
        }

    }

    public static boolean findDripstone(Level level, BlockPos blockPos, int maxRange){
        for (int i = 1; i < maxRange+1; i++){
            if (level.getBlockState(blockPos.above(i)).is(Blocks.POINTED_DRIPSTONE)){
                if (level.getBlockState(blockPos.above(i+2)).is(Blocks.WATER)){
                    return true;
                }
            }
        }
        return false;

    }




}
