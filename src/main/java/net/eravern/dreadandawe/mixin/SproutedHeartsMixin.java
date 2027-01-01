package net.eravern.dreadandawe.mixin;

import net.eravern.dreadandawe.misc.ModHeartTypes;
import net.eravern.dreadandawe.mob_effects.ModMobEffects;
import net.minecraft.client.gui.Gui;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Gui.HeartType.class)
public class SproutedHeartsMixin {

     @Inject(method = "forPlayer", at = @At("TAIL"), cancellable = true)
     private static void forPlayer(Player player, CallbackInfoReturnable<Gui.HeartType> cir){
         if (player.hasEffect(ModMobEffects.SPROUTED)){
             cir.setReturnValue(ModHeartTypes.SPROUTED.getValue());
         }else if (player.hasEffect(ModMobEffects.SHADOWED)){
             cir.setReturnValue(ModHeartTypes.SHADOWED.getValue());
         }
     }
}
