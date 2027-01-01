package net.eravern.dreadandawe.entities.client.dweller_sprout;


import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.client.dweller.DwellerEntityModel;
import net.eravern.dreadandawe.entities.entities.DwellerEntity;
import net.eravern.dreadandawe.entities.entities.DwellerSproutEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class DwellerSproutEyesRenderer<T extends DwellerSproutEntity, M extends DwellerSproutEntityModel<T>> extends EyesLayer<T, M> {
    private static final RenderType DWELLER_SPROUT_EYES = RenderType.eyes(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/dweller_sprout/dweller_sprout_eyes.png"));

    public DwellerSproutEyesRenderer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public @NotNull RenderType renderType() {
        return DWELLER_SPROUT_EYES;
    }
}
