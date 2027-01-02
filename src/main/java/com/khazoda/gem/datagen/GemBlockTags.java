package com.khazoda.gem.datagen;

//? if fabric {

import com.khazoda.gem.GemRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

final class GemBlockTags extends FabricTagsProvider.BlockTagsProvider {
  GemBlockTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
    super(output, registries);
  }

  @Override
  protected void addTags(HolderLookup.Provider registries) {
    var pickaxe = builder(BlockTags.MINEABLE_WITH_PICKAXE);
    var stone = builder(BlockTags.NEEDS_STONE_TOOL);

    for (var block : GemRegistry.ORE_BLOCKS) {
      pickaxe.add(block.key());
      stone.add(block.key());
    }
  }
}
//?}
