package net.eravern.dreadandawe.blocks.custom;

import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.worldgen.dimension.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Portal;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.level.portal.PortalShape;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LunarPortalBlock extends Block implements Portal{
    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.HORIZONTAL_AXIS;
    protected static final VoxelShape X_SHAPE = Block.box(0.0, 0.0, 6.0, 16.0, 16.0, 10.0);
    protected static final VoxelShape Z_SHAPE = Block.box(6.0, 0.0, 0.0, 10.0, 16.0, 16.0);

    public LunarPortalBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(AXIS, Direction.Axis.X));
    }

    @Override
    protected @NotNull VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(AXIS)) {
            case Z -> Z_SHAPE;
            default -> X_SHAPE;
        };
    }

    @Override
    public int getPortalTransitionTime(ServerLevel level, Entity entity) {
        if (entity instanceof Player player){
            if (player.isSpectator() || player.isCreative()){
                return 0;
            }
            return 80;
        }
        return 0;
    }

    @Override
    public @Nullable DimensionTransition getPortalDestination(ServerLevel level, Entity entity, BlockPos pos) {
        ResourceKey<Level> currentDim = level.dimension();
        boolean leaving = currentDim == ModDimensions.LUNA_LEVEL_KEY;
        ResourceKey<Level> targetDimensionKey = leaving ? Level.OVERWORLD : ModDimensions.LUNA_LEVEL_KEY;
        ServerLevel targetLevel = level.getServer().getLevel(targetDimensionKey);
        if (targetLevel == null){
            return null;
        }
        if (leaving){
            if (lookForPortal(targetLevel, ModBlocks.LUNAR_PORTAL.get(), pos)){
                return new DimensionTransition(
                        targetLevel,
                        lookForPortalPos(targetLevel, ModBlocks.LUNAR_PORTAL.get(), pos).above().getBottomCenter(),
                        Vec3.ZERO,
                        entity.getYRot(),
                        entity.getXRot(),
                        false,
                        DimensionTransition.PLAY_PORTAL_SOUND);
            }else{
                return new DimensionTransition(
                        targetLevel,
                        targetLevel.getSharedSpawnPos().getBottomCenter(),
                        Vec3.ZERO,
                        entity.getYRot(),
                        entity.getXRot(),
                        false,
                        DimensionTransition.PLAY_PORTAL_SOUND);
            }
        }else{
            if (lookForPortal(targetLevel, ModBlocks.LUNAR_PORTAL.get(), pos)){
                return new DimensionTransition(
                        targetLevel,
                        lookForPortalPos(targetLevel, ModBlocks.LUNAR_PORTAL.get(), pos).getBottomCenter(),
                        Vec3.ZERO,
                        entity.getYRot(),
                        entity.getXRot(),
                        false,
                        DimensionTransition.PLAY_PORTAL_SOUND);
            }else{
                BlockPos newPortalPos = lookForIdealPortalPlacement(targetLevel, pos);
                Direction.Axis axis = Direction.Axis.X;
                if (level.getBlockState(pos).getBlock() instanceof LunarPortalBlock){
                    axis = level.getBlockState(pos).getValue(LunarPortalBlock.AXIS);
                }
                createPortal(targetLevel, newPortalPos, axis);
                return new DimensionTransition(
                        targetLevel,
                        newPortalPos.getBottomCenter(),
                        Vec3.ZERO,
                        entity.getYRot(),
                        entity.getXRot(),
                        false,
                        DimensionTransition.PLAY_PORTAL_SOUND);
            }
        }
    }

    private boolean portalThere(ServerLevel level, Block block, BlockPos pos){
        return level.getBlockState(pos).is(block) || level.getBlockState(pos.north()).is(block) || level.getBlockState(pos.south()).is(block)
                || level.getBlockState(pos.east()).is(block) || level.getBlockState(pos.west()).is(block);
    }

    private void createPortal(ServerLevel level, BlockPos pos, Direction.Axis axis){
        pos = pos.below();
        if (level.getBlockState(pos).isEmpty()){
            createPlatform(level, pos);
            if (axis == Direction.Axis.X){
                buildEastPortal(level, pos);
            }else{
                buildNorthPortal(level, pos);
            }
        }else{
            buildEastPortal(level, pos);
        }
    }

    private void buildEastPortal(ServerLevel level, BlockPos pos){
        BlockPos currentpos = pos;
        BlockState state = ModBlocks.LUNAR_DEEPSTONE_BRICKS.get().defaultBlockState();
        placeBlockAbsolute(level, currentpos, ModBlocks.CURIOSIUM_GATE.get().defaultBlockState());
        placeBlockAbsolute(level, currentpos.east(), state);
        placeBlockAbsolute(level, currentpos.west(), state);
        currentpos = currentpos.west().west();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.east();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.east();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = pos;
        currentpos = currentpos.east().east();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.west();
        placeBlockAbsolute(level, currentpos, state);

        BlockState portal = ModBlocks.LUNAR_PORTAL.get().defaultBlockState();

        level.setBlock(pos.above(), portal, 3);
        level.setBlock(pos.above(2), portal, 3);
        level.setBlock(pos.above(3), portal, 3);
        level.setBlock(pos.above().east(), portal, 3);
        level.setBlock(pos.above(2).east(), portal, 3);
        level.setBlock(pos.above(3).east(), portal, 3);
        level.setBlock(pos.above().west(), portal, 3);
        level.setBlock(pos.above(2).west(), portal, 3);
        level.setBlock(pos.above(3).west(), portal, 3);
    }

    private void buildNorthPortal(ServerLevel level, BlockPos pos){
        BlockPos currentpos = pos;
        BlockState state = ModBlocks.LUNAR_DEEPSTONE.get().defaultBlockState();
        placeBlockAbsolute(level, currentpos, ModBlocks.CURIOSIUM_GATE.get().defaultBlockState());
        placeBlockAbsolute(level, currentpos.north(), state);
        placeBlockAbsolute(level, currentpos.south(), state);
        currentpos = currentpos.north().north();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.south();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.south();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = pos;
        currentpos = currentpos.south().south();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.above();
        placeBlockAbsolute(level, currentpos, state);
        currentpos = currentpos.north();
        placeBlockAbsolute(level, currentpos, state);

        BlockState portal = ModBlocks.LUNAR_PORTAL.get().defaultBlockState().setValue(AXIS, Direction.Axis.Z);

        level.setBlock(pos.above(), portal, 3);
        level.setBlock(pos.above(2), portal, 3);
        level.setBlock(pos.above(3), portal, 3);
        level.setBlock(pos.above().south(), portal, 3);
        level.setBlock(pos.above(2).south(), portal, 3);
        level.setBlock(pos.above(3).south(), portal, 3);
        level.setBlock(pos.above().north(), portal, 3);
        level.setBlock(pos.above(2).north(), portal, 3);
        level.setBlock(pos.above(3).north(), portal, 3);
    }

    private void createPlatform(ServerLevel level, BlockPos pos){
        BlockPos currentpos = pos;
        BlockState state = Blocks.STONE.defaultBlockState();
        placeBlock(level, currentpos, state);
        for (int i = 0; i < 2; i++){
            currentpos = currentpos.north();
            placeBlock(level, currentpos, state);
        }
        currentpos = pos;
        for (int i = 0; i < 2; i++){
            currentpos = currentpos.south();
            placeBlock(level, currentpos, state);
        }
        currentpos = pos;
        for (int i = 0; i < 2; i++){
            currentpos = currentpos.east();
            placeBlock(level, currentpos, state);
        }
        currentpos = pos;
        for (int i = 0; i < 2; i++){
            currentpos = currentpos.west();
            placeBlock(level, currentpos, state);
        }
        currentpos = pos.north().east();
        placeBlock(level, currentpos, state);
        currentpos = pos.north().west();
        placeBlock(level, currentpos, state);
        currentpos = pos.south().east();
        placeBlock(level, currentpos, state);
        currentpos = pos.south().west();

        placeBlock(level, currentpos, state);
        currentpos = pos.north().east().east();
        placeBlock(level, currentpos, state);
        currentpos = pos.north().west().west();
        placeBlock(level, currentpos, state);
        currentpos = pos.south().east().east();
        placeBlock(level, currentpos, state);
        currentpos = pos.south().west().west();
        placeBlock(level, currentpos, state);

        currentpos = pos.north().north().east();
        placeBlock(level, currentpos, state);
        currentpos = pos.north().north().west();
        placeBlock(level, currentpos, state);
        currentpos = pos.south().south().east();
        placeBlock(level, currentpos, state);
        currentpos = pos.south().south().west();
        placeBlock(level, currentpos, state);

        currentpos = pos.north().north().east().east();
        placeBlock(level, currentpos, state);
        currentpos = pos.north().north().west().west();
        placeBlock(level, currentpos, state);
        currentpos = pos.south().south().east().east();
        placeBlock(level, currentpos, state);
        currentpos = pos.south().south().west().west();
        placeBlock(level, currentpos, state);
    }

    private void placeBlock(ServerLevel level, BlockPos pos, BlockState state){
        if (level.getBlockState(pos).isEmpty()){
            level.setBlock(pos, state, 3);
        }
    }

    private void placeBlockAbsolute(ServerLevel level, BlockPos pos, BlockState state){
        level.setBlock(pos, state, 3);
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (entity.canUsePortal(false)) {
            entity.setAsInsidePortal(this, pos);
        }
    }

    @Override
    protected @NotNull BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        Direction.Axis direction$axis = facing.getAxis();
        Direction.Axis direction$axis1 = state.getValue(AXIS);
        boolean flag = direction$axis1 != direction$axis && direction$axis.isHorizontal();
        return !flag && !facingState.is(this) && !new PortalShape(level, currentPos, direction$axis1).isComplete()
                ? Blocks.AIR.defaultBlockState()
                : super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

    @Override
    public Portal.@NotNull Transition getLocalTransition() {
        return Portal.Transition.CONFUSION;
    }

    @Override
    protected @NotNull BlockState rotate(BlockState state, Rotation rot) {
        switch (rot) {
            case COUNTERCLOCKWISE_90:
            case CLOCKWISE_90:
                switch ((Direction.Axis)state.getValue(AXIS)) {
                    case Z:
                        return state.setValue(AXIS, Direction.Axis.X);
                    case X:
                        return state.setValue(AXIS, Direction.Axis.Z);
                    default:
                        return state;
                }
            default:
                return state;
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AXIS);
    }

    public boolean lookForPortal(ServerLevel level, Block block, BlockPos pos){
        int bottom = level.getMinBuildHeight();
        int top = level.getMaxBuildHeight();
        pos = new BlockPos(pos.getX(), bottom, pos.getZ());
        for (int i = bottom; i < top; i++){
            pos = pos.above();
            if (portalThere(level, block, pos)){
                return true;
            }
        }
        return false;
    }
    public BlockPos lookForPortalPos(ServerLevel level, Block block, BlockPos pos){
        int bottom = level.getMinBuildHeight();
        int top = level.getMaxBuildHeight();
        pos = new BlockPos(pos.getX(), bottom, pos.getZ());
        for (int i = bottom; i < top; i++){
            pos = pos.above();
            if (portalThere(level, block, pos)){
                if (level.getBlockState(pos).is(block)){
                    return pos;
                }
                if (level.getBlockState(pos.north()).is(block)){
                    return pos.north();
                }
                if (level.getBlockState(pos.south()).is(block)){
                    return pos.south();
                }
                if (level.getBlockState(pos.east()).is(block)){
                    return pos.east();
                }
                if (level.getBlockState(pos.west()).is(block)){
                    return pos.west();
                }
            }
        }
        return new BlockPos(0, 400, 0);
    }

    public BlockPos lookForIdealPortalPlacement(ServerLevel level, BlockPos pos){
        int bottom = level.getMinBuildHeight();
        int top = level.getMaxBuildHeight();
        BlockPos vary = new BlockPos(pos.getX(), top, pos.getZ());
        for (int i = top; i > bottom; i--){
            vary = vary.below();
            if (level.getBlockState(vary).isAir() && !level.getBlockState(vary.below()).isAir()){
                return vary;
            }
        }
        return new BlockPos(0, 100, 0);
    }
}
