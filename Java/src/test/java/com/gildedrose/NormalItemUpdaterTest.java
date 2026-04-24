package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NormalItemUpdaterTest {

    private Item update(int sellIn, int quality) {
        Item item = new Item("foo", sellIn, quality);
        new NormalItemUpdater().update(item);
        return item;
    }

    @Test
    void qualityDecreasesByOneBeforeSellBy() {
        Item item = update(10, 20);
        assertEquals(9, item.sellIn);
        assertEquals(19, item.quality);
    }

    @Test
    void qualityDecreasesByTwoAfterSellBy() {
        Item item = update(0, 20);
        assertEquals(-1, item.sellIn);
        assertEquals(18, item.quality);
    }

    @Test
    void qualityNeverGoesNegative() {
        Item item = update(5, 0);
        assertEquals(4, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void qualityNeverGoesNegativeAfterSellBy() {
        Item item = update(0, 0);
        assertEquals(-1, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void qualityDoesNotGoNegativeWhenOneRemainingAfterSellBy() {
        Item item = update(-1, 1);
        assertEquals(-2, item.sellIn);
        assertEquals(0, item.quality);
    }
}
