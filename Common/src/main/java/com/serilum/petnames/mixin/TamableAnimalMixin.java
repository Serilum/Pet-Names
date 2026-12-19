package com.serilum.petnames.mixin;

import com.serilum.petnames.events.NamingEvent;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TamableAnimal.class, priority = 1001)
public class TamableAnimalMixin {
	@Inject(method = "tame(Lnet/minecraft/world/entity/player/Player;)V", at = @At(value = "TAIL"))
	public void tame(Player player, CallbackInfo ci) {
		NamingEvent.onTame((TamableAnimal)(Object)this);
	}
}
