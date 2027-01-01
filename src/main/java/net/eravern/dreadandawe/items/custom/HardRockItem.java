package net.eravern.dreadandawe.items.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;


import java.util.List;

import static net.eravern.dreadandawe.features.keys.ModLootTables.getLoot;

public class HardRockItem extends Item {
    private final ResourceKey<LootTable> lootTable;

    public HardRockItem(ResourceKey<LootTable> lootTable, Properties properties) {
        super(properties);
        this.lootTable = lootTable;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack main = player.getMainHandItem();
        ItemStack offhand = player.getOffhandItem();
        if (offhand.is(ItemTags.PICKAXES) && main.getItem() instanceof HardRockItem){
            player.addItem(getLoot(player, lootTable));
            offhand.hurtAndBreak(1, player, EquipmentSlot.OFFHAND);
            level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.TURTLE_EGG_CRACK, SoundSource.PLAYERS);
            main.consume(1, player);
            return InteractionResultHolder.success(main);
        }else if (main.is(ItemTags.PICKAXES) && offhand.getItem() instanceof HardRockItem){
            player.addItem(getLoot(player, lootTable));
            main.hurtAndBreak(1, player, EquipmentSlot.OFFHAND);
            level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.TURTLE_EGG_CRACK, SoundSource.PLAYERS);
            offhand.consume(1, player);
            return InteractionResultHolder.success(offhand);
        }
        if (main.getItem() instanceof HardRockItem){
            return InteractionResultHolder.pass(main);
        }else{
            return InteractionResultHolder.pass(offhand);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("item.dreadandawe.hardrock.tooltip_1"));
        tooltipComponents.add(Component.translatable("item.dreadandawe.hardrock.tooltip_2"));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
