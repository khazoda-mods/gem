package com.khazoda.gem;

import com.khazoda.core.reg.KhazReg;
import net.minecraft.world.item.Item;

import java.util.List;

public final class GemItems {
  static final KhazReg REGISTRY = new KhazReg(Gem.MOD_ID);

  private GemItems() {}

  public static final List<KhazReg.Entry<Item>> ROUGH_GEMS = List.of(
    REGISTRY.item("onyx_rough"),
    REGISTRY.item("opal_rough"),
    REGISTRY.item("sapphire_rough"),
    REGISTRY.item("tigerseye_rough")
  );
}
