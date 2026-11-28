# Fun-Mod 2.0

**Minecraft Java 1.21.11 · Fabric · Java 21 game runtime**

Fun-Mod 2.0 brings together lucky blocks, jewelry crafting, a shop system, and two custom dimensions.

## Included features

- A dedicated **Fun-Mod 2.0** creative inventory tab
- Lucky Block and Surprise Box with 11 possible outcomes
- Rainbow Block
- Jewelry items: gold bracelet, necklace, and four effect earrings
- Jewelry case and mannequin display item
- Cash register and shop key: summon up to three customers and collect emerald, dollar, or euro payments
- Travel seals for **Netherstorm** and **Luck Realm**
- Netherstorm travel triggers a thunderstorm
- Summon items for a named Iron Golem, Warden boss, and wandering trader
- Crafting recipes, item/block models, Turkish and English names, pixel-art textures, and a jewelry-shop chest loot table

## Work in progress

The summoned mobs currently use vanilla models with custom names and effects. The jewelry case is decorative and does not yet have a storage interface. Jewelry shops and storm-enhanced pillager camps are not yet generated in the world. The two dimensions currently use vanilla terrain generators and still need custom terrain, biomes, and structures.

## Build on Windows

Gradle for this project requires Java 25 to run the build tools. The generated mod is still compiled for Java 21 and is intended to run with Minecraft 1.21.11 on Java 21.

1. Install a Java 25 JDK for building.
2. Open the project folder in a terminal.
3. Run:

   ```bat
   gradlew.bat build
   ```

The JAR is created in `build/libs`.

## Download a built JAR

GitHub Actions builds this branch automatically. Open the repository's **Actions** tab, select the latest `build-fun-mod` run, and download the artifact named `Fun-Mod-2.0-Minecraft-1.21.11`. The ZIP contains the mod JAR. Install it in Minecraft's `mods` folder alongside Fabric API.

