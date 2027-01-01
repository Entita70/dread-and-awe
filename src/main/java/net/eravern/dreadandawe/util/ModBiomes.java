package net.eravern.dreadandawe.util;

import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;

public class ModBiomes {


    public static final ResourceKey<Biome> LUNAR_WASTES = ResourceKey.create(Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "lunar_wastes"));

    public static final ResourceKey<Biome> UMBRAL_GROVE = ResourceKey.create(Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "umbral_grove"));

    public static final ResourceKey<Biome> SKYREACH = ResourceKey.create(Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "skyreach"));
}
