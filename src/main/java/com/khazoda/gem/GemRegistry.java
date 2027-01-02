package com.khazoda.gem;

import com.google.common.collect.Maps;
import com.khazoda.core.reg.KhazReg;
import com.khazoda.gem.GemType.Ore;
import com.khazoda.gem.GemType.RockType;
import com.khazoda.gem.item.PolishedGemItem;
import com.khazoda.gem.item.RoughGemItem;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static com.khazoda.gem.GemType.RockType.DEEPSLATE;
import static com.khazoda.gem.GemType.RockType.STONE;

public final class GemRegistry {
  static final KhazReg REG = new KhazReg(Gem.MOD_ID);

  private GemRegistry() {}

  // data component for polished gem data
  public static final KhazReg.Entry<DataComponentType<GemInstance>> GEM_INSTANCE = REG.register(Registries.DATA_COMPONENT_TYPE, "gem_instance", () -> DataComponentType.<GemInstance>builder().persistent(GemInstance.CODEC).build());

  /**
   * Items
   **/
  public static final List<GemType> GEMS = List.of(
    gem("onyx", 4, DEEPSLATE),
    gem("opal", 2, STONE, DEEPSLATE),
    gem("sapphire", 7, STONE),
    gem("tigerseye", 3, STONE),
    gem("malachite", 5, STONE, DEEPSLATE),
    gem("jade", 6, DEEPSLATE)
  );

  // retrieves a GemType from its String name, e.g. BY_NAME.get("onyx")
  static final Map<String, GemType> BY_NAME = Maps.uniqueIndex(GEMS, GemType::name);

  // register a GemType from its String name
  private static GemType gem(String name, int maxXpDrop, RockType... rockTypes) {
    var xp = UniformInt.of(1, maxXpDrop);
    // create an ore entry for each RockType for this gem's GemType
    var ores = Arrays.stream(rockTypes)
      .map(rockType -> ore(name, rockType, xp))
      .toList();

    var rough = REG.item(name + "_rough", properties -> new RoughGemItem(properties, BY_NAME.get(name)));
    var polished = REG.item(name + "_polished", properties -> new PolishedGemItem(properties, BY_NAME.get(name)));

    return new GemType(name, rough, polished, ores);
  }

  /**
   * ore blocks
   **/
  public static final List<KhazReg.Entry<Block>> ORE_BLOCKS = GEMS.stream()
    .flatMap(gem -> gem.ores().stream())
    .map(Ore::block)
    .toList();

  private static Ore ore(String name, RockType rockType, UniformInt xp) {
    String id = name + "_in_" + rockType.id;
    KhazReg.Entry<Block> block = REG.copyBlock(id, rockType.template, (key, properties) ->
      new DropExperienceBlock(xp, properties)
    );
    REG.blockItem(id, block);
    return new Ore(block, rockType);
  }

  /**
   * Creative Tab
   **/
  static final KhazReg.Entry<CreativeModeTab> TAB = REG.tab("main", () ->
    BY_NAME.get("onyx").rough().get().getDefaultInstance()
  );

  static void populateTab(CreativeModeTab.Output output) {
    GEMS.forEach(gem -> output.accept(gem.rough().get()));
    GEMS.forEach(gem -> output.accept(gem.polished().get()));
    ORE_BLOCKS.forEach(block -> output.accept(block.get()));
  }
}
