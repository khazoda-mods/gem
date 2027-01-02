package com.khazoda.gem.datagen;

//? if fabric {

import com.khazoda.gem.GemRegistry;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

final class GemModels extends FabricModelProvider {
  GemModels(FabricPackOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockModelGenerators blocks) {
    GemRegistry.ORE_BLOCKS.forEach(block -> blocks.createTrivialCube(block.get()));
  }

  @Override
  public void generateItemModels(ItemModelGenerators items) {
    for (var gem : GemRegistry.GEMS) {
      items.generateFlatItem(gem.rough().get(), ModelTemplates.FLAT_ITEM);
      // todo: change this to polished textures when made
      items.generateFlatItem(gem.polished().get(), gem.rough().get(), ModelTemplates.FLAT_ITEM);
    }
  }
}
//?}
