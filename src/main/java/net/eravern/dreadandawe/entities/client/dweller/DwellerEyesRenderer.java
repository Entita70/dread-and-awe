package net.eravern.dreadandawe.entities.client.dweller;


import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.DwellerEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class DwellerEyesRenderer<T extends DwellerEntity, M extends DwellerEntityModel<T>> extends EyesLayer<T, M> {
    private static final RenderType DWELLER_EYES = RenderType.eyes(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/dweller/dweller_eyes.png"));

    public DwellerEyesRenderer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public @NotNull RenderType renderType() {
        return DWELLER_EYES;
    }
}
