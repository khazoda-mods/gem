package com.khazoda.gem.datagen;

//? if fabric {

import com.khazoda.gem.GemRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

final class GemBlockLoot extends FabricBlockLootSubProvider {
  GemBlockLoot(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
    super(output, registries);
  }

  @Override
  public void generate() {
    for (var gem : GemRegistry.GEMS) {
      var rough = gem.rough().get();
      for (var ore : gem.ores()) {
        add(ore.block().get(), block -> createOreDrop(block, rough));
      }
    }
  }
}
//?}
