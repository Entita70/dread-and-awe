package net.eravern.dreadandawe.datagen;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.blocks.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockstatesProviders extends BlockStateProvider {
    public ModBlockstatesProviders(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, DreadAndAwe.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {

        stoneSet(ModBlocks.COBBLED_MOONSTONE, ModBlocks.COBBLED_MOONSTONE_STAIRS, ModBlocks.COBBLED_MOONSTONE_SLAB, ModBlocks.COBBLED_MOONSTONE_WALL);
        stoneSet(ModBlocks.MOONSTONE, ModBlocks.MOONSTONE_STAIRS, ModBlocks.MOONSTONE_SLAB, ModBlocks.MOONSTONE_WALL);
        stoneSet(ModBlocks.MOONSTONE_TILES, ModBlocks.MOONSTONE_TILES_STAIRS, ModBlocks.MOONSTONE_TILES_SLAB, ModBlocks.MOONSTONE_TILES_WALL);
        stoneSet(ModBlocks.LUNAR_DEEPSTONE, ModBlocks.LUNAR_DEEPSTONE_STAIRS, ModBlocks.LUNAR_DEEPSTONE_SLAB, ModBlocks.LUNAR_DEEPSTONE_WALL);
        stoneSet(ModBlocks.LUNAR_DEEPSTONE_BRICKS, ModBlocks.LUNAR_DEEPSTONE_BRICKS_STAIRS, ModBlocks.LUNAR_DEEPSTONE_BRICKS_SLAB, ModBlocks.LUNAR_DEEPSTONE_BRICKS_WALL);
        stoneSet(ModBlocks.MUDROCK, ModBlocks.MUDROCK_STAIRS, ModBlocks.MUDROCK_SLAB, ModBlocks.MUDROCK_WALL);


        woodSet(ModBlocks.UMBRA_PLANKS, ModBlocks.UMBRA_STAIRS, ModBlocks.UMBRA_SLAB, ModBlocks.UMBRA_FENCE, ModBlocks.UMBRA_FENCE_GATE, ModBlocks.UMBRA_PRESSURE_PLATE, ModBlocks.UMBRA_BUTTON, ModBlocks.UMBRA_DOOR, ModBlocks.UMBRA_TRAPDOOR);
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("dreadandawe:block/" + deferredBlock.getId().getPath()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock, String bonus) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("dreadandawe:block/" + deferredBlock.getId().getPath() + bonus));
    }

    private void stoneSet(DeferredBlock<?> baseBlock, DeferredBlock<StairBlock> stairBlock, DeferredBlock<SlabBlock> slabBlock, DeferredBlock<WallBlock> wallBlock) {
        simpleBlock(baseBlock.get());
        stairsBlock(stairBlock.get(), blockTexture(baseBlock.get()));
        slabBlock(slabBlock.get(), blockTexture(baseBlock.get()), blockTexture(baseBlock.get()));
        wallBlock(wallBlock.get(), blockTexture(baseBlock.get()));

        blockItem(baseBlock);
        blockItem(stairBlock);
        blockItem(slabBlock);
    }

    private void woodSet(DeferredBlock<?> baseBlock, DeferredBlock<StairBlock> stairBlock,
                         DeferredBlock<SlabBlock> slabBlock, DeferredBlock<FenceBlock> fenceBlock,
                         DeferredBlock<FenceGateBlock> fenceGateBlock, DeferredBlock<PressurePlateBlock> pressurePlateBlock,
                         DeferredBlock<ButtonBlock> buttonBlock, DeferredBlock<DoorBlock> doorBlock,
                         DeferredBlock<TrapDoorBlock> trapDoorBlock) {


        simpleBlock(baseBlock.get());
        stairsBlock(stairBlock.get(), blockTexture(baseBlock.get()));
        slabBlock(slabBlock.get(), blockTexture(baseBlock.get()), blockTexture(baseBlock.get()));
        fenceBlock(fenceBlock.get(), blockTexture(baseBlock.get()));
        fenceGateBlock(fenceGateBlock.get(), blockTexture(baseBlock.get()));
        pressurePlateBlock(pressurePlateBlock.get(), blockTexture(baseBlock.get()));
        buttonBlock(buttonBlock.get(), blockTexture(baseBlock.get()));
        doorBlockWithRenderType(doorBlock.get(), modLoc("block/umbra_door_bottom"), modLoc("block/umbra_door_top"), "cutout");
        trapdoorBlockWithRenderType(trapDoorBlock.get(), modLoc("block/umbra_trapdoor"), true, "cutout");

        blockItem(baseBlock);
        blockItem(stairBlock);
        blockItem(slabBlock);
        blockItem(pressurePlateBlock);
        blockItem(fenceGateBlock);
        blockItem(trapDoorBlock, "_bottom");

    }
}
