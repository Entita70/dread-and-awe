package net.eravern.dreadandawe.items.custom.tools;

import com.google.common.base.Suppliers;
import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.util.ModArmorMaterials;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class VioletArmorItem extends ArmorItem {
    private final Supplier<ItemAttributeModifiers> modifiers;


    public VioletArmorItem(Type type, Properties properties) {
        super(ModArmorMaterials.VIOLET_OPAL, type, properties);
        this.modifiers = Suppliers.memoize(
                () -> {
                    ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
                    EquipmentSlotGroup equipmentslotgroup = EquipmentSlotGroup.bySlot(type.getSlot());
                    ResourceLocation resourcelocation = ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "armor." + type.getName());

                    builder.add(Attributes.ARMOR,  new AttributeModifier(resourcelocation, ModArmorMaterials.VIOLET_OPAL.value().getDefense(type), AttributeModifier.Operation.ADD_VALUE), equipmentslotgroup);
                    builder.add(Attributes.BLOCK_INTERACTION_RANGE,  new AttributeModifier(resourcelocation, 0.10f, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), equipmentslotgroup);
                    builder.add(Attributes.SAFE_FALL_DISTANCE,  new AttributeModifier(resourcelocation, 3.0f, AttributeModifier.Operation.ADD_VALUE), equipmentslotgroup);

                    return builder.build();
                }
        );
    }

    public @NotNull ItemAttributeModifiers getDefaultAttributeModifiers() {
        return this.modifiers.get();
    }
}
