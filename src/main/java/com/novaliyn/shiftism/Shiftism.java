package com.novaliyn.shiftism;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.levelgen.GenerationStep;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.novaliyn.shiftism.blocks.ShiftismBlocks;
import com.novaliyn.shiftism.items.ShiftismItems;

public class Shiftism implements ModInitializer {
	public static final String MOD_ID = "shiftism";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		ShiftismBlocks.initialize();
		ShiftismItems.initialize();

		LOGGER.info("OMG HAIII! Its me " + MOD_ID + "! I was made by Novaliyn!");
		LOGGER.info("TRANS RIGHTS ARE HUMAN RIGHTS");

		//Generation
		BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.UNDERGROUND_ORES, ShiftismPlacedFeatures.SHIFTED_ORE_PLACED_KEY);
		
		//Client Commands
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			dispatcher.register(ClientCommands.literal("meow").executes(context -> {
				context.getSource().sendFeedback(Component.literal("Meow!"));
				return 1;
			}));	
		});
	}
}