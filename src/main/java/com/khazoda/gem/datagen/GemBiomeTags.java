package com.khazoda.gem.datagen;

//? if fabric {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

import java.util.concurrent.CompletableFuture;

import static com.khazoda.gem.worldgen.GemWorldgen.hasOre;

final class GemBiomeTags extends FabricTagsProvider<Biome> {
  GemBiomeTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
    super(output, Registries.BIOME, registries);
  }

  @Override
  protected void addTags(HolderLookup.Provider registries) {
    // forceAddTag for vanilla biome tags to bypass datagen validation breaking
    builder(hasOre("onyx")).forceAddTag(BiomeTags.IS_OVERWORLD);
    builder(hasOre("opal")).add(Biomes.PLAINS).add(Biomes.SUNFLOWER_PLAINS);
    builder(hasOre("sapphire")).add(Biomes.SNOWY_SLOPES).add(Biomes.FROZEN_PEAKS).add(Biomes.JAGGED_PEAKS);
    builder(hasOre("tigerseye")).forceAddTag(BiomeTags.IS_BADLANDS).forceAddTag(BiomeTags.IS_SAVANNA);
    builder(hasOre("malachite")).add(Biomes.BIRCH_FOREST).add(Biomes.DARK_FOREST);
    builder(hasOre("jade")).forceAddTag(BiomeTags.IS_JUNGLE).add(Biomes.STONY_PEAKS);
  }
}
//?}
