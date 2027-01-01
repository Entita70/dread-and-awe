package net.eravern.dreadandawe.features.custom;


import com.mojang.serialization.Codec;
import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.blocks.custom.LunaSaltClusterBlock;
import net.eravern.dreadandawe.features.configuration.LunaSaltPileConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import org.jetbrains.annotations.NotNull;

public class LunaSaltPileFeature extends Feature<LunaSaltPileConfiguration> {
    final float CLUSTER_CHANCE = 0.4f;

    public LunaSaltPileFeature(Codec<LunaSaltPileConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<LunaSaltPileConfiguration> context) {
        BlockPos origin = context.origin();
        BlockPos currentPos = origin;
        RandomSource random = context.random();
        WorldGenLevel level = context.level();
        BlockState block = ModBlocks.RAW_LUNA_SALT.get().defaultBlockState();
        BlockState cluster = ModBlocks.LUNA_SALT_CLUSTER.get().defaultBlockState();
        int height = context.config().height;

        if (canPlaceColony(context)){
            placeColumn(level, currentPos, block, height);
            if (random.nextFloat() < CLUSTER_CHANCE){
                placeBlock(level, origin.above(height), cluster);
            }
            for (int i = 0; i < 8; i++){
                switch (i){
                    case 0:
                        currentPos = currentPos.south();
                        placeColumn(level, currentPos, block, height/4, height-1, Direction.SOUTH, cluster);
                        currentPos = origin;
                        break;
                    case 1:
                        currentPos = currentPos.north();
                        placeColumn(level, currentPos, block, height/4, height-1, Direction.NORTH, cluster);
                        currentPos = origin;
                        break;
                    case 2:
                        currentPos = currentPos.east();
                        placeColumn(level, currentPos, block, height/4, height-1, Direction.EAST, cluster);
                        currentPos = origin;
                        break;
                    case 3:
                        currentPos = currentPos.west();
                        placeColumn(level, currentPos, block, height/4, height-1, Direction.WEST, cluster);
                        currentPos = origin;
                        break;
                    case 4:
                        currentPos = currentPos.south().east();
                        placeColumn(level, currentPos, block, 0, height/2);
                        currentPos = origin;
                        break;
                    case 5:
                        currentPos = currentPos.south().west();
                        placeColumn(level, currentPos, block, 0, height/2);
                        currentPos = origin;
                        break;
                    case 6:
                        currentPos = currentPos.north().east();
                        placeColumn(level, currentPos, block, 0, height/2);
                        currentPos = origin;
                        break;
                    case 7:
                        currentPos = currentPos.north().west();
                        placeColumn(level, currentPos, block, 0, height/2);
                        currentPos = origin;
                        break;
                }
            }
            return true;
        }
        return false;
    }

    public void placeColumn(WorldGenLevel level, BlockPos pos, BlockState block, int height){
        BlockPos blockPos = pos;
        for (int i = 0; i < height; i++){
            placeBlock(level, blockPos, block);
            blockPos = blockPos.above();
        }
    }

    public void placeColumn(WorldGenLevel level, BlockPos pos, BlockState block, int min, int max){
        BlockPos blockPos = pos;
        int height = level.getRandom().nextIntBetweenInclusive(min, max);
        for (int i = 0; i < height; i++){
            placeBlock(level, blockPos, block);
            blockPos = blockPos.above();
        }
    }

    public void placeColumn(WorldGenLevel level, BlockPos pos, BlockState block, int min, int max, Direction direction, BlockState cluster){
        BlockPos blockPos = pos;
        int height = level.getRandom().nextIntBetweenInclusive(min, max);
        for (int i = 0; i < height; i++){
            placeBlock(level, blockPos, block);
            blockPos = blockPos.above();
            if (level.getRandom().nextFloat() < CLUSTER_CHANCE && i != height-1){
                placeBlock(level, blockPos.relative(direction), cluster.setValue(LunaSaltClusterBlock.FACING, direction));
            }
        }
    }

    public void placeBlock(WorldGenLevel level, BlockPos pos, BlockState block){
        level.setBlock(pos, block, 2);
    }

    public boolean canPlaceColony(@NotNull FeaturePlaceContext<LunaSaltPileConfiguration> context){
        return !context.level().getBlockState(context.origin().below()).isEmpty() && context.level().getBlockState(context.origin()).isEmpty();
    }
}
