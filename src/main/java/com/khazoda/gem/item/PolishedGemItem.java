package com.khazoda.gem.item;

import com.khazoda.gem.GemInstance;
import com.khazoda.gem.GemRegistry;
import com.khazoda.gem.GemType;
import net.minecraft.world.item.Item;

public final class PolishedGemItem extends Item {
  public PolishedGemItem(Properties properties, GemType type) {
    super(properties.stacksTo(1).component(GemRegistry.GEM_INSTANCE.get(), new GemInstance(type)));
  }
}
