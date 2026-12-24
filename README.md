# Awakening Suits

NeoForge 1.21.11 armor mod: a suit for each Awakening power (helmet, chestplate, leggings, boots) with crafting recipes and a creative tab.

## Getting the jar
1. Push this repo to GitHub.
2. Open the **Actions** tab, then the latest **Build mod jar** run.
3. Download the `awakening-suits-jar` artifact at the bottom of the run page, unzip it, and drop the `.jar` in your `mods` folder.

To publish a release with the jar attached: `git tag v1.0.0 && git push --tags`.

## Local build
```
./gradlew build      # jar ends up in build/libs/
./gradlew runClient  # launch the game from your dev environment
```
Needs Java 21.

## Where things are
| What | Where |
|---|---|
| Mod id, name, version, NeoForge version | `gradle.properties` |
| Armor stats | `src/main/java/com/awakeningsuits/ModArmorMaterials.java` |
| Item registration + creative tab | `src/main/java/com/awakeningsuits/ModItems.java` |
| Armor textures | `src/main/resources/assets/awakening_suits/textures/entity/equipment/` |
| Item icons | `.../textures/item/` |
| Recipes | `src/main/resources/data/awakening_suits/recipe/` |

## Renaming the mod id
The id `awakening_suits` appears in `gradle.properties`, `AwakeningSuits.java`, and the `assets/awakening_suits` and `data/awakening_suits` folders plus the `awakening_suits:` references inside the json files there. Change all of them together.

## Stats and enchanting
Both suits use vanilla netherite stats (20 armor points for a full set, toughness 3, knockback resistance 0.1 per piece, repaired with netherite ingots).
They are enchantable: `humanoidArmor(...)` marks them enchantable and the files in `data/minecraft/tags/item/enchantable/` add them to vanilla's enchantment item tags (Protection, Unbreaking, Mending, Thorns, Respiration, Feather Falling, etc.).

## Bundled resource pack
`src/main/resources/resourcepacks/ghast_dynasty_dragon/` is the "Ghast Dynasty dragon only" pack (Ender Dragon reskin). It shows up in Options > Resource Packs as **Ghast Dynasty Dragon** and must be switched on there. Its `.jem` models need OptiFine or Entity Model Features to take effect; the texture alone also loads without them. All credit for that pack goes to its original author.
