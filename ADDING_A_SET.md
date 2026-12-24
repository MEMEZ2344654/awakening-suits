# Adding a new armor set

1. **ArmorSets.java** - add one line: `add("my_set", "My Set", "iron_ingot:8", "black_wool:6");`
   (id in lowercase_with_underscores, display name, then `item:count` vanilla materials)
2. Add these files (replace `my_set`), all under `src/main/resources/assets/awakening_suits/`:
   - `textures/entity/equipment/humanoid/my_set_suit.png` and `humanoid_leggings/my_set_suit.png` (the worn armor, 64x32 layout, any 2:1 size)
   - `equipment/my_set_suit.json` (copy any existing one and change the texture name)
   - `textures/item/my_set_suit_helmet.png`, `_chestplate`, `_leggings`, `_boots` + matching `items/*.json` and `models/item/*.json`
   - `textures/block/my_set_armor_box.png` + `blockstates/my_set_armor_box.json`, `models/block/my_set_armor_box.json`, `items/my_set_armor_box.json`
   - names in `lang/en_us.json`: `item.awakening_suits.my_set_suit_helmet` ..., `block.awakening_suits.my_set_armor_box`
   - `data/awakening_suits/loot_table/blocks/my_set_armor_box.json`
   - add the 4 pieces to the tag files in `data/minecraft/tags/item/`
   Easiest: copy the files of an existing set and rename them.

The bench menu, the box block and the armor stand spawning all pick the new set up automatically.
