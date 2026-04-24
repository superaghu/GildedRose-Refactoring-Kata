package com.gildedrose;

public class ConjuredItemUpdater implements UpdateStrategy {

    @Override
    public void update(Item item) {
        item.quality = Math.max(0, item.quality - 2);
        item.sellIn -= 1;
        if (item.sellIn < 0) {
            item.quality = Math.max(0, item.quality - 2);
        }
    }
}
