package com.khazoda.gem.worldgen;

import com.khazoda.gem.Gem;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public final class GemWorldgen {
  private GemWorldgen() {}

  // one biome tag per deposit
  public static TagKey<Biome> hasOre(String deposit) {
    return TagKey.create(Registries.BIOME, Gem.id("has_ore/" + deposit));
  }
}
