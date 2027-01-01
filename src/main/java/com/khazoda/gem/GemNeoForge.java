package com.khazoda.gem;

//? if neoforge {
/*import com.khazoda.core.reg.KhazRegNeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(Gem.MOD_ID)
public final class GemNeoForge {
  public GemNeoForge(IEventBus modBus) {
    KhazRegNeoForge.init(modBus, () -> GemRegistry.REG);
    modBus.addListener((BuildCreativeModeTabContentsEvent event) -> {
      if (GemRegistry.TAB.key().equals(event.getTabKey())) {
        GemRegistry.populateTab(event);
      }
    });
    Gem.init();
  }
}
*///?}
