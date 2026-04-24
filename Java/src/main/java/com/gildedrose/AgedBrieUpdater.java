package com.gildedrose;

public class AgedBrieUpdater implements UpdateStrategy {

    @Override
    public void update(Item item) {
        if (item.quality < 50) {
            item.quality += 1;
        }
        item.sellIn -= 1;
        if (item.sellIn < 0 && item.quality < 50) {
            item.quality += 1;
        }
    }
}
