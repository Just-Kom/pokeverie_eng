# Pokeverie English Shop Categories Patch

A separate NeoForge addon for Minecraft 1.21.1. It does not modify the original Pokeverie JAR.

## Included translations

- 19 hardcoded category labels used by Pokeverie's merchant shop builder.
- The Travel Food shop JSON label (`旅行食物` → `Travel Food`).

The mixin changes category-name arguments only. It does not intentionally change item IDs, offers, prices, or stock.

## Build

GitHub Actions builds this project on pushes to `main`, pull requests, and manual workflow dispatch. Open the repository's **Actions** tab and download the `PokeverieEnglishShopCategories` artifact from a successful run.

Local build requirements: JDK 21 and Gradle 8.10.

```sh
gradle clean build
```

The resulting JAR is in `build/libs/`.

## Compatibility and testing

Targets Minecraft 1.21.1 / NeoForge 21.1 and Pokéverie 1.2.0. Mixin call sites were checked against the uploaded Pokéverie 1.2.0 JAR's embedded core JAR. The addon still needs a successful CI build and an in-game test in the full modpack.

Back up the world before testing. If the game reports a mixin application error, remove this addon JAR; the original mods are not modified.
