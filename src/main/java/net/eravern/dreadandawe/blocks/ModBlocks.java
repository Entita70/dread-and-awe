package net.eravern.dreadandawe.blocks;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.blocks.custom.*;
import net.eravern.dreadandawe.misc.ModBlockSetType;
import net.eravern.dreadandawe.misc.ModWoodTypes;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(DreadAndAwe.MODID);


    public static final DeferredBlock<Block> LUNAR_PORTAL = register("lunar_portal",
            () -> new LunarPortalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .noCollission().strength(-1.0f).sound(SoundType.GLASS)
                    .lightLevel(l -> 4).pushReaction(PushReaction.BLOCK)));

    public static final DeferredBlock<Block> CURIOSIUM_GATE = register("curiosium_gate",
            () -> new CuriosiumGateBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK)
                    .strength(6.0f, 1200.0f).lightLevel(l -> 8)
                    .sound(SoundType.DEEPSLATE_BRICKS).requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.BLOCK)));

    public static final DeferredBlock<Block> CURIOSIUM_BLOCK = register("curiosium_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(5.0f, 6.0f).sound(SoundType.METAL).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> FERRIUM_BLOCK = register("ferrium_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(5.0f, 6.0f).sound(SoundType.METAL).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> VIOLET_OPAL_BLOCK = register("violet_opal_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(5.0f, 8.0f).sound(SoundType.METAL).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> CURIOSIUM_LAMP = register("curiosium_lamp",
            () -> new CuriosiumLampBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(3.0f)
                    .forceSolidOn().sound(SoundType.LANTERN).lightLevel(l -> 15).noOcclusion()
                    .pushReaction(PushReaction.DESTROY).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> CURIOSIUM_ORE = register("curiosium_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 4), BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.5F, 4.0F)));

    public static final DeferredBlock<Block> DEEPSLATE_CURIOSIUM_ORE = register("deepslate_curiosium_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 4), BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.5F, 4.0F).sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<MoonstoneBlock> MOONSTONE = register("moonstone",
            () -> new MoonstoneBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.0f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> MOONSTONE_STAIRS = register("moonstone_stairs",
            () -> new StairBlock(MOONSTONE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> MOONSTONE_SLAB = register("moonstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> MOONSTONE_WALL = register("moonstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOONSTONE_TILES = register("moonstone_tiles",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.0f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> MOONSTONE_TILES_STAIRS = register("moonstone_tiles_stairs",
            () -> new StairBlock(MOONSTONE_TILES.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> MOONSTONE_TILES_SLAB = register("moonstone_tiles_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> MOONSTONE_TILES_WALL = register("moonstone_tiles_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> COBBLED_MOONSTONE = register("cobbled_moonstone",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> COBBLED_MOONSTONE_STAIRS = register("cobbled_moonstone_stairs",
            () -> new StairBlock(COBBLED_MOONSTONE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.8f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> COBBLED_MOONSTONE_SLAB = register("cobbled_moonstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.8f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> COBBLED_MOONSTONE_WALL = register("cobbled_moonstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.8f, 2.0f).sound(SoundType.TUFF).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> LUNAR_DEEPSTONE = register("lunar_deepstone",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).strength(2.0f, 2.0f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> LUNAR_DEEPSTONE_STAIRS = register("lunar_deepstone_stairs",
            () -> new StairBlock(LUNAR_DEEPSTONE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).strength(2f, 2.0f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> LUNAR_DEEPSTONE_SLAB = register("lunar_deepstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).strength(2f, 5.0f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> LUNAR_DEEPSTONE_WALL = register("lunar_deepstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).strength(2f, 5.0f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> LUNAR_DEEPSTONE_BRICKS = register("lunar_deepstone_bricks",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).strength(2.0f, 2.0f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> LUNAR_DEEPSTONE_BRICKS_STAIRS = register("lunar_deepstone_bricks_stairs",
            () -> new StairBlock(LUNAR_DEEPSTONE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).strength(2f, 2.0f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> LUNAR_DEEPSTONE_BRICKS_SLAB = register("lunar_deepstone_bricks_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).strength(2f, 5.0f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> LUNAR_DEEPSTONE_BRICKS_WALL = register("lunar_deepstone_bricks_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).strength(2f, 5.0f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> LUNAR_DEEPSTONE_PILLAR = register("lunar_deepstone_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).strength(2.0f, 2.0f)
                    .sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOONSTONE_COAL_ORE = register("moonstone_coal_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 2.5F).sound(SoundType.TUFF)));

    public static final DeferredBlock<Block> MOONSTONE_IRON_ORE = register("moonstone_iron_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.5F, 2.5F).sound(SoundType.TUFF)));

    public static final DeferredBlock<Block> MOONSTONE_GOLD_ORE = register("moonstone_gold_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.5F, 2.5F).sound(SoundType.TUFF)));

    public static final DeferredBlock<Block> MOONSTONE_CURIOSIUM_ORE = register("moonstone_curiosium_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 4), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 2.5F).sound(SoundType.TUFF)));

    public static final DeferredBlock<Block> MOONSTONE_VIOLET_OPAL_ORE = register("moonstone_violet_opal_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 5), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 2.5F).sound(SoundType.TUFF)));

    public static final DeferredBlock<Block> LUNAR_DEEPSTONE_COAL_ORE = register("lunar_deepstone_coal_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.5F, 6.5F).sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> LUNAR_DEEPSTONE_IRON_ORE = register("lunar_deepstone_iron_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.5F, 6.5F).sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> LUNAR_DEEPSTONE_GOLD_ORE = register("lunar_deepstone_gold_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.5F, 6.5F).sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> LUNAR_DEEPSTONE_CURIOSIUM_ORE = register("lunar_deepstone_curiosium_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 4), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.5F).sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> LUNAR_DEEPSTONE_VIOLET_OPAL_ORE = register("lunar_deepstone_violet_opal_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 5), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.5F).sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> UMBRAL_GROWTH = register("umbral_growth",
            () -> new GrowthBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(1.2f, 2.0f).sound(SoundType.NYLIUM).randomTicks()));

    public static final DeferredBlock<Block> UMBRA_STEM = register("umbra_stem",
            () -> new ModLogBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.0f).sound(SoundType.CORAL_BLOCK).instrument(NoteBlockInstrument.BASS)));

    public static final DeferredBlock<Block> UMBRA_HYPHAE = register("umbra_hyphae",
            () -> new ModLogBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.0f).sound(SoundType.CORAL_BLOCK).instrument(NoteBlockInstrument.BASS)));

    public static final DeferredBlock<Block> STRIPPED_UMBRA_STEM = register("stripped_umbra_stem",
            () -> new ModLogBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_PURPLE).strength(2.0f).sound(SoundType.CORAL_BLOCK).instrument(NoteBlockInstrument.BASS)));

    public static final DeferredBlock<Block> STRIPPED_UMBRA_HYPHAE = register("stripped_umbra_hyphae",
            () -> new ModLogBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_PURPLE).strength(2.0f).sound(SoundType.CORAL_BLOCK).instrument(NoteBlockInstrument.BASS)));

    public static final DeferredBlock<Block> UMBRA_PLANKS = register("umbra_planks",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2.0f, 3.0f)
                    .instrument(NoteBlockInstrument.BASS).sound(SoundType.NETHER_WOOD)));

    public static final DeferredBlock<StairBlock> UMBRA_STAIRS = register("umbra_stairs",
            () -> new StairBlock(MOONSTONE.get().defaultBlockState(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_PURPLE).strength(2.0f, 3.0f)
                    .instrument(NoteBlockInstrument.BASS).sound(SoundType.NETHER_WOOD)));

    public static final DeferredBlock<SlabBlock> UMBRA_SLAB = register("umbra_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 3.0f)
                    .instrument(NoteBlockInstrument.BASS).sound(SoundType.NETHER_WOOD)));

    public static final DeferredBlock<FenceBlock> UMBRA_FENCE = register("umbra_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 3.0f)
                    .instrument(NoteBlockInstrument.BASS).sound(SoundType.NETHER_WOOD).forceSolidOn()));

    public static final DeferredBlock<FenceGateBlock> UMBRA_FENCE_GATE = register("umbra_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.UMBRA, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_PURPLE).strength(2f, 3.0f)
                    .instrument(NoteBlockInstrument.BASS).sound(SoundType.NETHER_WOOD).forceSolidOn()));

    public static final DeferredBlock<PressurePlateBlock> UMBRA_PRESSURE_PLATE = register("umbra_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.UMBRA, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_PURPLE).strength(0.5f).noCollission()
                    .instrument(NoteBlockInstrument.BASS).sound(SoundType.NETHER_WOOD).forceSolidOn()));

    public static final DeferredBlock<ButtonBlock> UMBRA_BUTTON = register("umbra_button",
            () -> new ButtonBlock(ModBlockSetType.UMBRA, 30, BlockBehaviour.Properties.of().noCollission()
                    .strength(0.5F).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<TrapDoorBlock> UMBRA_TRAPDOOR = register("umbra_trapdoor",
            () -> new TrapDoorBlock(ModBlockSetType.UMBRA, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_PURPLE).strength(3.0f).noOcclusion()
                    .instrument(NoteBlockInstrument.BASS).sound(SoundType.NETHER_WOOD).isValidSpawn(Blocks::never)));

    public static final DeferredBlock<DoorBlock> UMBRA_DOOR = register("umbra_door",
            () -> new DoorBlock(ModBlockSetType.UMBRA, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_PURPLE).strength(3.0f).noOcclusion()
                    .instrument(NoteBlockInstrument.BASS).sound(SoundType.NETHER_WOOD)
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<UmbraCoralBlock> UMBRA_CORAL = register("umbra_coral",
            () -> new UmbraCoralBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(0.4f, 0.0f)
                    .sound(SoundType.CORAL_BLOCK).noCollission().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<UmbraSproutBlock> UMBRA_SPROUTS = register("umbra_sprouts",
            () -> new UmbraSproutBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).instabreak()
                    .sound(SoundType.CORAL_BLOCK).noCollission().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<RawLunaSaltBlock> RAW_LUNA_SALT = register("raw_luna_salt",
            () -> new RawLunaSaltBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).strength(1.5f, 3.0f)
                    .sound(SoundType.GLASS).requiresCorrectToolForDrops().randomTicks()));

    public static final DeferredBlock<LunaSaltClusterBlock> LUNA_SALT_CLUSTER = register("luna_salt_cluster",
            () -> new LunaSaltClusterBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).strength(0.2f, 0.0f)
                    .sound(SoundType.GLASS).noCollission().pushReaction(PushReaction.DESTROY).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> SALTGLASS = register("saltglass",
            () -> new TransparentBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)
                    .mapColor(MapColor.COLOR_CYAN).strength(0.4f)));

    public static final DeferredBlock<Block> RED_SALTGLASS = register("red_saltglass",
            () -> coloredSaltglass(DyeColor.RED));

    public static final DeferredBlock<Block> ORANGE_SALTGLASS = register("orange_saltglass",
            () -> coloredSaltglass(DyeColor.ORANGE));

    public static final DeferredBlock<Block> YELLOW_SALTGLASS = register("yellow_saltglass",
            () -> coloredSaltglass(DyeColor.YELLOW));

    public static final DeferredBlock<Block> GREEN_SALTGLASS = register("green_saltglass",
            () -> coloredSaltglass(DyeColor.GREEN));

    public static final DeferredBlock<Block> LIME_SALTGLASS = register("lime_saltglass",
            () -> coloredSaltglass(DyeColor.LIME));

    public static final DeferredBlock<Block> LIGHT_BLUE_SALTGLASS = register("light_blue_saltglass",
            () -> coloredSaltglass(DyeColor.LIGHT_BLUE));

    public static final DeferredBlock<Block> BLUE_SALTGLASS = register("blue_saltglass",
            () -> coloredSaltglass(DyeColor.BLUE));

    public static final DeferredBlock<Block> PURPLE_SALTGLASS = register("purple_saltglass",
            () -> coloredSaltglass(DyeColor.PURPLE));

    public static final DeferredBlock<Block> MAGENTA_SALTGLASS = register("magenta_saltglass",
            () -> coloredSaltglass(DyeColor.MAGENTA));

    public static final DeferredBlock<Block> PINK_SALTGLASS = register("pink_saltglass",
            () -> coloredSaltglass(DyeColor.PINK));

    public static final DeferredBlock<Block> WHITE_SALTGLASS = register("white_saltglass",
            () -> coloredSaltglass(DyeColor.WHITE));

    public static final DeferredBlock<Block> LIGHT_GRAY_SALTGLASS = register("light_gray_saltglass",
            () -> coloredSaltglass(DyeColor.LIGHT_GRAY));

    public static final DeferredBlock<Block> GRAY_SALTGLASS = register("gray_saltglass",
            () -> coloredSaltglass(DyeColor.GRAY));

    public static final DeferredBlock<Block> BLACK_SALTGLASS = register("black_saltglass",
            () -> coloredSaltglass(DyeColor.BLACK));

    public static final DeferredBlock<Block> BROWN_SALTGLASS = register("brown_saltglass",
            () -> coloredSaltglass(DyeColor.BROWN));

    public static final DeferredBlock<Block> CYAN_SALTGLASS = register("cyan_saltglass",
            () -> coloredSaltglass(DyeColor.CYAN));

    public static final DeferredBlock<Block> SALTLAMP = register("saltlamp",
            () -> coloredSaltLamp(DyeColor.CYAN));

    public static final DeferredBlock<Block> RED_SALTLAMP = register("red_saltlamp",
            () -> coloredSaltLamp(DyeColor.RED));

    public static final DeferredBlock<Block> ORANGE_SALTLAMP = register("orange_saltlamp",
            () -> coloredSaltLamp(DyeColor.ORANGE));

    public static final DeferredBlock<Block> YELLOW_SALTLAMP = register("yellow_saltlamp",
            () -> coloredSaltLamp(DyeColor.YELLOW));

    public static final DeferredBlock<Block> LIME_SALTLAMP = register("lime_saltlamp",
            () -> coloredSaltLamp(DyeColor.LIME));

    public static final DeferredBlock<Block> GREEN_SALTLAMP = register("green_saltlamp",
            () -> coloredSaltLamp(DyeColor.GREEN));

    public static final DeferredBlock<Block> CYAN_SALTLAMP = register("cyan_saltlamp",
            () -> coloredSaltLamp(DyeColor.CYAN));

    public static final DeferredBlock<Block> LIGHT_BLUE_SALTLAMP = register("light_blue_saltlamp",
            () -> coloredSaltLamp(DyeColor.LIGHT_BLUE));

    public static final DeferredBlock<Block> BLUE_SALTLAMP = register("blue_saltlamp",
            () -> coloredSaltLamp(DyeColor.BLUE));

    public static final DeferredBlock<Block> PURPLE_SALTLAMP = register("purple_saltlamp",
            () -> coloredSaltLamp(DyeColor.PURPLE));

    public static final DeferredBlock<Block> MAGENTA_SALTLAMP = register("magenta_saltlamp",
            () -> coloredSaltLamp(DyeColor.MAGENTA));

    public static final DeferredBlock<Block> PINK_SALTLAMP = register("pink_saltlamp",
            () -> coloredSaltLamp(DyeColor.PINK));

    public static final DeferredBlock<Block> WHITE_SALTLAMP = register("white_saltlamp",
            () -> coloredSaltLamp(DyeColor.WHITE));

    public static final DeferredBlock<Block> LIGHT_GRAY_SALTLAMP = register("light_gray_saltlamp",
            () -> coloredSaltLamp(DyeColor.LIGHT_GRAY));

    public static final DeferredBlock<Block> GRAY_SALTLAMP = register("gray_saltlamp",
            () -> coloredSaltLamp(DyeColor.GRAY));

    public static final DeferredBlock<Block> BLACK_SALTLAMP = register("black_saltlamp",
            () -> coloredSaltLamp(DyeColor.BLACK));

    public static final DeferredBlock<Block> BROWN_SALTLAMP = register("brown_saltlamp",
            () -> coloredSaltLamp(DyeColor.BROWN));

    public static final DeferredBlock<FarebulbBlock> FAREBULB = register("farebulb",
            () -> new FarebulbBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2.0f, 0.0f).sound(SoundType.WET_SPONGE)
                    .pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> MUDROCK = register("mudrock",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_CYAN).strength(1.4f, 2.0f).sound(SoundType.PACKED_MUD).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> MUDROCK_STAIRS = register("mudrock_stairs",
            () -> new StairBlock(MUDROCK.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_CYAN).strength(1.4f, 2.0f).sound(SoundType.PACKED_MUD).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> MUDROCK_SLAB = register("mudrock_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_CYAN).strength(1.4f, 2.0f).sound(SoundType.PACKED_MUD).requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> MUDROCK_WALL = register("mudrock_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_CYAN).strength(1.4f, 2.0f).sound(SoundType.PACKED_MUD).requiresCorrectToolForDrops()));


    private static <T extends Block> DeferredBlock<T> register(String name, Supplier<T> block){
        return BLOCKS.register(name, block);
    }

    private static Block coloredSaltglass(DyeColor color) {
        return new StainedGlassBlock(
                color,
                BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)
                        .mapColor(color)
                        .strength(0.4F));
    }

    private static Block coloredSaltLamp(DyeColor color) {
        return new SaltLampBlock(BlockBehaviour.Properties.of().mapColor(color).strength(1.0f)
                    .forceSolidOn().sound(SoundType.GLASS).lightLevel(l -> 15).noOcclusion()
                .pushReaction(PushReaction.DESTROY).requiresCorrectToolForDrops());
    }

    public static void registerBlocks(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}