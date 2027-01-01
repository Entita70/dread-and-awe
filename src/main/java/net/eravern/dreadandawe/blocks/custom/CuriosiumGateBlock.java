package net.eravern.dreadandawe.blocks.custom;

import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.items.ModItems;
import net.eravern.dreadandawe.util.ModBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;

public class CuriosiumGateBlock extends Block{
    public CuriosiumGateBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NotNull ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.is(ModItems.SATELLITE_CHARGE)){
            if (correctFrameEast(level, pos)){
                stack.consume(1, player);
                level.playSound(player, pos, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS);
                spawnEastPortal(level, pos);
                return ItemInteractionResult.SUCCESS;
            }else if (correctFrameNorth(level, pos)){
                stack.consume(1, player);
                level.playSound(player, pos, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS);
                spawnNorthPortal(level, pos);
                return ItemInteractionResult.SUCCESS;
            }
        }
        return ItemInteractionResult.FAIL;
    }


    private boolean correctFrameEast(Level level, BlockPos pos){
        if (!isBlock(level, pos.west(), ModBlockTags.ASTRAL_GATE_BLOCKS) || !isBlock(level, pos.east(), ModBlockTags.ASTRAL_GATE_BLOCKS)){
            return false;
        }
        if (!isBlock(level, pos.above(4).east(), ModBlockTags.ASTRAL_GATE_BLOCKS) || !isBlock(level, pos.above(4).west(), ModBlockTags.ASTRAL_GATE_BLOCKS) || !isBlock(level, pos.above(4), ModBlockTags.ASTRAL_GATE_BLOCKS)){
            return false;
        }
        BlockPos currentPos = pos.above().east().east();
        if (isBlock(level, currentPos, ModBlockTags.ASTRAL_GATE_BLOCKS) && isBlock(level, currentPos.above(), ModBlocks.FERRIUM_BLOCK.get()) && isBlock(level, currentPos.above().above(), ModBlockTags.ASTRAL_GATE_BLOCKS)){
            currentPos = pos.above().west().west();
            return isBlock(level, currentPos, ModBlockTags.ASTRAL_GATE_BLOCKS) && isBlock(level, currentPos.above(), ModBlocks.FERRIUM_BLOCK.get()) && isBlock(level, currentPos.above().above(), ModBlockTags.ASTRAL_GATE_BLOCKS);
        }
        return false;
    }
    private boolean correctFrameNorth(Level level, BlockPos pos){
        if (!isBlock(level, pos.south(), ModBlockTags.ASTRAL_GATE_BLOCKS) || !isBlock(level, pos.north(), ModBlockTags.ASTRAL_GATE_BLOCKS)){
            return false;
        }
        if (!isBlock(level, pos.above(4).north(), ModBlockTags.ASTRAL_GATE_BLOCKS) || !isBlock(level, pos.above(4).south(), ModBlockTags.ASTRAL_GATE_BLOCKS) || !isBlock(level, pos.above(4), ModBlockTags.ASTRAL_GATE_BLOCKS)){
            return false;
        }
        BlockPos currentPos = pos.above().north().north();
        if (isBlock(level, currentPos, ModBlockTags.ASTRAL_GATE_BLOCKS) && isBlock(level, currentPos.above(), ModBlocks.FERRIUM_BLOCK.get()) && isBlock(level, currentPos.above().above(), ModBlockTags.ASTRAL_GATE_BLOCKS)){
            currentPos = pos.above().south().south();
            return isBlock(level, currentPos, ModBlockTags.ASTRAL_GATE_BLOCKS) && isBlock(level, currentPos.above(), ModBlocks.FERRIUM_BLOCK.get()) && isBlock(level, currentPos.above().above(), ModBlockTags.ASTRAL_GATE_BLOCKS);
        }
        return false;
    }

    private void spawnEastPortal(Level level, BlockPos pos){
        BlockState state = ModBlocks.LUNAR_PORTAL.get().defaultBlockState();
        level.setBlock(pos.above(), state, 3);
        level.setBlock(pos.above(2), state, 3);
        level.setBlock(pos.above(3), state, 3);
        level.setBlock(pos.above().east(), state, 3);
        level.setBlock(pos.above(2).east(), state, 3);
        level.setBlock(pos.above(3).east(), state, 3);
        level.setBlock(pos.above().west(), state, 3);
        level.setBlock(pos.above(2).west(), state, 3);
        level.setBlock(pos.above(3).west(), state, 3);
    }

    private void spawnNorthPortal(Level level, BlockPos pos){
        BlockState state = ModBlocks.LUNAR_PORTAL.get().defaultBlockState().setValue(LunarPortalBlock.AXIS, Direction.Axis.Z);
        level.setBlock(pos.above(), state, 3);
        level.setBlock(pos.above(2), state, 3);
        level.setBlock(pos.above(3), state, 3);
        level.setBlock(pos.above().north(), state, 3);
        level.setBlock(pos.above(2).north(), state, 3);
        level.setBlock(pos.above(3).north(), state, 3);
        level.setBlock(pos.above().south(), state, 3);
        level.setBlock(pos.above(2).south(), state, 3);
        level.setBlock(pos.above(3).south(), state, 3);
    }

    private boolean isBlock(Level level, BlockPos pos, Block b){
        return level.getBlockState(pos).is(b);
    }
    private boolean isBlock(Level level, BlockPos pos, TagKey<Block> b){
        return level.getBlockState(pos).is(b);
    }
}
