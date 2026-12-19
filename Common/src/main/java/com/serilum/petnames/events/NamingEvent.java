package com.serilum.petnames.events;

import com.natamus.collective.functions.EntityFunctions;
import com.natamus.collective.functions.StringFunctions;
import com.serilum.petnames.config.ConfigHandler;
import com.serilum.petnames.util.Util;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.animal.Animal;

public class NamingEvent {
	public static void onBaby(ServerLevel serverLevel, Animal parentA, Animal parentB, AgeableMob offspring) {
		if (!ConfigHandler.nameNewbornPets) {
			return;
		}

		if (!Util.isNamable(offspring)) {
			return;
		}

		EntityFunctions.nameEntity(offspring, StringFunctions.getRandomName(ConfigHandler._useFemaleNames, ConfigHandler._useMaleNames));
	}

	public static void onTame(Animal animal) {
		if (!ConfigHandler.namePetsWhenTamed) {
			return;
		}

		if (animal.level().isClientSide() || animal.hasCustomName()) {
			return;
		}

		if (!Util.isNamable(animal)) {
			return;
		}

		EntityFunctions.nameEntity(animal, StringFunctions.getRandomName(ConfigHandler._useFemaleNames, ConfigHandler._useMaleNames));
	}
}
