package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AgedBrieUpdaterTest {

    private Item update(int sellIn, int quality) {
        Item item = new Item("Aged Brie", sellIn, quality);
        new AgedBrieUpdater().update(item);
        return item;
    }

    @Test
    void qualityIncreasesByOneBeforeSellBy() {
        Item item = update(2, 0);
        assertEquals(1, item.sellIn);
        assertEquals(1, item.quality);
    }

    @Test
    void qualityIncreasesByTwoAfterSellBy() {
        Item item = update(0, 0);
        assertEquals(-1, item.sellIn);
        assertEquals(2, item.quality);
    }

    @Test
    void qualityNeverExceedsFifty() {
        Item item = update(5, 50);
        assertEquals(4, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void qualityNeverExceedsFiftyAfterSellBy() {
        Item item = update(0, 49);
        assertEquals(-1, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void qualityCapsAtFiftyWhenAlreadyAtFiftyAfterSellBy() {
        Item item = update(-1, 50);
        assertEquals(-2, item.sellIn);
        assertEquals(50, item.quality);
    }
}
