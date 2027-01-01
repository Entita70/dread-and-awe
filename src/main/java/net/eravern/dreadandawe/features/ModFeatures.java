package net.eravern.dreadandawe.features;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.features.configuration.LunaSaltPileConfiguration;
import net.eravern.dreadandawe.features.configuration.TuffSpireConfiguration;
import net.eravern.dreadandawe.features.configuration.UmbraColonyConfiguration;
import net.eravern.dreadandawe.features.custom.LunaSaltPileFeature;
import net.eravern.dreadandawe.features.custom.TuffSpireFeature;
import net.eravern.dreadandawe.features.custom.UmbraColonyFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, DreadAndAwe.MODID);


    public static final Supplier<UmbraColonyFeature> UMBRA_COLONY_FEATURE =
            FEATURES.register("umbra_colony", () -> new UmbraColonyFeature(UmbraColonyConfiguration.CODEC));

    public static final Supplier<LunaSaltPileFeature> LUNA_SALT_PILE_FEATURE =
            FEATURES.register("luna_salt_pile", () -> new LunaSaltPileFeature(LunaSaltPileConfiguration.CODEC));

    public static final Supplier<TuffSpireFeature> TUFF_SPIRE_FEATURE =
            FEATURES.register("tuff_spire", () -> new TuffSpireFeature(TuffSpireConfiguration.CODEC));


    public static void registerFeatures(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }

}
