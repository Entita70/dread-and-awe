package net.eravern.dreadandawe.util;

import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {


    public static final TagKey<Item> LICKER_FOOD = createTag("licker_food");
    public static final TagKey<Item> SCUTTLER_FOOD = createTag("scuttler_food");

    private static TagKey<Item> createTag(String name){
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, name));
    }

}
