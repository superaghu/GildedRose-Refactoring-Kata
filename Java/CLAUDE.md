# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

This is the **Gilded Rose kata** — a refactoring exercise. The goal is to refactor `GildedRose.updateQuality()` and add support for "Conjured" items, without modifying the `Item` class.

## Build & Test Commands

Both Gradle (preferred) and Maven wrappers are included. Run from the `Java/` directory.

```bash
./gradlew test                          # run all tests
./gradlew test --tests 'com.gildedrose.GildedRoseTest.foo'  # run a single test by method name
./gradlew -q texttest                   # run the TextTest fixture (prints 30 days by default)
./gradlew -q texttest --args 10         # run TextTest fixture for 10 days
./mvnw test                             # alternative: Maven
```

## Architecture

There are only two production classes in `com.gildedrose`:

- **`Item`** — data class with public mutable fields: `name`, `sellIn`, `quality`. **Do not modify this class** — that is a constraint of the kata.
- **`GildedRose`** — holds an `Item[]` and exposes `updateQuality()`, which applies daily aging rules to all items. This is the class to refactor.

### Item behavior rules (encoded in `updateQuality`)

| Item | sellIn | quality |
|---|---|---|
| Normal items | decreases by 1/day | decreases by 1/day; 2/day after sell-by |
| "Aged Brie" | decreases by 1/day | *increases* by 1/day; 2/day after sell-by |
| "Sulfuras, Hand of Ragnaros" | never changes | never changes (always 80) |
| "Backstage passes to a TAFKAL80ETC concert" | decreases by 1/day | +1 when >10 days, +2 when 6-10 days, +3 when 1-5 days, drops to 0 after concert |
| "Conjured" items | decreases by 1/day | **not yet implemented** — should degrade at 2x normal rate |

Quality is always clamped to 0-50 (except Sulfuras at 80).

### Test infrastructure

- `GildedRoseTest` — JUnit 5 unit tests (currently a single placeholder that intentionally fails).
- `TexttestFixture` — prints item state over N days for approval/golden-master testing.

## Key Constraint

The `Item` class must not be altered (it belongs to a "goblin" who will attack you). All changes go in `GildedRose` or new classes.
