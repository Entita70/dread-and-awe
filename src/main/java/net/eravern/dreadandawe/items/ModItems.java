package net.eravern.dreadandawe.items;


import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.entities.ModEntities;
import net.eravern.dreadandawe.features.keys.ModLootTables;
import net.eravern.dreadandawe.items.custom.DwellerBowItem;
import net.eravern.dreadandawe.items.custom.HardRockItem;
import net.eravern.dreadandawe.items.custom.ModFoodProperties;
import net.eravern.dreadandawe.items.custom.tools.*;
import net.eravern.dreadandawe.util.ModTiers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {


    public static final ResourceLocation BASE_ATTACK_KNOCKBACK_ID = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "base_attack_knockback");


    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DreadAndAwe.MODID);

    public static final DeferredItem<Item> CURIOSIUM_GATE = ITEMS.register("curiosium_gate",
            () -> new BlockItem(ModBlocks.CURIOSIUM_GATE.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> DWELLER_ROOT = ITEMS.register("dweller_root",
            () -> new Item(new Item.Properties().food(ModFoodProperties.DWELLER_ROOT)));

    public static final DeferredItem<Item> DWELLER_BOW = ITEMS.register("dweller_bow",
            () -> new DwellerBowItem(new Item.Properties().durability(276)));

    public static final DeferredItem<Item> RAW_ALIEN_CHOP = ITEMS.register("raw_alien_chop",
            () -> new Item(new Item.Properties().food(ModFoodProperties.RAW_ALIEN_CHOP)));

    public static final DeferredItem<Item> COOKED_ALIEN_CHOP = ITEMS.register("cooked_alien_chop",
            () -> new Item(new Item.Properties().food(ModFoodProperties.COOKED_ALIEN_CHOP)));

    public static final DeferredItem<Item> FARENUT = ITEMS.register("farenut",
            () -> new Item(new Item.Properties().food(ModFoodProperties.FARENUT)));

    public static final DeferredItem<Item> ROASTED_FARENUT = ITEMS.register("roasted_farenut",
            () -> new Item(new Item.Properties().food(ModFoodProperties.ROASTED_FARENUT)));

    public static final DeferredItem<HardRockItem> HARDROCK = ITEMS.register("hardrock",
            () -> new HardRockItem(ModLootTables.HARDROCK, new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> CURIOSIUM_SHARD = ITEMS.register("curiosium_shard",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> CURIOSIUM_CRYSTAL = ITEMS.register("curiosium_crystal",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> VIOLET_OPAL = ITEMS.register("violet_opal",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> VIOLET_OPAL_SWORD = ITEMS.register("violet_opal_sword",
            () -> new KnockbackSwordItem(ModTiers.VIOLET_OPAL, new Item.Properties().attributes(KnockbackSwordItem.createAttributes(ModTiers.VIOLET_OPAL, 3.0f, -2.4f, 1.5f))));

    public static final DeferredItem<Item> VIOLET_OPAL_PICKAXE = ITEMS.register("violet_opal_pickaxe",
            () -> new KnockbackPickaxeItem(ModTiers.VIOLET_OPAL, new Item.Properties().attributes(KnockbackSwordItem.createAttributes(ModTiers.VIOLET_OPAL, 1.5f, -2.8f, 1.5f))));

    public static final DeferredItem<Item> VIOLET_OPAL_AXE = ITEMS.register("violet_opal_axe",
            () -> new KnockbackAxeItem(ModTiers.VIOLET_OPAL, new Item.Properties().attributes(KnockbackSwordItem.createAttributes(ModTiers.VIOLET_OPAL, 4.0f, -3.0f, 1.5f))));

    public static final DeferredItem<Item> VIOLET_OPAL_SHOVEL = ITEMS.register("violet_opal_shovel",
            () -> new KnockbackShovelItem(ModTiers.VIOLET_OPAL, new Item.Properties().attributes(KnockbackSwordItem.createAttributes(ModTiers.VIOLET_OPAL, 1.0f, -3.0f, 1.5f))));

    public static final DeferredItem<Item> VIOLET_OPAL_HOE = ITEMS.register("violet_opal_hoe",
            () -> new KnockbackHoeItem(ModTiers.VIOLET_OPAL, new Item.Properties().attributes(KnockbackSwordItem.createAttributes(ModTiers.VIOLET_OPAL, -2.0f, -0.0f, 2.0f))));

    public static final DeferredItem<Item> VIOLET_OPAL_HELMET = ITEMS.register("violet_opal_helmet",
            () -> new VioletArmorItem(ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(41))));

    public static final DeferredItem<Item> VIOLET_OPAL_CHESTPLATE = ITEMS.register("violet_opal_chestplate",
            () -> new VioletArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(41))));

    public static final DeferredItem<Item> VIOLET_OPAL_LEGGINGS = ITEMS.register("violet_opal_leggings",
            () -> new VioletArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(41))));

    public static final DeferredItem<Item> VIOLET_OPAL_BOOTS = ITEMS.register("violet_opal_boots",
            () -> new VioletArmorItem(ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(41))));

    public static final DeferredItem<Item> SATELLITE_CHARGE = ITEMS.register("satellite_charge",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> CURIOSIUM_ORE = ITEMS.register("curiosium_ore",
            () -> new BlockItem(ModBlocks.CURIOSIUM_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> DEEPSLATE_CURIOSIUM_ORE = ITEMS.register("deepslate_curiosium_ore",
            () -> new BlockItem(ModBlocks.DEEPSLATE_CURIOSIUM_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> CURIOSIUM_BLOCK = ITEMS.register("curiosium_block",
            () -> new BlockItem(ModBlocks.CURIOSIUM_BLOCK.get(), new Item.Properties()));

    public static final DeferredItem<Item> FERRIUM_NUGGET = ITEMS.register("ferrium_nugget",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> VIOLET_OPAL_BLOCK = ITEMS.register("violet_opal_block",
            () -> new BlockItem(ModBlocks.VIOLET_OPAL_BLOCK.get(), new Item.Properties()));

    public static final DeferredItem<Item> CURIOSIUM_LAMP = ITEMS.register("curiosium_lamp",
            () -> new BlockItem(ModBlocks.CURIOSIUM_LAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> FERRIUM_INGOT = ITEMS.register("ferrium_ingot",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> FERRIUM_BLOCK = ITEMS.register("ferrium_block",
            () -> new BlockItem(ModBlocks.FERRIUM_BLOCK.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE = ITEMS.register("moonstone",
            () -> new BlockItem(ModBlocks.MOONSTONE.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_STAIRS = ITEMS.register("moonstone_stairs",
            () -> new BlockItem(ModBlocks.MOONSTONE_STAIRS.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_SLAB = ITEMS.register("moonstone_slab",
            () -> new BlockItem(ModBlocks.MOONSTONE_SLAB.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_WALL = ITEMS.register("moonstone_wall",
            () -> new BlockItem(ModBlocks.MOONSTONE_WALL.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_TILES = ITEMS.register("moonstone_tiles",
            () -> new BlockItem(ModBlocks.MOONSTONE_TILES.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_TILES_STAIRS = ITEMS.register("moonstone_tiles_stairs",
            () -> new BlockItem(ModBlocks.MOONSTONE_TILES_STAIRS.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_TILES_SLAB = ITEMS.register("moonstone_tiles_slab",
            () -> new BlockItem(ModBlocks.MOONSTONE_TILES_SLAB.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_TILES_WALL = ITEMS.register("moonstone_tiles_wall",
            () -> new BlockItem(ModBlocks.MOONSTONE_TILES_WALL.get(), new Item.Properties()));

    public static final DeferredItem<Item> COBBLED_MOONSTONE = ITEMS.register("cobbled_moonstone",
            () -> new BlockItem(ModBlocks.COBBLED_MOONSTONE.get(), new Item.Properties()));

    public static final DeferredItem<Item> COBBLED_MOONSTONE_STAIRS = ITEMS.register("cobbled_moonstone_stairs",
            () -> new BlockItem(ModBlocks.COBBLED_MOONSTONE_STAIRS.get(), new Item.Properties()));

    public static final DeferredItem<Item> COBBLED_MOONSTONE_SLAB = ITEMS.register("cobbled_moonstone_slab",
            () -> new BlockItem(ModBlocks.COBBLED_MOONSTONE_SLAB.get(), new Item.Properties()));

    public static final DeferredItem<Item> COBBLED_MOONSTONE_WALL = ITEMS.register("cobbled_moonstone_wall",
            () -> new BlockItem(ModBlocks.COBBLED_MOONSTONE_WALL.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE = ITEMS.register("lunar_deepstone",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_STAIRS = ITEMS.register("lunar_deepstone_stairs",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_STAIRS.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_SLAB = ITEMS.register("lunar_deepstone_slab",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_SLAB.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_WALL = ITEMS.register("lunar_deepstone_wall",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_WALL.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_BRICKS = ITEMS.register("lunar_deepstone_bricks",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_BRICKS.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_PILLAR = ITEMS.register("lunar_deepstone_pillar",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_PILLAR.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_BRICKS_STAIRS = ITEMS.register("lunar_deepstone_bricks_stairs",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_BRICKS_STAIRS.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_BRICKS_SLAB = ITEMS.register("lunar_deepstone_bricks_slab",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_BRICKS_SLAB.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_BRICKS_WALL = ITEMS.register("lunar_deepstone_bricks_wall",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_BRICKS_WALL.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_COAL_ORE = ITEMS.register("moonstone_coal_ore",
            () -> new BlockItem(ModBlocks.MOONSTONE_COAL_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_IRON_ORE = ITEMS.register("moonstone_iron_ore",
            () -> new BlockItem(ModBlocks.MOONSTONE_IRON_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_GOLD_ORE = ITEMS.register("moonstone_gold_ore",
            () -> new BlockItem(ModBlocks.MOONSTONE_GOLD_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_CURIOSIUM_ORE = ITEMS.register("moonstone_curiosium_ore",
            () -> new BlockItem(ModBlocks.MOONSTONE_CURIOSIUM_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> MOONSTONE_VIOLET_OPAL_ORE = ITEMS.register("moonstone_violet_opal_ore",
            () -> new BlockItem(ModBlocks.MOONSTONE_VIOLET_OPAL_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_COAL_ORE = ITEMS.register("lunar_deepstone_coal_ore",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_COAL_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_IRON_ORE = ITEMS.register("lunar_deepstone_iron_ore",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_IRON_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_GOLD_ORE = ITEMS.register("lunar_deepstone_gold_ore",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_GOLD_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_CURIOSIUM_ORE = ITEMS.register("lunar_deepstone_curiosium_ore",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_CURIOSIUM_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNAR_DEEPSTONE_VIOLET_OPAL_ORE = ITEMS.register("lunar_deepstone_violet_opal_ore",
            () -> new BlockItem(ModBlocks.LUNAR_DEEPSTONE_VIOLET_OPAL_ORE.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRAL_GROWTH = ITEMS.register("umbral_growth",
            () -> new BlockItem(ModBlocks.UMBRAL_GROWTH.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_STEM = ITEMS.register("umbra_stem",
            () -> new BlockItem(ModBlocks.UMBRA_STEM.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_HYPHAE = ITEMS.register("umbra_hyphae",
            () -> new BlockItem(ModBlocks.UMBRA_HYPHAE.get(), new Item.Properties()));

    public static final DeferredItem<Item> STRIPPED_UMBRA_STEM = ITEMS.register("stripped_umbra_stem",
            () -> new BlockItem(ModBlocks.STRIPPED_UMBRA_STEM.get(), new Item.Properties()));

    public static final DeferredItem<Item> STRIPPED_UMBRA_HYPHAE = ITEMS.register("stripped_umbra_hyphae",
            () -> new BlockItem(ModBlocks.STRIPPED_UMBRA_HYPHAE.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_PLANKS = ITEMS.register("umbra_planks",
            () -> new BlockItem(ModBlocks.UMBRA_PLANKS.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_SLAB = ITEMS.register("umbra_slab",
            () -> new BlockItem(ModBlocks.UMBRA_SLAB.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_STAIRS = ITEMS.register("umbra_stairs",
            () -> new BlockItem(ModBlocks.UMBRA_STAIRS.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_FENCE = ITEMS.register("umbra_fence",
            () -> new BlockItem(ModBlocks.UMBRA_FENCE.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_FENCE_GATE = ITEMS.register("umbra_fence_gate",
            () -> new BlockItem(ModBlocks.UMBRA_FENCE_GATE.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_PRESSURE_PLATE = ITEMS.register("umbra_pressure_plate",
            () -> new BlockItem(ModBlocks.UMBRA_PRESSURE_PLATE.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_BUTTON = ITEMS.register("umbra_button",
            () -> new BlockItem(ModBlocks.UMBRA_BUTTON.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_TRAPDOOR = ITEMS.register("umbra_trapdoor",
            () -> new BlockItem(ModBlocks.UMBRA_TRAPDOOR.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_DOOR = ITEMS.register("umbra_door",
            () -> new DoubleHighBlockItem(ModBlocks.UMBRA_DOOR.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNA_SALT = ITEMS.register("luna_salt",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_LUNA_SALT = ITEMS.register("raw_luna_salt",
            () -> new BlockItem(ModBlocks.RAW_LUNA_SALT.get(), new Item.Properties()));

    public static final DeferredItem<Item> LUNA_SALT_CLUSTER = ITEMS.register("luna_salt_cluster",
            () -> new BlockItem(ModBlocks.LUNA_SALT_CLUSTER.get(), new Item.Properties()));

    public static final DeferredItem<Item> SALTGLASS = ITEMS.register("saltglass",
            () -> new BlockItem(ModBlocks.SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> RED_SALTGLASS = ITEMS.register("red_saltglass",
            () -> new BlockItem(ModBlocks.RED_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> ORANGE_SALTGLASS = ITEMS.register("orange_saltglass",
            () -> new BlockItem(ModBlocks.ORANGE_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> YELLOW_SALTGLASS = ITEMS.register("yellow_saltglass",
            () -> new BlockItem(ModBlocks.YELLOW_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> GREEN_SALTGLASS = ITEMS.register("green_saltglass",
            () -> new BlockItem(ModBlocks.GREEN_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> LIME_SALTGLASS = ITEMS.register("lime_saltglass",
            () -> new BlockItem(ModBlocks.LIME_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> BLUE_SALTGLASS = ITEMS.register("blue_saltglass",
            () -> new BlockItem(ModBlocks.BLUE_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> CYAN_SALTGLASS = ITEMS.register("cyan_saltglass",
            () -> new BlockItem(ModBlocks.CYAN_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> LIGHT_BLUE_SALTGLASS = ITEMS.register("light_blue_saltglass",
            () -> new BlockItem(ModBlocks.LIGHT_BLUE_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> PURPLE_SALTGLASS = ITEMS.register("purple_saltglass",
            () -> new BlockItem(ModBlocks.PURPLE_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> MAGENTA_SALTGLASS = ITEMS.register("magenta_saltglass",
            () -> new BlockItem(ModBlocks.MAGENTA_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> PINK_SALTGLASS = ITEMS.register("pink_saltglass",
            () -> new BlockItem(ModBlocks.PINK_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> WHITE_SALTGLASS = ITEMS.register("white_saltglass",
            () -> new BlockItem(ModBlocks.WHITE_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> LIGHT_GRAY_SALTGLASS = ITEMS.register("light_gray_saltglass",
            () -> new BlockItem(ModBlocks.LIGHT_GRAY_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> GRAY_SALTGLASS = ITEMS.register("gray_saltglass",
            () -> new BlockItem(ModBlocks.GRAY_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> BLACK_SALTGLASS = ITEMS.register("black_saltglass",
            () -> new BlockItem(ModBlocks.BLACK_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> BROWN_SALTGLASS = ITEMS.register("brown_saltglass",
            () -> new BlockItem(ModBlocks.BROWN_SALTGLASS.get(), new Item.Properties()));

    public static final DeferredItem<Item> SALTLAMP = ITEMS.register("saltlamp",
            () -> new BlockItem(ModBlocks.SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> RED_SALTLAMP = ITEMS.register("red_saltlamp",
            () -> new BlockItem(ModBlocks.RED_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> ORANGE_SALTLAMP = ITEMS.register("orange_saltlamp",
            () -> new BlockItem(ModBlocks.ORANGE_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> YELLOW_SALTLAMP = ITEMS.register("yellow_saltlamp",
            () -> new BlockItem(ModBlocks.YELLOW_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> LIME_SALTLAMP = ITEMS.register("lime_saltlamp",
            () -> new BlockItem(ModBlocks.LIME_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> GREEN_SALTLAMP = ITEMS.register("green_saltlamp",
            () -> new BlockItem(ModBlocks.GREEN_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> CYAN_SALTLAMP = ITEMS.register("cyan_saltlamp",
            () -> new BlockItem(ModBlocks.CYAN_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> LIGHT_BLUE_SALTLAMP = ITEMS.register("light_blue_saltlamp",
            () -> new BlockItem(ModBlocks.LIGHT_BLUE_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> BLUE_SALTLAMP = ITEMS.register("blue_saltlamp",
            () -> new BlockItem(ModBlocks.BLUE_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> PURPLE_SALTLAMP = ITEMS.register("purple_saltlamp",
            () -> new BlockItem(ModBlocks.PURPLE_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> MAGENTA_SALTLAMP = ITEMS.register("magenta_saltlamp",
            () -> new BlockItem(ModBlocks.MAGENTA_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> PINK_SALTLAMP = ITEMS.register("pink_saltlamp",
            () -> new BlockItem(ModBlocks.PINK_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> WHITE_SALTLAMP = ITEMS.register("white_saltlamp",
            () -> new BlockItem(ModBlocks.WHITE_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> LIGHT_GRAY_SALTLAMP = ITEMS.register("light_gray_saltlamp",
            () -> new BlockItem(ModBlocks.LIGHT_GRAY_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> GRAY_SALTLAMP = ITEMS.register("gray_saltlamp",
            () -> new BlockItem(ModBlocks.GRAY_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> BLACK_SALTLAMP = ITEMS.register("black_saltlamp",
            () -> new BlockItem(ModBlocks.BLACK_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> BROWN_SALTLAMP = ITEMS.register("brown_saltlamp",
            () -> new BlockItem(ModBlocks.BROWN_SALTLAMP.get(), new Item.Properties()));

    public static final DeferredItem<Item> FAREBULB = ITEMS.register("farebulb",
            () -> new BlockItem(ModBlocks.FAREBULB.get(), new Item.Properties()));

    public static final DeferredItem<Item> MUDROCK = ITEMS.register("mudrock",
            () -> new BlockItem(ModBlocks.MUDROCK.get(), new Item.Properties()));

    public static final DeferredItem<Item> MUDROCK_STAIRS = ITEMS.register("mudrock_stairs",
            () -> new BlockItem(ModBlocks.MUDROCK_STAIRS.get(), new Item.Properties()));

    public static final DeferredItem<Item> MUDROCK_SLAB = ITEMS.register("mudrock_slab",
            () -> new BlockItem(ModBlocks.MUDROCK_SLAB.get(), new Item.Properties()));

    public static final DeferredItem<Item> MUDROCK_WALL = ITEMS.register("mudrock_wall",
            () -> new BlockItem(ModBlocks.MUDROCK_WALL.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_SPROUTS = ITEMS.register("umbra_sprouts",
            () -> new BlockItem(ModBlocks.UMBRA_SPROUTS.get(), new Item.Properties()));

    public static final DeferredItem<Item> UMBRA_CORAL = ITEMS.register("umbra_coral",
            () -> new BlockItem(ModBlocks.UMBRA_CORAL.get(), new Item.Properties()));

    public static final DeferredItem<Item> COOKED_UMBRA_CORAL = ITEMS.register("cooked_umbra_coral",
            () -> new Item(new Item.Properties().food(ModFoodProperties.COOKED_UMBRA_CORAL)));

    public static final DeferredItem<Item> UMBRA_ON_A_STICK = ITEMS.register("umbra_on_a_stick",
            () -> new FoodOnAStickItem<>(new Item.Properties().durability(45), ModEntities.ROVER.get(), 5));

    public static final DeferredItem<Item> DWELLER_SPROUT_SPAWN_EGG = ITEMS.register("dweller_sprout_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.DWELLER_SPROUT, 6178102, 16711847, new Item.Properties()));

    public static final DeferredItem<Item> DWELLER_SPAWN_EGG = ITEMS.register("dweller_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.DWELLER,4662283 , 13904537, new Item.Properties()));

    public static final DeferredItem<Item> LICKER_SPAWN_EGG = ITEMS.register("licker_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.LICKER,2106745 , 7572119, new Item.Properties()));

    public static final DeferredItem<Item> SCUTTLER_SPAWN_EGG = ITEMS.register("scuttler_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.SCUTTLER,5867978 , 11010118, new Item.Properties()));

    public static final DeferredItem<Item> SCOUNDREL_SPAWN_EGG = ITEMS.register("scoundrel_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.SCOUNDREL,917519 , 11534433, new Item.Properties()));

    public static final DeferredItem<Item> UMBRAL_SPAWN_EGG = ITEMS.register("umbral_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.UMBRAL,3872316 , 12755915, new Item.Properties()));

    public static final DeferredItem<Item> PEAKBACK_SPAWN_EGG = ITEMS.register("peakback_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.PEAKBACK,9533303 , 4794665, new Item.Properties()));

    public static final DeferredItem<Item> ROVER_SPAWN_EGG = ITEMS.register("rover_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.ROVER,9085368 , 16747495, new Item.Properties()));


    public static void registerItems(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
