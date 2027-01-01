package net.eravern.dreadandawe.entities.client.scoundrel;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.client.rover.RoverEntityModel;
import net.eravern.dreadandawe.entities.client.scuttler.ScuttlerEntityModel;
import net.eravern.dreadandawe.entities.entities.RoverEntity;
import net.eravern.dreadandawe.entities.entities.ScoundrelEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ScoundrelEntityRenderer extends MobRenderer<ScoundrelEntity, ScoundrelEntityModel<ScoundrelEntity>> {
    private final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/scoundrel.png");


    public ScoundrelEntityRenderer(EntityRendererProvider.Context context) {
        super(context,  new ScoundrelEntityModel<>(context.bakeLayer(ScoundrelEntityModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(ScoundrelEntity entity) {
        return TEXTURE;
    }
}
