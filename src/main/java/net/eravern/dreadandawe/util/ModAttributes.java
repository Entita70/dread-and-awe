package net.eravern.dreadandawe.util;

import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.Nullable;

public class ModAttributes {

    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, DreadAndAwe.MODID);




    private static Holder<Attribute> register(String name, double init, double min, double max, ResourceLocation location){
        return ATTRIBUTES.register("generic." + name, () ->
                new RangedAttribute("generic." + name, init, min, max){
                    @Override
                    public @Nullable ResourceLocation getBaseId() {
                        return location;
                    }
                }.setSyncable(true)
        );
    }

    public static void registerAttributes(IEventBus eventBus){
        ATTRIBUTES.register(eventBus);
    }

}
