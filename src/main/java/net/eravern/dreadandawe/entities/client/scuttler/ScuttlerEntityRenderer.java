package net.eravern.dreadandawe.entities.client.scuttler;

import com.mojang.blaze3d.vertex.PoseStack;
import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.ScuttlerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ScuttlerEntityRenderer extends MobRenderer<ScuttlerEntity, ScuttlerEntityModel<ScuttlerEntity>> {
    private final ResourceLocation WASTES = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/scuttler/wastes.png");
    private final ResourceLocation TUFF = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/scuttler/tuff.png");

    public ScuttlerEntityRenderer(EntityRendererProvider.Context context) {
        super(context,  new ScuttlerEntityModel<>(context.bakeLayer(ScuttlerEntityModel.LAYER_LOCATION)), 0.3f);
    }

    @Override
    protected void scale(ScuttlerEntity livingEntity, PoseStack poseStack, float partialTickTime) {
        if (livingEntity.isBaby()){
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }else{
            poseStack.scale(1.0f, 1.0f, 1.0f);
        }
        super.scale(livingEntity, poseStack, partialTickTime);
    }

    @Override
    public ResourceLocation getTextureLocation(ScuttlerEntity entity) {
        switch (entity.getVariant()){
            case WASTES -> {
                return WASTES;
            }
            case TUFF -> {
                return TUFF;
            }
        }
        return WASTES;
    }


}
