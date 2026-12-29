package com.khazoda.gem;

import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Gem {
  public static final String MOD_ID = "gem";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

  private Gem() {
  }

  public static Identifier id(String path) {
    return Identifier.fromNamespaceAndPath(MOD_ID, path);
  }

  public static void init() {
    LOGGER.info("Gem Socketing loaded");
  }
}
