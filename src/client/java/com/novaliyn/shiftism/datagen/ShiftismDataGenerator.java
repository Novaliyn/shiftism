package com.novaliyn.shiftism.datagen;

import com.novaliyn.shiftism.ShiftismFeatures;
import com.novaliyn.shiftism.ShiftismPlacedFeatures;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class ShiftismDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(ShiftismBlockTagsProvider::new);
		pack.addProvider(ShiftismLangProvider::new);
		pack.addProvider(ShiftismModelProvider::new);
		pack.addProvider(ShiftismTagsProvider::new);
		pack.addProvider(ShiftismRecipeProvider::new);
		pack.addProvider(ShiftismWorldGenProvider::new);
		pack.addProvider(ShiftismBlockLootTableProvider::new);
		pack.addProvider(ShiftismAdvancementProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.FEATURE, ShiftismFeatures::configure);
		registryBuilder.add(Registries.PLACED_FEATURE, ShiftismPlacedFeatures::configure);

	}
}