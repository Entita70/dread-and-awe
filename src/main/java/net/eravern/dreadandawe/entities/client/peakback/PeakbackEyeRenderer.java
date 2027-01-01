package net.eravern.dreadandawe.entities.client.peakback;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.PeakbackEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class PeakbackEyeRenderer <T extends PeakbackEntity, M extends PeakbackEntityModel<T>> extends EyesLayer<T, M> {
    private static final RenderType PEAKBACK_EYE = RenderType.eyes(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/peakback/peakback_eye.png"));

    public PeakbackEyeRenderer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public @NotNull RenderType renderType() {
        return PEAKBACK_EYE;
    }
}