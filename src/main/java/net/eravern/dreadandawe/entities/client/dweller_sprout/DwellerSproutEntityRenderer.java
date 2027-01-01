package net.eravern.dreadandawe.entities.client.dweller_sprout;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.DwellerSproutEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class DwellerSproutEntityRenderer extends MobRenderer<DwellerSproutEntity, DwellerSproutEntityModel<DwellerSproutEntity>> {
    private final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/dweller_sprout/dweller_sprout.png");

    public DwellerSproutEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new DwellerSproutEntityModel<>(context.bakeLayer(DwellerSproutEntityModel.LAYER_LOCATION)), 0.3f);
        this.addLayer(new DwellerSproutEyesRenderer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull DwellerSproutEntity dwellerSprout) {
        return TEXTURE;
    }
}
