package com.khazoda.gem;

//? if fabric {

import com.khazoda.core.reg.KhazRegFabric;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

public final class GemFabric implements ModInitializer {
  @Override
  public void onInitialize() {
    KhazRegFabric.init(() -> GemRegistry.REG);
    CreativeModeTabEvents.modifyOutputEvent(GemRegistry.TAB.key()).register(GemRegistry::populateTab);
    Gem.init();
  }
}
//?}
