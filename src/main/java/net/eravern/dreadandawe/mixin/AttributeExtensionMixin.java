package net.eravern.dreadandawe.mixin;

import net.eravern.dreadandawe.items.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.common.extensions.IAttributeExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(IAttributeExtension.class)
public class AttributeExtensionMixin {

     @Inject(method = "getBaseId", at = @At("TAIL"), cancellable = true)
     public void getBaseId(CallbackInfoReturnable<ResourceLocation> cir){
         if (this == Attributes.ATTACK_KNOCKBACK){
             cir.setReturnValue(ModItems.BASE_ATTACK_KNOCKBACK_ID);
         }
     }
}
