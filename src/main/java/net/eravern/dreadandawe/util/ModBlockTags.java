package net.eravern.dreadandawe.util;

import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {


    public static final TagKey<Block> LUNAR_GROWTHS = createTag("lunar_growths");
    public static final TagKey<Block> UMBRA_COLONY_COMPATIBLES = createTag("umbra_colony_compatibles");
    public static final TagKey<Block> ASTRAL_GATE_BLOCKS = createTag("astral_gate_blocks");
    public static final TagKey<Block> LUNA_ANIMALS_SPAWN_ON = createTag("luna_animals_spawn_on");
    public static final TagKey<Block> ROVER_DAMP = createTag("rover_damp");

    private static TagKey<Block> createTag(String name){
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, name));
    }

}
