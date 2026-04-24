package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemTypeTest {

    @Test
    void fromReturnsAgedBrieForExactMatch() {
        assertEquals(ItemType.AGED_BRIE, ItemType.from("Aged Brie"));
    }

    @Test
    void fromReturnsSulfurasForExactMatch() {
        assertEquals(ItemType.SULFURAS, ItemType.from("Sulfuras, Hand of Ragnaros"));
    }

    @Test
    void fromReturnsBackstagePassForExactMatch() {
        assertEquals(ItemType.BACKSTAGE_PASS, ItemType.from("Backstage passes to a TAFKAL80ETC concert"));
    }

    @Test
    void fromReturnsConjuredForPrefixMatch() {
        assertEquals(ItemType.CONJURED, ItemType.from("Conjured Mana Cake"));
    }

    @Test
    void fromReturnsConjuredForAnyConjuredPrefix() {
        assertEquals(ItemType.CONJURED, ItemType.from("Conjured Dark Blade"));
    }

    @Test
    void fromReturnsNormalForUnknownItem() {
        assertEquals(ItemType.NORMAL, ItemType.from("+5 Dexterity Vest"));
    }

    @Test
    void fromReturnsNormalForElixir() {
        assertEquals(ItemType.NORMAL, ItemType.from("Elixir of the Mongoose"));
    }

    @Test
    void agedBrieStrategyIsCorrectType() {
        assertTrue(ItemType.AGED_BRIE.strategy() instanceof AgedBrieUpdater);
    }

    @Test
    void sulfurasStrategyIsCorrectType() {
        assertTrue(ItemType.SULFURAS.strategy() instanceof SulfurasUpdater);
    }

    @Test
    void backstagePassStrategyIsCorrectType() {
        assertTrue(ItemType.BACKSTAGE_PASS.strategy() instanceof BackstagePassUpdater);
    }

    @Test
    void conjuredStrategyIsCorrectType() {
        assertTrue(ItemType.CONJURED.strategy() instanceof ConjuredItemUpdater);
    }

    @Test
    void normalStrategyIsCorrectType() {
        assertTrue(ItemType.NORMAL.strategy() instanceof NormalItemUpdater);
    }
}
