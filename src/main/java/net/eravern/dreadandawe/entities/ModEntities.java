package net.eravern.dreadandawe.entities;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.*;
import net.eravern.dreadandawe.entities.entities.projectiles.SteakProjectile;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, DreadAndAwe.MODID);


    public static final Supplier<EntityType<DwellerSproutEntity>> DWELLER_SPROUT =
            ENTITIES.register("dweller_sprout", () -> EntityType.Builder.of(DwellerSproutEntity::new, MobCategory.MONSTER)
                    .sized(0.5f, 0.6f).eyeHeight(0.35f).build("dweller_sprout"));

    public static final Supplier<EntityType<DwellerEntity>> DWELLER =
            ENTITIES.register("dweller", () -> EntityType.Builder.of(DwellerEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 1.6f).eyeHeight(1.4f).build("dweller"));

    public static final Supplier<EntityType<LickerEntity>> LICKER =
            ENTITIES.register("licker", () -> EntityType.Builder.of(LickerEntity::new, MobCategory.CREATURE)
                    .sized(1.4f, 1.2f).eyeHeight(1.1f).build("licker"));

    public static final Supplier<EntityType<ScuttlerEntity>> SCUTTLER =
            ENTITIES.register("scuttler", () -> EntityType.Builder.of(ScuttlerEntity::new, MobCategory.CREATURE)
                    .sized(0.8f, 1.1f).eyeHeight(0.7f).build("scuttler"));

    public static final Supplier<EntityType<PeakbackEntity>> PEAKBACK =
            ENTITIES.register("peakback", () -> EntityType.Builder.of(PeakbackEntity::new, MobCategory.MONSTER)
                    .sized(1.8f, 2.2f).eyeHeight(1.6f).build("peakback"));

    public static final Supplier<EntityType<RoverEntity>> ROVER =
            ENTITIES.register("rover", () -> EntityType.Builder.of(RoverEntity::new, MobCategory.CREATURE)
                    .sized(0.8f, 0.4f).eyeHeight(0.3f).ridingOffset(0.4f).build("rover"));

    public static final Supplier<EntityType<ScoundrelEntity>> SCOUNDREL =
            ENTITIES.register("scoundrel", () -> EntityType.Builder.of(ScoundrelEntity::new, MobCategory.MONSTER)
                    .sized(0.8f, 1.1f).eyeHeight(0.7f).build("scoundrel"));

    public static final Supplier<EntityType<UmbralEntity>> UMBRAL =
            ENTITIES.register("umbral", () -> EntityType.Builder.of(UmbralEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F).eyeHeight(1.74F).passengerAttachments(2.075F)
                    .ridingOffset(-0.7F).clientTrackingRange(8).build("umbral"));

    public static final Supplier<EntityType<SteakProjectile>> STEAK =
            ENTITIES.register("steak", () -> EntityType.Builder.<SteakProjectile>of(SteakProjectile::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).eyeHeight(0.13F).clientTrackingRange(4).updateInterval(20)
                    .build("steak"));

    public static void registerEntities(IEventBus eventBus){
        ENTITIES.register(eventBus);
    }

}
