package com.serilum.petnames.config;

import com.natamus.collective.config.DuskConfig;
import com.serilum.petnames.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<String, List<String>>();

	@Entry public static boolean _useFemaleNames = true;
	@Entry public static boolean _useMaleNames = true;
	@Entry public static boolean nameNewbornPets = true;
	@Entry public static boolean namePetsWhenTamed = true;
	@Entry public static boolean nameWolves = true;
	@Entry public static boolean nameCats = true;
	@Entry public static boolean nameHorses = true;
	@Entry public static boolean nameDonkeys = true;
	@Entry public static boolean nameMules = true;
	@Entry public static boolean nameLlamas = true;
	@Entry public static boolean nameParrots = true;
	@Entry public static boolean nameOtherTamableAnimals = true;

	public static void initConfig() {
		configMetaData.put("_useFemaleNames", Arrays.asList(
			"Use the list of female names when naming pets."
		));
		configMetaData.put("_useMaleNames", Arrays.asList(
			"Use the list of male names when naming pets."
		));
		configMetaData.put("nameNewbornPets", Arrays.asList(
			"Give pets a name when they are born."
		));
		configMetaData.put("namePetsWhenTamed", Arrays.asList(
			"Give pets a name when a player tames them, if they don't have one yet."
		));
		configMetaData.put("nameWolves", Arrays.asList(
			"Give wolves a name."
		));
		configMetaData.put("nameCats", Arrays.asList(
			"Give cats a name."
		));
		configMetaData.put("nameHorses", Arrays.asList(
			"Give horses a name."
		));
		configMetaData.put("nameDonkeys", Arrays.asList(
			"Give donkeys a name."
		));
		configMetaData.put("nameMules", Arrays.asList(
			"Give mules a name."
		));
		configMetaData.put("nameLlamas", Arrays.asList(
			"Give llamas a name."
		));
		configMetaData.put("nameParrots", Arrays.asList(
			"Give parrots a name."
		));
		configMetaData.put("nameOtherTamableAnimals", Arrays.asList(
			"Give other tamable animals a name, like pets added by other mods."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}
