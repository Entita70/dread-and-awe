package net.eravern.dreadandawe.util;

import net.eravern.dreadandawe.items.ModItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModTiers {

    public static final Tier VIOLET_OPAL = new SimpleTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1948, 8.5f, 2.0f, 12, () -> Ingredient.of(ModItems.VIOLET_OPAL));
}
