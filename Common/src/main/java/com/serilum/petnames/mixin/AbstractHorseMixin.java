package com.serilum.petnames.mixin;

import com.serilum.petnames.events.NamingEvent;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractHorse.class, priority = 1001)
public class AbstractHorseMixin {
	@Inject(method = "tameWithName(Lnet/minecraft/world/entity/player/Player;)Z", at = @At(value = "TAIL"))
	public void tameWithName(Player player, CallbackInfoReturnable<Boolean> cir) {
		NamingEvent.onTame((AbstractHorse)(Object)this);
	}
}
