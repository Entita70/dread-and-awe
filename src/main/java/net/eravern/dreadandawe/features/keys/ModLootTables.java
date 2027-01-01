package net.eravern.dreadandawe.features.keys;

import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.List;

public class ModLootTables {

    public static final ResourceKey<LootTable> HARDROCK = registerKey("gameplay/hardrocks/hardrock");


    public static ResourceKey<LootTable> registerKey(String name) {
        return ResourceKey.create(Registries.LOOT_TABLE,
                ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, name));
    }

    public static ItemStack getLoot(Player player, ResourceKey<LootTable> lootTable){
        if (player.level() instanceof ServerLevel level){
            LootTable LOOT_TABLE = level.getServer().reloadableRegistries().getLootTable(lootTable);
            LootParams params = new LootParams.Builder(level)
                    .withParameter(LootContextParams.ORIGIN, player.getEyePosition())
                    .withParameter(LootContextParams.THIS_ENTITY, player)
                    .create(LootContextParamSets.GIFT);
            List<ItemStack> LOOT = LOOT_TABLE.getRandomItems(params);
            return LOOT.getFirst();
        }
        return ItemStack.EMPTY;
    }

}
