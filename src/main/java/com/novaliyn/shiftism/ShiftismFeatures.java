package com.novaliyn.shiftism;

import java.util.List;

import com.novaliyn.shiftism.blocks.ShiftismBlocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

public class ShiftismFeatures {
    public static final ResourceKey<Feature> SHIFTED_ORE_VEIN_FEATURE_KEY = ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(Shiftism.MOD_ID, "shifted_ore_vein"));
    
    private static final RuleTest END_STONE_REPLACEABLE_RULE = new BlockMatchTest(Blocks.END_STONE);
    
    private static final List<BlockReplacement> SHIFTED_ORE_CONFIG = List.of(
        BlockReplacement.replace(END_STONE_REPLACEABLE_RULE, ShiftismBlocks.SHIFTED_ORE.defaultBlockState())
    );

    public static void configure(BootstrapContext<Feature> context) {
        context.register(SHIFTED_ORE_VEIN_FEATURE_KEY, new OreFeature(SHIFTED_ORE_CONFIG, 12));
    }
}