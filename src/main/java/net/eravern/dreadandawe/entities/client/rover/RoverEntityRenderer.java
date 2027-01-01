package net.eravern.dreadandawe.entities.client.rover;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.RoverEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RoverEntityRenderer extends MobRenderer<RoverEntity, RoverEntityModel<RoverEntity>> {
    private final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/rover.png");


    public RoverEntityRenderer(EntityRendererProvider.Context context) {
        super(context,  new RoverEntityModel<>(context.bakeLayer(RoverEntityModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(RoverEntity entity) {
        return TEXTURE;
    }
}
