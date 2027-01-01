package net.eravern.dreadandawe.util;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.items.ModItems;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, DreadAndAwe.MODID);


    public static final Holder<ArmorMaterial> VIOLET_OPAL = ARMOR_MATERIALS.register("violet_opal",
            () -> new ArmorMaterial(

                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 2);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 10);

                    }),
                    12,
                    SoundEvents.ARMOR_EQUIP_DIAMOND,
                    () -> Ingredient.of(ModItems.VIOLET_OPAL),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "violet_opal"))),
                    0.0f,
                    0.0f
            ));



    public static void registerArmorMaterials(IEventBus eventBus){
        ARMOR_MATERIALS.register(eventBus);
    }
}
