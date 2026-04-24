package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConjuredItemUpdaterTest {

    private Item update(int sellIn, int quality) {
        Item item = new Item("Conjured Mana Cake", sellIn, quality);
        new ConjuredItemUpdater().update(item);
        return item;
    }

    @Test
    void degradesTwiceAsFastBeforeSellBy() {
        Item item = update(3, 6);
        assertEquals(2, item.sellIn);
        assertEquals(4, item.quality);
    }

    @Test
    void degradesTwiceAsFastAfterSellBy() {
        Item item = update(0, 6);
        assertEquals(-1, item.sellIn);
        assertEquals(2, item.quality);
    }

    @Test
    void qualityNeverGoesNegative() {
        Item item = update(-1, 0);
        assertEquals(-2, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void qualityNeverGoesNegativeWithSmallQualityBeforeSellBy() {
        Item item = update(3, 1);
        assertEquals(2, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void qualityNeverGoesNegativeWithSmallQualityAfterSellBy() {
        Item item = update(0, 3);
        assertEquals(-1, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void qualityFloorsAtZeroWhenDegradationExceedsRemaining() {
        Item item = update(-1, 2);
        assertEquals(-2, item.sellIn);
        assertEquals(0, item.quality);
    }
}
