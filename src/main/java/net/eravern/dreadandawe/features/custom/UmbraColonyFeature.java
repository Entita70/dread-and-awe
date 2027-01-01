package net.eravern.dreadandawe.features.custom;


import com.mojang.serialization.Codec;
import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.blocks.custom.UmbraCoralBlock;
import net.eravern.dreadandawe.features.configuration.UmbraColonyConfiguration;
import net.eravern.dreadandawe.util.ModBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import org.jetbrains.annotations.NotNull;

public class UmbraColonyFeature extends Feature<UmbraColonyConfiguration> {
    public UmbraColonyFeature(Codec<UmbraColonyConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<UmbraColonyConfiguration> context) {
        if (canPlaceColony(context)){
            float coral_chance = 0.3f;
            float branch_chance = 0.5f;
            BlockPos origin = context.origin();
            WorldGenLevel level = context.level();
            if (level.getBlockState(origin).is(ModBlockTags.UMBRA_COLONY_COMPATIBLES)){
                origin = origin.above();
            }
            RandomSource random = context.random();
            BlockPos currentPos = origin;
            BlockState block = ModBlocks.UMBRA_STEM.get().defaultBlockState();
            BlockState coral = ModBlocks.UMBRA_CORAL.get().defaultBlockState();
            int height = context.config().height;
            int heightPlus = random.nextIntBetweenInclusive(0, context.config().randheight);
            int maxBranchLength = context.config().max_branch_length;
            int branches = context.config().branches;
            int maxCorals = context.config().max_corals;
            height += heightPlus;
            for (int i = 0; i < height; i++){
                placeBlock(level, currentPos, block);
                currentPos = currentPos.above();
                Direction dir = getRandomDirection(random);
                if (random.nextFloat() < coral_chance && maxCorals > 0){
                    maxCorals -= 1;
                    Direction coralDir = getRandomDirectionWithExclusion(random, dir);
                    placeBlock(level, currentPos.relative(coralDir, 1), coral.setValue(UmbraCoralBlock.FACING, coralDir));
                    if (i == height-1){
                        placeBlock(level, currentPos, block);
                    }
                }
                if (branch_chance > random.nextFloat() && branches > 0){
                    maxCorals = createBranch(level, currentPos.relative(dir, 1), block, coral, random, dir, maxBranchLength, maxCorals, coral_chance);
                    if (i == height-1){
                        placeBlock(level, currentPos, block);
                    }
                    branches -= 1;
                }
            }
            return true;
        }
        return false;
    }

    public int createBranch(WorldGenLevel level, BlockPos pos, BlockState block, BlockState coral,  RandomSource random, Direction direction, int n, int corals, float chance){
        float outChance = 0.8f;
        Direction currentDirection = direction;
        BlockState branch = block.setValue(RotatedPillarBlock.AXIS, currentDirection.getAxis());
        placeBlock(level, pos, branch);
        pos = pos.relative(currentDirection, 1);
        for (int i = 0; i <= n; i++){
            if (outChance < random.nextFloat()){
                currentDirection = direction;
                branch = block.setValue(RotatedPillarBlock.AXIS, currentDirection.getAxis());
                placeBlock(level, pos, branch);
                pos = pos.relative(currentDirection, 1);
                outChance += 0.1f;
            }else{
                currentDirection = Direction.UP;
                branch = block.setValue(RotatedPillarBlock.AXIS, currentDirection.getAxis());
                placeBlock(level, pos, branch);
                if (random.nextFloat() < chance*2 && corals > 0 && n <= i){
                    if (placeCoral(level, pos, coral, random, currentDirection)){
                        corals -= 1;
                    }
                }
                pos = pos.relative(currentDirection, 1);
                outChance = 0.8f;
            }
            if (random.nextFloat() < chance && corals > 0){
                if (placeCoral(level, pos, coral, random, currentDirection)){
                    corals -= 1;
                }
            }

        }
        return corals;
    }

    public boolean placeCoral(WorldGenLevel level, BlockPos pos, BlockState coral, RandomSource random, Direction currentDirection){
        Direction coralDir = getRandomDirectionWithExclusion(random, currentDirection);
        BlockPos coralPos = pos.relative(coralDir, 1);
        BlockState correctCoral = coral.setValue(UmbraCoralBlock.FACING, coralDir);
        boolean place = level.getBlockState(coralPos).isEmpty();
        if (level.getBlockState(coralPos).is(Blocks.WATER)){
            correctCoral = correctCoral.setValue(UmbraCoralBlock.WATERLOGGED, true);
            place = true;
        }
        if (level.getBlockState(coralPos.relative(coralDir.getOpposite())).isEmpty() || level.getBlockState(coralPos.relative(coralDir.getOpposite())).is(Blocks.WATER)){
            place = false;
        }
        if (place){
            placeBlock(level, coralPos, correctCoral);
        }
        return place;
    }

    public void placeBlock(WorldGenLevel level, BlockPos pos, BlockState block){
        if (level.getBlockState(pos).is(BlockTags.REPLACEABLE_BY_TREES) || level.getBlockState(pos).is(Blocks.LAVA) || level.getBlockState(pos).isAir()){
            level.setBlock(pos, block, 2);
        }
    }

    public Direction getRandomDirectionWithExclusion(RandomSource random, Direction exclude){
        Direction r = exclude;
        while(r == exclude){
            r = getRandomDirection(random);
        }
        return r;
    }

    private Direction getRandomDirection(RandomSource random){
        int i = random.nextIntBetweenInclusive(1, 4);
        switch (i){
            case 1:
                return Direction.NORTH;
            case 2:
                return Direction.SOUTH;
            case 3:
                return Direction.WEST;
            default:
                return Direction.EAST;
        }
    }

    public boolean canPlaceColony(@NotNull FeaturePlaceContext<UmbraColonyConfiguration> context){
        BlockPos pos = context.origin();
        WorldGenLevel level = context.level();
        boolean bool = level.getBlockState(pos.below()).is(ModBlockTags.UMBRA_COLONY_COMPATIBLES) || level.getBlockState(pos).is(ModBlockTags.UMBRA_COLONY_COMPATIBLES);
        if (bool){
            bool = level.getBlockState(pos.above()).isEmpty();
        }
        if (bool){
            bool = level.getBlockState(pos.above(2)).isEmpty();
        }
        return bool;
    }
}
