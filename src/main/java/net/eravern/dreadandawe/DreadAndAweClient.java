package net.eravern.dreadandawe;

import net.eravern.dreadandawe.entities.ModEntities;
import net.eravern.dreadandawe.entities.client.dweller.DwellerEntityRenderer;
import net.eravern.dreadandawe.entities.client.dweller_sprout.DwellerSproutEntityRenderer;
import net.eravern.dreadandawe.entities.client.licker.LickerEntityRenderer;
import net.eravern.dreadandawe.entities.client.peakback.PeakbackEntityRenderer;
import net.eravern.dreadandawe.entities.client.rover.RoverEntityRenderer;
import net.eravern.dreadandawe.entities.client.scoundrel.ScoundrelEntityRenderer;
import net.eravern.dreadandawe.entities.client.scuttler.ScuttlerEntityRenderer;
import net.eravern.dreadandawe.entities.client.steak.SteakProjectileRenderer;
import net.eravern.dreadandawe.entities.client.umbral.UmbralRenderer;
import net.eravern.dreadandawe.particle.ModParticles;
import net.eravern.dreadandawe.particle.custom.CuriosiumParticles;
import net.eravern.dreadandawe.particle.custom.ShadowParticles;
import net.eravern.dreadandawe.particle.custom.UmbraParticles;
import net.eravern.dreadandawe.util.ModItemProperties;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = DreadAndAwe.MODID, dist = Dist.CLIENT)

@EventBusSubscriber(modid = DreadAndAwe.MODID, value = Dist.CLIENT)

public class DreadAndAweClient {
    public DreadAndAweClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntities.DWELLER_SPROUT.get(), DwellerSproutEntityRenderer::new);
        EntityRenderers.register(ModEntities.DWELLER.get(), DwellerEntityRenderer::new);

        EntityRenderers.register(ModEntities.PEAKBACK.get(), PeakbackEntityRenderer::new);

        EntityRenderers.register(ModEntities.ROVER.get(), RoverEntityRenderer::new);

        EntityRenderers.register(ModEntities.LICKER.get(), LickerEntityRenderer::new);

        EntityRenderers.register(ModEntities.SCUTTLER.get(), ScuttlerEntityRenderer::new);

        EntityRenderers.register(ModEntities.SCOUNDREL.get(), ScoundrelEntityRenderer::new);

        EntityRenderers.register(ModEntities.UMBRAL.get(), UmbralRenderer::new);

        EntityRenderers.register(ModEntities.STEAK.get(), SteakProjectileRenderer::new);

        ModItemProperties.addItemProperties();

    }

    @SubscribeEvent
    public static void registerParticleFactories(RegisterParticleProvidersEvent event){

        event.registerSpriteSet(ModParticles.UMBRA.get(), UmbraParticles.Provider::new);
        event.registerSpriteSet(ModParticles.CURIOSIUM.get(), CuriosiumParticles.Provider::new);
        event.registerSpriteSet(ModParticles.SHADOW.get(), ShadowParticles.Provider::new);

    }
}
