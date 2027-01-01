package net.eravern.dreadandawe.entities.client.steak;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.projectiles.SteakProjectile;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class SteakProjectileRenderer extends ArrowRenderer<SteakProjectile> {
    private final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "textures/entity/projectiles/steak.png");


    public SteakProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull SteakProjectile entity) {
        return TEXTURE;
    }
}
