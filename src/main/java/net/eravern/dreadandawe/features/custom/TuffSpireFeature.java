package net.eravern.dreadandawe.features.custom;


import com.mojang.serialization.Codec;
import net.eravern.dreadandawe.features.configuration.TuffSpireConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import org.jetbrains.annotations.NotNull;

public class TuffSpireFeature extends Feature<TuffSpireConfiguration> {

    public TuffSpireFeature(Codec<TuffSpireConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<TuffSpireConfiguration> context) {
        BlockPos origin = context.origin();
        origin = origin.offset(0, -4, 0);
        RandomSource random = context.random();
        WorldGenLevel level = context.level();
        BlockState block = Blocks.TUFF.defaultBlockState();
        int height = context.config().height+4;

        if (canPlaceSpire(context)){
            createSpire(level, origin, block, height-2);
            if (random.nextFloat() < 0.4f){
                placeColumn(level, origin.offset(0, height-2, 0), block, 0, 3);
            }
        }
        return false;
    }

    public void createSpire(WorldGenLevel level, BlockPos pos, BlockState block, int height){
        BlockPos topPos = pos.offset(0, height, 0);
        if (height % 2 == 0){
            height = height+1;
        }
        int half = height/2;
        placeColumn(level, pos, block, height);

        placeColumn(level, pos.south(), block, half/2, half);
        placeColumnReverse(level, topPos.south(), block, half/2, half);
        placeColumn(level, pos.north(), block, half/2, half);
        placeColumnReverse(level, topPos.north(), block, half/2, half);
        placeColumn(level, pos.east(), block, half/2, half);
        placeColumnReverse(level, topPos.east(), block, half/2, half);
        placeColumn(level, pos.west(), block, half/2, half);
        placeColumnReverse(level, topPos.west(), block, half/2, half);

        placeColumn(level, pos.south().east(), block, 0, half-2);
        placeColumnReverse(level, topPos.south().east(), block, half/3, half-2);
        placeColumn(level, pos.north().east(), block, 0, half-2);
        placeColumnReverse(level, topPos.north().east(), block, half/3, half-2);
        placeColumn(level, pos.west().south(), block, 0, half-2);
        placeColumnReverse(level, topPos.west().south(), block, half/3, half-2);
        placeColumn(level, pos.west().north(), block, 0, half-2);
        placeColumnReverse(level, topPos.west().north(), block, half/3, half-2);

    }



    public void placeColumnReverse(WorldGenLevel level, BlockPos pos, BlockState block, int height){
        BlockPos blockPos = pos;
        for (int i = 0; i < height; i++){
            placeBlock(level, blockPos, block);
            blockPos = blockPos.below();
        }
    }

    public void placeColumnReverse(WorldGenLevel level, BlockPos pos, BlockState block, int min, int max){
        BlockPos blockPos = pos;
        int height = level.getRandom().nextIntBetweenInclusive(min, max);
        for (int i = 0; i < height; i++){
            placeBlock(level, blockPos, block);
            blockPos = blockPos.below();
        }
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

    public void placeBlock(WorldGenLevel level, BlockPos pos, BlockState block){
        if (!level.getBlockState(pos).is(Blocks.BEDROCK)){
            level.setBlock(pos, block, 2);
        }

    }

    public boolean canPlaceSpire(@NotNull FeaturePlaceContext<TuffSpireConfiguration> context){
        return !context.level().getBlockState(context.origin().below()).isEmpty() && !context.level().getBlockState(context.origin().below()).is(Blocks.TUFF) && context.level().getBlockState(context.origin()).isEmpty();
    }
}
