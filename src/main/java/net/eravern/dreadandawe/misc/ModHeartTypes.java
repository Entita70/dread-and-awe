package net.eravern.dreadandawe.misc;

import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.client.gui.Gui;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

public class ModHeartTypes {

    public static final EnumProxy<Gui.HeartType> SPROUTED = new EnumProxy<>(
      Gui.HeartType.class,
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/sprouted_full"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/sprouted_full_blinking"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/sprouted_half"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/sprouted_half_blinking"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/sprouted_hardcore_full"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/sprouted_hardcore_full_blinking"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/sprouted_hardcore_half"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/sprouted_hardcore_half_blinking")
    );
    public static final EnumProxy<Gui.HeartType> CURIOUS_SICKNESS = new EnumProxy<>(
            Gui.HeartType.class,
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/curious_sickness_full"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/curious_sickness_full_blinking"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/curious_sickness_half"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/curious_sickness_half_blinking"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/curious_sickness_hardcore_full"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/curious_sickness_hardcore_full_blinking"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/curious_sickness_hardcore_half"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/curious_sickness_hardcore_half_blinking")
    );
    public static final EnumProxy<Gui.HeartType> SHADOWED = new EnumProxy<>(
            Gui.HeartType.class,
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/shadowed_full"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/shadowed_full_blinking"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/shadowed_half"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/shadowed_half_blinking"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/shadowed_hardcore_full"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/shadowed_hardcore_full_blinking"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/shadowed_hardcore_half"),
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "hud/heart/shadowed_hardcore_half_blinking")
    );

}