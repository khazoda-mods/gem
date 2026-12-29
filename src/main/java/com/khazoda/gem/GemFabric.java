package com.khazoda.gem;

//? if fabric {

import com.khazoda.core.reg.KhazRegFabric;
import net.fabricmc.api.ModInitializer;

public final class GemFabric implements ModInitializer {
  @Override
  public void onInitialize() {
    KhazRegFabric.init(() -> GemItems.REGISTRY);
    Gem.init();
  }
}
//?}
