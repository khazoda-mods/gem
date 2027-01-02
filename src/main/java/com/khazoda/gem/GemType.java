package com.khazoda.gem;

import com.khazoda.core.reg.KhazReg;
import com.khazoda.gem.item.PolishedGemItem;
import com.khazoda.gem.item.RoughGemItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.function.Supplier;

// shared definition for the rough and polished forms of a gem
public record GemType(
  String name,
  KhazReg.Entry<RoughGemItem> rough,
  KhazReg.Entry<PolishedGemItem> polished,
  List<Ore> ores
) {
  public record Ore(KhazReg.Entry<Block> block, RockType rockType) {
  }

  public enum RockType {
    STONE("_ore", () -> Blocks.DIAMOND_ORE),
    DEEPSLATE("_deepslate_ore", () -> Blocks.DEEPSLATE_DIAMOND_ORE);

    final String suffix;
    final Supplier<Block> template;

    RockType(String suffix, Supplier<Block> template) {
      this.suffix = suffix;
      this.template = template;
    }
  }
}
