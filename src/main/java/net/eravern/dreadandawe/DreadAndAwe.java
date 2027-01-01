package net.eravern.dreadandawe;

import com.mojang.logging.LogUtils;
import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.entities.ModEntities;
import net.eravern.dreadandawe.features.ModFeatures;
import net.eravern.dreadandawe.items.ModItems;
import net.eravern.dreadandawe.mob_effects.ModMobEffects;
import net.eravern.dreadandawe.particle.ModParticles;
import net.eravern.dreadandawe.potions.ModPotions;
import net.eravern.dreadandawe.util.ModArmorMaterials;
import net.eravern.dreadandawe.util.ModAttributes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(DreadAndAwe.MODID)
public class DreadAndAwe {
    public static final String MODID = "dreadandawe";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DREAD_AND_AWE_TAB = CREATIVE_MODE_TABS.register("dread_and_awe_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.dread_and_awe_tab"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ModItems.CURIOSIUM_CRYSTAL.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModItems.CURIOSIUM_SHARD.get());
                output.accept(ModItems.CURIOSIUM_CRYSTAL.get());
                output.accept(ModItems.CURIOSIUM_ORE.get());
                output.accept(ModItems.DEEPSLATE_CURIOSIUM_ORE.get());
                output.accept(ModItems.CURIOSIUM_BLOCK.get());
                output.accept(ModItems.FERRIUM_NUGGET.get());
                output.accept(ModItems.FERRIUM_INGOT.get());
                output.accept(ModItems.FERRIUM_BLOCK.get());
                output.accept(ModItems.CURIOSIUM_LAMP.get());
                output.accept(ModItems.CURIOSIUM_GATE.get());
                output.accept(ModItems.SATELLITE_CHARGE.get());
                output.accept(ModItems.VIOLET_OPAL.get());
                output.accept(ModItems.VIOLET_OPAL_BLOCK.get());
                output.accept(ModItems.MOONSTONE.get());
                output.accept(ModItems.MOONSTONE_STAIRS.get());
                output.accept(ModItems.MOONSTONE_SLAB.get());
                output.accept(ModItems.MOONSTONE_WALL.get());
                output.accept(ModItems.MOONSTONE_COAL_ORE.get());
                output.accept(ModItems.MOONSTONE_IRON_ORE.get());
                output.accept(ModItems.MOONSTONE_GOLD_ORE.get());
                output.accept(ModItems.MOONSTONE_CURIOSIUM_ORE.get());
                output.accept(ModItems.MOONSTONE_VIOLET_OPAL_ORE.get());
                output.accept(ModItems.COBBLED_MOONSTONE.get());
                output.accept(ModItems.COBBLED_MOONSTONE_STAIRS.get());
                output.accept(ModItems.COBBLED_MOONSTONE_SLAB.get());
                output.accept(ModItems.COBBLED_MOONSTONE_WALL.get());
                output.accept(ModItems.MOONSTONE_TILES.get());
                output.accept(ModItems.MOONSTONE_TILES_STAIRS.get());
                output.accept(ModItems.MOONSTONE_TILES_SLAB.get());
                output.accept(ModItems.MOONSTONE_TILES_WALL.get());
                output.accept(ModItems.LUNAR_DEEPSTONE.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_STAIRS.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_SLAB.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_WALL.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_COAL_ORE.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_IRON_ORE.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_GOLD_ORE.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_CURIOSIUM_ORE.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_VIOLET_OPAL_ORE.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_BRICKS.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_BRICKS_STAIRS.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_BRICKS_SLAB.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_BRICKS_WALL.get());
                output.accept(ModItems.LUNAR_DEEPSTONE_PILLAR.get());
                output.accept(ModItems.UMBRAL_GROWTH.get());
                output.accept(ModItems.UMBRA_STEM.get());
                output.accept(ModItems.STRIPPED_UMBRA_STEM.get());
                output.accept(ModItems.UMBRA_HYPHAE.get());
                output.accept(ModItems.STRIPPED_UMBRA_HYPHAE.get());
                output.accept(ModItems.UMBRA_PLANKS.get());
                output.accept(ModItems.UMBRA_STAIRS.get());
                output.accept(ModItems.UMBRA_SLAB.get());
                output.accept(ModItems.UMBRA_FENCE.get());
                output.accept(ModItems.UMBRA_FENCE_GATE.get());
                output.accept(ModItems.UMBRA_DOOR.get());
                output.accept(ModItems.UMBRA_TRAPDOOR.get());
                output.accept(ModItems.UMBRA_PRESSURE_PLATE.get());
                output.accept(ModItems.UMBRA_BUTTON.get());
                output.accept(ModItems.UMBRA_SPROUTS.get());
                output.accept(ModItems.UMBRA_CORAL.get());
                output.accept(ModItems.COOKED_UMBRA_CORAL.get());
                output.accept(ModItems.FARENUT.get());
                output.accept(ModItems.ROASTED_FARENUT.get());
                output.accept(ModItems.FAREBULB.get());
                output.accept(ModItems.RAW_LUNA_SALT.get());
                output.accept(ModItems.LUNA_SALT_CLUSTER.get());
                output.accept(ModItems.LUNA_SALT.get());
                output.accept(ModItems.SALTGLASS.get());
                output.accept(ModItems.WHITE_SALTGLASS.get());
                output.accept(ModItems.LIGHT_GRAY_SALTGLASS.get());
                output.accept(ModItems.GRAY_SALTGLASS.get());
                output.accept(ModItems.BLACK_SALTGLASS.get());
                output.accept(ModItems.BROWN_SALTGLASS.get());
                output.accept(ModItems.RED_SALTGLASS.get());
                output.accept(ModItems.ORANGE_SALTGLASS.get());
                output.accept(ModItems.YELLOW_SALTGLASS.get());
                output.accept(ModItems.LIME_SALTGLASS.get());
                output.accept(ModItems.GREEN_SALTGLASS.get());
                output.accept(ModItems.CYAN_SALTGLASS.get());
                output.accept(ModItems.LIGHT_BLUE_SALTGLASS.get());
                output.accept(ModItems.BLUE_SALTGLASS.get());
                output.accept(ModItems.PURPLE_SALTGLASS.get());
                output.accept(ModItems.MAGENTA_SALTGLASS.get());
                output.accept(ModItems.PINK_SALTGLASS.get());
                output.accept(ModItems.SALTLAMP.get());
                output.accept(ModItems.WHITE_SALTLAMP.get());
                output.accept(ModItems.LIGHT_GRAY_SALTLAMP.get());
                output.accept(ModItems.GRAY_SALTLAMP.get());
                output.accept(ModItems.BLACK_SALTLAMP.get());
                output.accept(ModItems.BROWN_SALTLAMP.get());
                output.accept(ModItems.RED_SALTLAMP.get());
                output.accept(ModItems.ORANGE_SALTLAMP.get());
                output.accept(ModItems.YELLOW_SALTLAMP.get());
                output.accept(ModItems.LIME_SALTLAMP.get());
                output.accept(ModItems.GREEN_SALTLAMP.get());
                output.accept(ModItems.CYAN_SALTLAMP.get());
                output.accept(ModItems.LIGHT_BLUE_SALTLAMP.get());
                output.accept(ModItems.BLUE_SALTLAMP.get());
                output.accept(ModItems.PURPLE_SALTLAMP.get());
                output.accept(ModItems.MAGENTA_SALTLAMP.get());
                output.accept(ModItems.PINK_SALTLAMP.get());
                output.accept(ModItems.MUDROCK.get());
                output.accept(ModItems.MUDROCK_STAIRS.get());
                output.accept(ModItems.MUDROCK_SLAB.get());
                output.accept(ModItems.MUDROCK_WALL.get());
                output.accept(ModItems.VIOLET_OPAL_SWORD.get());
                output.accept(ModItems.VIOLET_OPAL_PICKAXE.get());
                output.accept(ModItems.VIOLET_OPAL_AXE.get());
                output.accept(ModItems.VIOLET_OPAL_SHOVEL.get());
                output.accept(ModItems.VIOLET_OPAL_HOE.get());
                output.accept(ModItems.VIOLET_OPAL_HELMET.get());
                output.accept(ModItems.VIOLET_OPAL_CHESTPLATE.get());
                output.accept(ModItems.VIOLET_OPAL_LEGGINGS.get());
                output.accept(ModItems.VIOLET_OPAL_BOOTS.get());
                output.accept(ModItems.DWELLER_ROOT.get());
                output.accept(ModItems.DWELLER_BOW);
                output.accept(ModItems.HARDROCK.get());
                output.accept(ModItems.UMBRA_ON_A_STICK);
                output.accept(ModItems.RAW_ALIEN_CHOP.get());
                output.accept(ModItems.COOKED_ALIEN_CHOP.get());
                output.accept(ModItems.DWELLER_SPAWN_EGG);
                output.accept(ModItems.DWELLER_SPROUT_SPAWN_EGG);
                output.accept(ModItems.PEAKBACK_SPAWN_EGG);
                output.accept(ModItems.LICKER_SPAWN_EGG);
                output.accept(ModItems.SCUTTLER_SPAWN_EGG);
                output.accept(ModItems.SCOUNDREL_SPAWN_EGG);
                output.accept(ModItems.ROVER_SPAWN_EGG);
                output.accept(ModItems.UMBRAL_SPAWN_EGG);


            }).build());

    public DreadAndAwe(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);


        CREATIVE_MODE_TABS.register(modEventBus);
        ModItems.registerItems(modEventBus);
        ModBlocks.registerBlocks(modEventBus);
        ModMobEffects.registerMobEffects(modEventBus);
        ModPotions.registerPotions(modEventBus);
        ModEntities.registerEntities(modEventBus);
        ModFeatures.registerFeatures(modEventBus);
        ModArmorMaterials.registerArmorMaterials(modEventBus);
        ModParticles.registerParticles(modEventBus);

        ModAttributes.registerAttributes(modEventBus);

    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.DWELLER_SPAWN_EGG);
            event.accept(ModItems.DWELLER_SPROUT_SPAWN_EGG);
            event.accept(ModItems.PEAKBACK_SPAWN_EGG);
            event.accept(ModItems.LICKER_SPAWN_EGG);
            event.accept(ModItems.SCUTTLER_SPAWN_EGG);
            event.accept(ModItems.ROVER_SPAWN_EGG);
            event.accept(ModItems.SCOUNDREL_SPAWN_EGG);
            event.accept(ModItems.UMBRAL_SPAWN_EGG);

        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}
