package net.eravern.dreadandawe.entities.client.peakback;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.PeakbackEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class PeakbackEntityRenderer extends MobRenderer<PeakbackEntity, PeakbackEntityModel<PeakbackEntity>> {
    private final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/peakback/peakback.png");

    public PeakbackEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new PeakbackEntityModel<>(context.bakeLayer(PeakbackEntityModel.LAYER_LOCATION)), 1.2f);
        this.addLayer(new PeakbackEyeRenderer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(PeakbackEntity peakback) {
        return TEXTURE;
    }
}
