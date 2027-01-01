package net.eravern.dreadandawe.entities.client.licker;


import com.mojang.blaze3d.vertex.PoseStack;
import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.LickerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class LickerEntityRenderer extends MobRenderer<LickerEntity, LickerEntityModel<LickerEntity>> {
    private final ResourceLocation BLUE_SPOTTED = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/licker/blue_spotted.png");
    private final ResourceLocation RED_SPOTTED = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/licker/red_spotted.png");


    public LickerEntityRenderer(EntityRendererProvider.Context context) {
        super(context,  new LickerEntityModel<>(context.bakeLayer(LickerEntityModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(LickerEntity entity) {
        switch (entity.getVariant()){
            case RED_SPOTTED -> {
                return RED_SPOTTED;
            }
            case BLUE_SPOTTED -> {
                return BLUE_SPOTTED;
            }
        }
        return BLUE_SPOTTED;
    }

    @Override
    protected void scale(LickerEntity livingEntity, PoseStack poseStack, float partialTickTime) {
        if (livingEntity.isBaby()){
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }else{
            poseStack.scale(1f, 1f, 1f);
        }
        super.scale(livingEntity, poseStack, partialTickTime);
    }
}
