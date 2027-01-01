package net.eravern.dreadandawe.util;

import net.eravern.dreadandawe.items.ModItems;
import net.eravern.dreadandawe.items.custom.DwellerBowItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public class ModItemProperties {

    public static void addItemProperties(){
        bow(ModItems.DWELLER_BOW.get());
    }



    private static void bow(Item item) {
        ItemProperties.register(item, ResourceLocation.withDefaultNamespace("pull"), (a, b, c, d) -> {
            if (c == null) {
                return 0.0F;
            } else {
                return c.getUseItem() != a ? 0.0F : (a.getUseDuration(c) - c.getUseItemRemainingTicks()) / (float)DwellerBowItem.DRAW_TIME;
            }
        });
        ItemProperties.register(
                item,
                ResourceLocation.withDefaultNamespace("pulling"),
                (a, b, c, d) -> c != null && c.isUsingItem() && c.getUseItem() == a ? 1.0F : 0.0F
        );
    }

}
