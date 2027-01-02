package com.khazoda.gem.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;

import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//? if <26.3 {
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
//?}

/**
 * vanilla ore generation is bad at specific low block count generation
 * so that's why I've done this record, for better gem specific deposit gen
 */
public record GemOreFeature(List<Target> targets, IntProvider size)
  //? if <26.3 {
  implements FeatureConfiguration {

  // <26.3 needs this wrapper
  // >=26.3 calls place() directly
  public static final class Type extends Feature<GemOreFeature> {
    public Type() {
      super(CODEC.codec());
    }

    @Override
    public boolean place(FeaturePlaceContext<GemOreFeature> context) {
      return context.config().place(context.level(), context.chunkGenerator(), context.random(), context.origin());
    }
  }
  //?} else {
  /*implements Feature {

  @Override
  public MapCodec<GemOreFeature> codec() {
    return CODEC;
  }
  *///?}

  public static final MapCodec<GemOreFeature> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
    Target.CODEC.listOf().fieldOf("targets").forGetter(GemOreFeature::targets),
    IntProviders.codec(1, 3).fieldOf("size").forGetter(GemOreFeature::size)
  ).apply(instance, GemOreFeature::new));

  public record Target(BlockPredicate rock, BlockState ore) {
    static final Codec<Target> CODEC = RecordCodecBuilder.create(instance -> instance.group(
      BlockPredicate.CODEC.fieldOf("rock").forGetter(Target::rock),
      BlockState.CODEC.fieldOf("ore").forGetter(Target::ore)
    ).apply(instance, Target::new));
  }

  //? if >=26.3
  //@Override
  public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
    int count = size.sample(random);
    var vein = new LinkedHashMap<BlockPos, BlockState>();
    var neighbours = new ArrayDeque<BlockPos>();
    neighbours.add(origin);

    // try neighbours and shuffle for direction randomization
    while (!neighbours.isEmpty()) {
      var pos = neighbours.removeFirst();
      if (!tryAddOre(level, pos, vein)) continue;
      if (vein.size() >= count) break;

      for (var direction : Direction.allShuffled(random)) {
        neighbours.addLast(pos.relative(direction));
      }
    }

    vein.forEach((pos, ore) -> level.setBlock(pos, ore, Block.UPDATE_CLIENTS));
    return !vein.isEmpty();
  }

  private boolean tryAddOre(WorldGenLevel level, BlockPos pos, Map<BlockPos, BlockState> vein) {
    if (vein.containsKey(pos) || level.isOutsideBuildHeight(pos) || !level.ensureCanWrite(pos)) return false;

    // choose the ore at every position so a vein can cross from stone into deepslate (or any given RockType)
    for (var target : targets) {
      if (!target.rock().test(level, pos)) continue;
      vein.put(pos, target.ore());
      return true;
    }
    return false;
  }
}
