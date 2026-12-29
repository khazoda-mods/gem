package com.khazoda.gem;

//? if fabric {

import net.fabricmc.api.ModInitializer;

public final class GemFabric implements ModInitializer {
  @Override
  public void onInitialize() {
    Gem.init();
  }
}
//?}
