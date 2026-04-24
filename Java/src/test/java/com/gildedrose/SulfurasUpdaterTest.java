package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SulfurasUpdaterTest {

    private Item update(int sellIn, int quality) {
        Item item = new Item("Sulfuras, Hand of Ragnaros", sellIn, quality);
        new SulfurasUpdater().update(item);
        return item;
    }

    @Test
    void neverChangesSellIn() {
        Item item = update(0, 80);
        assertEquals(0, item.sellIn);
        assertEquals(80, item.quality);
    }

    @Test
    void neverChangesQuality() {
        Item item = update(-1, 80);
        assertEquals(-1, item.sellIn);
        assertEquals(80, item.quality);
    }

    @Test
    void neverChangesWithPositiveSellIn() {
        Item item = update(5, 80);
        assertEquals(5, item.sellIn);
        assertEquals(80, item.quality);
    }
}
