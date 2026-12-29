package com.khazoda.gem.datagen;

//? if fabric {

import com.khazoda.gem.GemItems;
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

  }

  @Override
  public void generateItemModels(ItemModelGenerators items) {
    for (var gem : GemItems.ROUGH_GEMS) {
      items.generateFlatItem(gem.get(), ModelTemplates.FLAT_ITEM);
    }
  }
}
//?}
