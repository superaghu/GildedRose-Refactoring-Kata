package com.gildedrose;

import java.util.HashMap;
import java.util.Map;

class GildedRose {
    Item[] items;
    private final Map<Item, UpdateStrategy> strategies;

    public GildedRose(Item[] items) {
        this.items = items;
        this.strategies = new HashMap<>();
        for (Item item : items) {
            strategies.put(item, ItemType.from(item.name).strategy());
        }
    }

    public void updateQuality() {
        for (Item item : items) {
            strategies.get(item).update(item);
        }
    }
}
