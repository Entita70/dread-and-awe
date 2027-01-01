package net.eravern.dreadandawe.events;


import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.ModEntities;
import net.eravern.dreadandawe.entities.client.dweller.DwellerEntityModel;
import net.eravern.dreadandawe.entities.client.dweller_sprout.DwellerSproutEntityModel;
import net.eravern.dreadandawe.entities.client.licker.LickerEntityModel;
import net.eravern.dreadandawe.entities.client.peakback.PeakbackEntityModel;
import net.eravern.dreadandawe.entities.client.rover.RoverEntityModel;
import net.eravern.dreadandawe.entities.client.scoundrel.ScoundrelEntityModel;
import net.eravern.dreadandawe.entities.client.scuttler.ScuttlerEntityModel;
import net.eravern.dreadandawe.entities.entities.*;
import net.eravern.dreadandawe.items.ModItems;
import net.eravern.dreadandawe.potions.ModPotions;
import net.eravern.dreadandawe.worldgen.dimension.ModDimensions;
import net.eravern.dreadandawe.worldgen.dimension.effects.ModEffects;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

@EventBusSubscriber(modid = DreadAndAwe.MODID, value = Dist.CLIENT)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(DwellerSproutEntityModel.LAYER_LOCATION, DwellerSproutEntityModel::createBodyLayer);
        event.registerLayerDefinition(DwellerEntityModel.LAYER_LOCATION, DwellerEntityModel::createBodyLayer);

        event.registerLayerDefinition(PeakbackEntityModel.LAYER_LOCATION, PeakbackEntityModel::createBodyLayer);

        event.registerLayerDefinition(LickerEntityModel.LAYER_LOCATION, LickerEntityModel::createBodyLayer);

        event.registerLayerDefinition(ScuttlerEntityModel.LAYER_LOCATION, ScuttlerEntityModel::createBodyLayer);

        event.registerLayerDefinition(ScoundrelEntityModel.LAYER_LOCATION, ScoundrelEntityModel::createBodyLayer);

        event.registerLayerDefinition(RoverEntityModel.LAYER_LOCATION, RoverEntityModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event){
        event.put(ModEntities.DWELLER_SPROUT.get(), DwellerSproutEntity.createAttributes().build());
        event.put(ModEntities.DWELLER.get(), DwellerEntity.createAttributes().build());

        event.put(ModEntities.PEAKBACK.get(), PeakbackEntity.createAttributes().build());

        event.put(ModEntities.ROVER.get(), RoverEntity.createAttributes().build());

        event.put(ModEntities.LICKER.get(), LickerEntity.createAttributes().build());

        event.put(ModEntities.SCUTTLER.get(), ScuttlerEntity.createAttributes().build());

        event.put(ModEntities.SCOUNDREL.get(), ScoundrelEntity.createAttributes().build());

        event.put(ModEntities.UMBRAL.get(), UmbralEntity.createAttributes().build());

    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event){
        event.register(ModEntities.DWELLER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.LICKER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                LickerEntity::checkLickerSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.SCUTTLER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                ScuttlerEntity::checkScuttlerSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.ROVER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                RoverEntity::checkRoverSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.SCOUNDREL.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                ScoundrelEntity::checkScoundrelSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.UMBRAL.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                UmbralEntity::checkUmbralSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.PEAKBACK.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                PeakbackEntity::checkPeakBackSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);


    }

    @SubscribeEvent
    public static void onBrewingRecipeRegister(RegisterBrewingRecipesEvent event){
        PotionBrewing.Builder builder = event.getBuilder();

        builder.addMix(Potions.AWKWARD, ModItems.DWELLER_ROOT.get(), ModPotions.SPROUTED_POTION);
        builder.addMix(ModPotions.SPROUTED_POTION, Items.GLOWSTONE_DUST, ModPotions.STRONG_SPROUTED_POTION);
        builder.addMix(ModPotions.SPROUTED_POTION, Items.REDSTONE, ModPotions.LONG_SPROUTED_POTION);

    }

    @SubscribeEvent
    public static void registerDimensionSpecialEffects(RegisterDimensionSpecialEffectsEvent event){
        event.register(ModDimensions.LUNA_TYPE_KEY.location(), ModEffects.LUNA_EFFECTS);

    }

}
