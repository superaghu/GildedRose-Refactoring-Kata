package com.gildedrose;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    private Item updateItem(String name, int sellIn, int quality) {
        Item[] items = new Item[] { new Item(name, sellIn, quality) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        return app.items[0];
    }

    @Nested
    class NormalItems {

        @Test
        void qualityDecreasesByOneBeforeSellBy() {
            Item item = updateItem("+5 Dexterity Vest", 10, 20);
            assertEquals(9, item.sellIn);
            assertEquals(19, item.quality);
        }

        @Test
        void qualityDecreasesByTwoAfterSellBy() {
            Item item = updateItem("+5 Dexterity Vest", 0, 20);
            assertEquals(-1, item.sellIn);
            assertEquals(18, item.quality);
        }

        @Test
        void qualityNeverGoesNegative() {
            Item item = updateItem("+5 Dexterity Vest", 5, 0);
            assertEquals(4, item.sellIn);
            assertEquals(0, item.quality);
        }

        @Test
        void qualityNeverGoesNegativeAfterSellBy() {
            Item item = updateItem("+5 Dexterity Vest", 0, 0);
            assertEquals(-1, item.sellIn);
            assertEquals(0, item.quality);
        }

        @Test
        void qualityDoesNotGoNegativeWhenOneRemainingAfterSellBy() {
            Item item = updateItem("+5 Dexterity Vest", -1, 1);
            assertEquals(-2, item.sellIn);
            assertEquals(0, item.quality);
        }
    }

    @Nested
    class AgedBrie {

        @Test
        void qualityIncreasesByOneBeforeSellBy() {
            Item item = updateItem("Aged Brie", 2, 0);
            assertEquals(1, item.sellIn);
            assertEquals(1, item.quality);
        }

        @Test
        void qualityIncreasesByTwoAfterSellBy() {
            Item item = updateItem("Aged Brie", 0, 0);
            assertEquals(-1, item.sellIn);
            assertEquals(2, item.quality);
        }

        @Test
        void qualityNeverExceedsFifty() {
            Item item = updateItem("Aged Brie", 5, 50);
            assertEquals(4, item.sellIn);
            assertEquals(50, item.quality);
        }

        @Test
        void qualityNeverExceedsFiftyAfterSellBy() {
            Item item = updateItem("Aged Brie", 0, 49);
            assertEquals(-1, item.sellIn);
            assertEquals(50, item.quality);
        }

        @Test
        void qualityCapsAtFiftyWhenAlreadyAtFiftyAfterSellBy() {
            Item item = updateItem("Aged Brie", -1, 50);
            assertEquals(-2, item.sellIn);
            assertEquals(50, item.quality);
        }
    }

    @Nested
    class Sulfuras {

        @Test
        void neverChangesSellIn() {
            Item item = updateItem("Sulfuras, Hand of Ragnaros", 0, 80);
            assertEquals(0, item.sellIn);
            assertEquals(80, item.quality);
        }

        @Test
        void neverChangesQuality() {
            Item item = updateItem("Sulfuras, Hand of Ragnaros", -1, 80);
            assertEquals(-1, item.sellIn);
            assertEquals(80, item.quality);
        }

        @Test
        void neverChangesWithPositiveSellIn() {
            Item item = updateItem("Sulfuras, Hand of Ragnaros", 5, 80);
            assertEquals(5, item.sellIn);
            assertEquals(80, item.quality);
        }
    }

    @Nested
    class BackstagePasses {

        @Test
        void qualityIncreasesByOneWhenMoreThanTenDays() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 15, 20);
            assertEquals(14, item.sellIn);
            assertEquals(21, item.quality);
        }

        @Test
        void qualityIncreasesByTwoAtExactlyTenDays() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 10, 20);
            assertEquals(9, item.sellIn);
            assertEquals(22, item.quality);
        }

        @Test
        void qualityIncreasesByTwoWhenSixToTenDays() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 7, 20);
            assertEquals(6, item.sellIn);
            assertEquals(22, item.quality);
        }

        @Test
        void qualityIncreasesByThreeAtExactlyFiveDays() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 5, 20);
            assertEquals(4, item.sellIn);
            assertEquals(23, item.quality);
        }

        @Test
        void qualityIncreasesByThreeWhenOneToFiveDays() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 3, 20);
            assertEquals(2, item.sellIn);
            assertEquals(23, item.quality);
        }

        @Test
        void qualityIncreasesByThreeOnLastDay() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 1, 20);
            assertEquals(0, item.sellIn);
            assertEquals(23, item.quality);
        }

        @Test
        void qualityDropsToZeroAfterConcert() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 0, 50);
            assertEquals(-1, item.sellIn);
            assertEquals(0, item.quality);
        }

        @Test
        void qualityNeverExceedsFifty() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 10, 49);
            assertEquals(9, item.sellIn);
            assertEquals(50, item.quality);
        }

        @Test
        void qualityNeverExceedsFiftyWithThreeDayBonus() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 5, 49);
            assertEquals(4, item.sellIn);
            assertEquals(50, item.quality);
        }

        @Test
        void qualityStaysAtFiftyWhenAlreadyAtMax() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 15, 50);
            assertEquals(14, item.sellIn);
            assertEquals(50, item.quality);
        }

        @Test
        void qualityRemainsZeroAfterConcertPassed() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", -1, 0);
            assertEquals(-2, item.sellIn);
            assertEquals(0, item.quality);
        }

        @Test
        void qualityAtBoundaryElevenDays() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 11, 20);
            assertEquals(10, item.sellIn);
            assertEquals(21, item.quality);
        }

        @Test
        void qualityAtBoundarySixDays() {
            Item item = updateItem("Backstage passes to a TAFKAL80ETC concert", 6, 20);
            assertEquals(5, item.sellIn);
            assertEquals(22, item.quality);
        }
    }

    @Nested
    class ConjuredItems {

        @Test
        void degradesTwiceAsFastBeforeSellBy() {
            Item item = updateItem("Conjured Mana Cake", 3, 6);
            assertEquals(2, item.sellIn);
            assertEquals(4, item.quality);
        }

        @Test
        void degradesTwiceAsFastAfterSellBy() {
            Item item = updateItem("Conjured Mana Cake", 0, 6);
            assertEquals(-1, item.sellIn);
            assertEquals(2, item.quality);
        }

        @Test
        void qualityNeverGoesNegative() {
            Item item = updateItem("Conjured Mana Cake", -1, 0);
            assertEquals(-2, item.sellIn);
            assertEquals(0, item.quality);
        }

        @Test
        void qualityNeverGoesNegativeWithSmallQualityBeforeSellBy() {
            Item item = updateItem("Conjured Mana Cake", 3, 1);
            assertEquals(2, item.sellIn);
            assertEquals(0, item.quality);
        }

        @Test
        void qualityNeverGoesNegativeWithSmallQualityAfterSellBy() {
            Item item = updateItem("Conjured Mana Cake", 0, 3);
            assertEquals(-1, item.sellIn);
            assertEquals(0, item.quality);
        }

        @Test
        void anyConjuredPrefixWorks() {
            Item item = updateItem("Conjured Sword", 5, 10);
            assertEquals(4, item.sellIn);
            assertEquals(8, item.quality);
        }
    }

    @Nested
    class MultipleItems {

        @Test
        void allItemsAreUpdatedTogether() {
            Item[] items = new Item[] {
                new Item("+5 Dexterity Vest", 10, 20),
                new Item("Aged Brie", 2, 0),
                new Item("Sulfuras, Hand of Ragnaros", 0, 80),
                new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20)
            };
            GildedRose app = new GildedRose(items);
            app.updateQuality();

            assertEquals(19, items[0].quality);
            assertEquals(1, items[1].quality);
            assertEquals(80, items[2].quality);
            assertEquals(21, items[3].quality);
        }

        @Test
        void goldenMasterMatchesTextTestFixtureDay1() {
            Item[] items = new Item[] {
                new Item("+5 Dexterity Vest", 10, 20),
                new Item("Aged Brie", 2, 0),
                new Item("Elixir of the Mongoose", 5, 7),
                new Item("Sulfuras, Hand of Ragnaros", 0, 80),
                new Item("Sulfuras, Hand of Ragnaros", -1, 80),
                new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20),
                new Item("Backstage passes to a TAFKAL80ETC concert", 10, 49),
                new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49),
                new Item("Conjured Mana Cake", 3, 6)
            };
            GildedRose app = new GildedRose(items);
            app.updateQuality();

            assertEquals("+5 Dexterity Vest, 9, 19", items[0].toString());
            assertEquals("Aged Brie, 1, 1", items[1].toString());
            assertEquals("Elixir of the Mongoose, 4, 6", items[2].toString());
            assertEquals("Sulfuras, Hand of Ragnaros, 0, 80", items[3].toString());
            assertEquals("Sulfuras, Hand of Ragnaros, -1, 80", items[4].toString());
            assertEquals("Backstage passes to a TAFKAL80ETC concert, 14, 21", items[5].toString());
            assertEquals("Backstage passes to a TAFKAL80ETC concert, 9, 50", items[6].toString());
            assertEquals("Backstage passes to a TAFKAL80ETC concert, 4, 50", items[7].toString());
            assertEquals("Conjured Mana Cake, 2, 4", items[8].toString());
        }
    }
}
