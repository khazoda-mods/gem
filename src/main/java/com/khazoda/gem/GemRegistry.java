package com.khazoda.gem;

import com.google.common.collect.Maps;
import com.khazoda.core.reg.KhazReg;
import com.khazoda.gem.GemType.Deposit;
import com.khazoda.gem.GemType.Ore;
import com.khazoda.gem.GemType.RockType;
import com.khazoda.gem.item.PolishedGemItem;
import com.khazoda.gem.item.RoughGemItem;
import com.khazoda.gem.worldgen.GemOreFeature;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

import java.util.List;
import java.util.Map;

import static com.khazoda.gem.GemType.RockType.DEEPSLATE;
import static com.khazoda.gem.GemType.RockType.STONE;

//? if >=26.3 {
/*import com.mojang.serialization.MapCodec;
*///?}

public final class GemRegistry {
  static final KhazReg REG = new KhazReg(Gem.MOD_ID);

  private GemRegistry() {}

  // data component for polished gem data
  public static final KhazReg.Entry<DataComponentType<GemInstance>> GEM_INSTANCE = REG.register(Registries.DATA_COMPONENT_TYPE, "gem_instance", () -> DataComponentType.<GemInstance>builder().persistent(GemInstance.CODEC).build());

  /**
   * Items
   **/
  public static final List<GemType> GEMS = List.of(
    // name | xp | (min y, max y, placement frequency, vein size, rock type)
    gem("onyx", 4, deposit(-60, -20, every(3), blocks(1), DEEPSLATE)),
    gem("opal", 2, deposit(-32, 40, perChunk(2), blocks(1, 2), STONE, DEEPSLATE)),
    gem("sapphire", 7, deposit(24, 144, every(2), blocks(1, 2), STONE)),
    gem("tigerseye", 3, deposit(8, 72, perChunk(1), blocks(1, 2), STONE)),
    gem("malachite", 5, deposit(-24, 56, perChunk(1), blocks(2, 3), STONE, DEEPSLATE)),
    gem("jade", 6, deposit(-54, -6, perChunk(1), blocks(1, 2), DEEPSLATE))
  );

  // retrieves a GemType from its String name, e.g. BY_NAME.get("onyx")
  static final Map<String, GemType> BY_NAME = Maps.uniqueIndex(GEMS, GemType::name);

  // register a GemType from its String name
  private static GemType gem(String name, int maxXpDrop, Deposit... deposits) {
    var depositList = List.of(deposits);

    var ores = registerOres(name, maxXpDrop, depositList);
    var rough = REG.item(name + "_rough", properties -> new RoughGemItem(properties, BY_NAME.get(name)));
    var polished = REG.item(name + "_polished", properties -> new PolishedGemItem(properties, BY_NAME.get(name)));

    return new GemType(name, rough, polished, ores, depositList);
  }

  /**
   * Ore Blocks
   **/
  public static final List<KhazReg.Entry<Block>> ORE_BLOCKS = GEMS.stream()
    .flatMap(gem -> gem.ores().stream())
    .map(Ore::block)
    .toList();

  private static List<Ore> registerOres(String name, int maxXpDrop, List<Deposit> deposits) {
    var xp = UniformInt.of(1, maxXpDrop);

    // create an ore entry for each RockType for this gem's GemType
    return deposits.stream()
      .flatMap(deposit -> deposit.rockTypes().stream())
      // register each ore once, even if multiple generation rules share a rock type
      .distinct()
      .map(rockType -> ore(name, rockType, xp))
      .toList();
  }

  private static Ore ore(String name, RockType rockType, UniformInt xp) {
    String id = name + "_in_" + rockType.id;
    KhazReg.Entry<Block> block = REG.copyBlock(id, rockType.template, (key, properties) ->
      new DropExperienceBlock(xp, properties)
    );
    REG.blockItem(id, block);
    return new Ore(block, rockType);
  }

  /**
   * Ore Generation
   **/
  //? if <26.3 {
  public static final KhazReg.Entry<GemOreFeature.Type> ORE_FEATURE = REG.register(Registries.FEATURE, "ore", GemOreFeature.Type::new);
  //?} else {
  /*public static final KhazReg.Entry<MapCodec<GemOreFeature>> ORE_FEATURE = REG.register(Registries.FEATURE_TYPE, "ore", () -> GemOreFeature.CODEC);
  *///?}

  private static Deposit deposit(int minY, int maxY, PlacementModifier frequency, IntProvider veinSize, RockType... rockTypes) {
    return new Deposit(minY, maxY, frequency, veinSize, List.of(rockTypes));
  }

  // one placement attempt every n chunks on average
  private static PlacementModifier every(int chunks) {
    return RarityFilter.onAverageOnceEvery(chunks);
  }

  // a fixed number of placement attempts per chunk
  private static PlacementModifier perChunk(int attempts) {
    return CountPlacement.of(attempts);
  }

  private static IntProvider blocks(int count) {
    return ConstantInt.of(count);
  }

  private static IntProvider blocks(int min, int max) {
    return UniformInt.of(min, max);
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
