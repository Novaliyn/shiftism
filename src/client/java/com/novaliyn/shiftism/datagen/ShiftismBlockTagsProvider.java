package com.novaliyn.shiftism.datagen;

import java.util.concurrent.CompletableFuture;

import com.novaliyn.shiftism.items.ShiftismItems;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

public class ShiftismBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
	public ShiftismBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider wrapperLookup) {
		builder(ShiftismItems.INCORRECT_FOR_SHIFTED_TOOL).forceAddTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
		builder(ShiftismItems.INCORRECT_FOR_NEBULITE_TOOL).forceAddTag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL);
	}
}
