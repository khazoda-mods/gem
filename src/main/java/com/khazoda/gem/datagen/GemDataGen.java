package com.khazoda.gem.datagen;

//? if fabric {

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public final class GemDataGen implements DataGeneratorEntrypoint {
  @Override
  public void onInitializeDataGenerator(FabricDataGenerator generator) {
    var pack = generator.createPack();
    pack.addProvider(GemModels::new);
    pack.addProvider(GemBlockLoot::new);
    pack.addProvider(GemBlockTags::new);
    pack.addProvider(GemBiomeTags::new);
  }
}
//?}
