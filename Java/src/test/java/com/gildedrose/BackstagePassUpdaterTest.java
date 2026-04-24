package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BackstagePassUpdaterTest {

    private Item update(int sellIn, int quality) {
        Item item = new Item("Backstage passes to a TAFKAL80ETC concert", sellIn, quality);
        new BackstagePassUpdater().update(item);
        return item;
    }

    @Test
    void qualityIncreasesByOneWhenMoreThanTenDays() {
        Item item = update(15, 20);
        assertEquals(14, item.sellIn);
        assertEquals(21, item.quality);
    }

    @Test
    void qualityIncreasesByTwoAtExactlyTenDays() {
        Item item = update(10, 20);
        assertEquals(9, item.sellIn);
        assertEquals(22, item.quality);
    }

    @Test
    void qualityIncreasesByTwoWhenSixToTenDays() {
        Item item = update(7, 20);
        assertEquals(6, item.sellIn);
        assertEquals(22, item.quality);
    }

    @Test
    void qualityIncreasesByThreeAtExactlyFiveDays() {
        Item item = update(5, 20);
        assertEquals(4, item.sellIn);
        assertEquals(23, item.quality);
    }

    @Test
    void qualityIncreasesByThreeWhenOneToFiveDays() {
        Item item = update(3, 20);
        assertEquals(2, item.sellIn);
        assertEquals(23, item.quality);
    }

    @Test
    void qualityIncreasesByThreeOnLastDay() {
        Item item = update(1, 20);
        assertEquals(0, item.sellIn);
        assertEquals(23, item.quality);
    }

    @Test
    void qualityDropsToZeroAfterConcert() {
        Item item = update(0, 50);
        assertEquals(-1, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void qualityNeverExceedsFifty() {
        Item item = update(10, 49);
        assertEquals(9, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void qualityNeverExceedsFiftyWithThreeDayBonus() {
        Item item = update(5, 49);
        assertEquals(4, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void qualityStaysAtFiftyWhenAlreadyAtMax() {
        Item item = update(15, 50);
        assertEquals(14, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void qualityRemainsZeroAfterConcertPassed() {
        Item item = update(-1, 0);
        assertEquals(-2, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void qualityAtBoundaryElevenDays() {
        Item item = update(11, 20);
        assertEquals(10, item.sellIn);
        assertEquals(21, item.quality);
    }

    @Test
    void qualityAtBoundarySixDays() {
        Item item = update(6, 20);
        assertEquals(5, item.sellIn);
        assertEquals(22, item.quality);
    }
}
