package com.khazoda.gem;

import com.khazoda.core.reg.KhazReg;
import com.khazoda.gem.item.PolishedGemItem;
import com.khazoda.gem.item.RoughGemItem;

// shared definition for the rough and polished forms of a gem
public record GemType(
  String name,
  KhazReg.Entry<RoughGemItem> rough,
  KhazReg.Entry<PolishedGemItem> polished
) {
}
