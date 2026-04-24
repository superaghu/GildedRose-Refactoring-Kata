package com.gildedrose;

public enum ItemType {
    AGED_BRIE(new AgedBrieUpdater()),
    SULFURAS(new SulfurasUpdater()),
    BACKSTAGE_PASS(new BackstagePassUpdater()),
    CONJURED(new ConjuredItemUpdater()),
    NORMAL(new NormalItemUpdater());

    private final UpdateStrategy strategy;

    ItemType(UpdateStrategy strategy) {
        this.strategy = strategy;
    }

    public UpdateStrategy strategy() {
        return strategy;
    }

    public static ItemType from(String name) {
        if (name.equals("Aged Brie")) return AGED_BRIE;
        if (name.equals("Sulfuras, Hand of Ragnaros")) return SULFURAS;
        if (name.equals("Backstage passes to a TAFKAL80ETC concert")) return BACKSTAGE_PASS;
        if (name.startsWith("Conjured")) return CONJURED;
        return NORMAL;
    }
}
