package com.khazoda.gem;

import com.google.common.collect.Maps;
import com.khazoda.core.reg.KhazReg;
import com.khazoda.gem.item.PolishedGemItem;
import com.khazoda.gem.item.RoughGemItem;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;

import java.util.List;
import java.util.Map;

public final class GemRegistry {
  static final KhazReg REG = new KhazReg(Gem.MOD_ID);

  private GemRegistry() {}

  // data component for polished gem data
  public static final KhazReg.Entry<DataComponentType<GemInstance>> GEM_INSTANCE = REG.register(Registries.DATA_COMPONENT_TYPE, "gem_instance", () -> DataComponentType.<GemInstance>builder().persistent(GemInstance.CODEC).build());

  /**
   * Items
   **/
  public static final List<GemType> GEMS = List.of(
    gem("onyx"),
    gem("opal"),
    gem("sapphire"),
    gem("tigerseye"),
    gem("malachite"),
    gem("jade")
  );

  // retrieves a GemType from its String name, e.g. BY_NAME.get("onyx")
  static final Map<String, GemType> BY_NAME = Maps.uniqueIndex(GEMS, GemType::name);

  // register a GemType from its String name
  private static GemType gem(String name) {
    var rough = REG.item(name + "_rough", properties -> new RoughGemItem(properties, BY_NAME.get(name)));
    var polished = REG.item(name + "_polished", properties -> new PolishedGemItem(properties, BY_NAME.get(name)));
    return new GemType(name, rough, polished);
  }

  /**
   * Creative Tab
   **/
  static final KhazReg.Entry<CreativeModeTab> TAB = REG.tab("main", () -> GEMS.getFirst().rough().get().getDefaultInstance());

  static void populateTab(CreativeModeTab.Output output) {
    GEMS.forEach(gem -> output.accept(gem.rough().get()));
    GEMS.forEach(gem -> output.accept(gem.polished().get()));
  }
}
