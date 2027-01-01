package com.khazoda.gem.item;

import com.khazoda.gem.GemType;
import net.minecraft.world.item.Item;

public final class RoughGemItem extends Item {
  private final GemType type;

  public RoughGemItem(Properties properties, GemType type) {
    super(properties);
    this.type = type;
  }

  public GemType type() {
    return type;
  }
}
