package net.eravern.dreadandawe.blocks.custom;

import net.eravern.dreadandawe.blocks.ModBlocks;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.Nullable;

public class ModLogBlock extends RotatedPillarBlock{
    public ModLogBlock(Properties properties) {
        super(properties);
    }

    @Override
    public @Nullable BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
        if (context.getItemInHand().getItem() instanceof AxeItem){
            if (state.is(ModBlocks.UMBRA_STEM)){
                return ModBlocks.STRIPPED_UMBRA_STEM.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
            }
            if (state.is(ModBlocks.UMBRA_HYPHAE)){
                return ModBlocks.STRIPPED_UMBRA_HYPHAE.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
            }
        }


        return super.getToolModifiedState(state, context, itemAbility, simulate);
    }
}
