package net.eravern.dreadandawe.entities.client.umbral;

import com.mojang.blaze3d.vertex.PoseStack;
import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Zombie;
import org.jetbrains.annotations.NotNull;

public class UmbralRenderer extends ZombieRenderer {
    private final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/umbral.png");

    public UmbralRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    protected void scale(Zombie livingEntity, PoseStack poseStack, float partialTickTime) {
        float f = 1.0625F;
        poseStack.scale(1.0625F, 1.0625F, 1.0625F);
        super.scale(livingEntity, poseStack, partialTickTime);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(Zombie entity) {
        return TEXTURE;
    }
}
