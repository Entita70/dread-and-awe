package net.eravern.dreadandawe.entities.client.dweller;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.DwellerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class DwellerEntityRenderer extends MobRenderer<DwellerEntity, DwellerEntityModel<DwellerEntity>> {
    private final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/dweller/dweller.png");

    public DwellerEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new DwellerEntityModel<>(context.bakeLayer(DwellerEntityModel.LAYER_LOCATION)), 0.6f);
        this.addLayer(new DwellerEyesRenderer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(DwellerEntity dweller) {
        return TEXTURE;
    }
}
