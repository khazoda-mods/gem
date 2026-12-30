package com.khazoda.gem;

//? if neoforge {
/*import com.khazoda.core.reg.KhazRegNeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(Gem.MOD_ID)
public final class GemNeoForge {
  public GemNeoForge(IEventBus modBus) {
    KhazRegNeoForge.init(modBus, () -> GemItems.REG);
    modBus.addListener((BuildCreativeModeTabContentsEvent event) -> {
      if (GemItems.TAB.key().equals(event.getTabKey())) {
        GemItems.populateTab(event);
      }
    });
    Gem.init();
  }
}
*///?}
