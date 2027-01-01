package net.eravern.dreadandawe.util;

import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTags {


    public static final TagKey<EntityType<?>> SPROUT_IMMUNE = createTag("sprout_immune");

    private static TagKey<EntityType<?>> createTag(String name){
        return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, name));
    }

}
