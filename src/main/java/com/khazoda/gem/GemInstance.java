package com.khazoda.gem;

import com.mojang.serialization.Codec;

// data stored on one polished gem
public record GemInstance(GemType type) {
  // save: the gem's name as a String
  // load: the shared GemType
  public static final Codec<GemInstance> CODEC = Codec.stringResolver(GemType::name, GemRegistry.BY_NAME::get)
    .fieldOf("type").xmap(GemInstance::new, GemInstance::type).codec();
}
