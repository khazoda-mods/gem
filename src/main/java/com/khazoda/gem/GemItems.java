package com.khazoda.gem;

import com.khazoda.core.reg.KhazReg;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

import java.util.List;

public final class GemItems {
  static final KhazReg REG = new KhazReg(Gem.MOD_ID);

  private GemItems() {}

  public static final List<KhazReg.Entry<Item>> ROUGH_GEMS = List.of(
    REG.item("onyx_rough"),
    REG.item("opal_rough"),
    REG.item("sapphire_rough"),
    REG.item("tigerseye_rough"),
    REG.item("malachite_rough"),
    REG.item("jade_rough")
  );

  static final KhazReg.Entry<CreativeModeTab> TAB = REG.tab("main", () -> ROUGH_GEMS.getFirst().get().getDefaultInstance());

  static void populateTab(CreativeModeTab.Output output) {
    for (var gem : ROUGH_GEMS) {
      output.accept(gem.get());
    }
  }
}
