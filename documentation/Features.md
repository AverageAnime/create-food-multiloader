# Create Food — Features Reference

---

## Table of Contents

1. [Creative Tabs](#1-creative-tabs)
2. [Tooltips](#2-tooltips)
3. [Cloth Filter Interactions](#3-cloth-filter-interactions)
4. [Handcrafting](#4-handcrafting)
5. [Campfire Cooking](#5-campfire-cooking)
6. [Crafting Remainders](#6-crafting-remainders)
7. [Storage Items](#7-storage-items)
8. [Display Blocks](#8-display-blocks)
9. [Display Interactions](#9-display-interactions)
10. [Config Files Reference](#10-config-files-reference)
11. [Datagen](#11-datagen)

---

## 1. Creative Tabs

| Tab | Key | Contents |
|-----|-----|----------|
| `Create: Food` | `tab.createfood` | All food items (excluding buckets and display blocks) |
| `Create: Food - Display` | `tab.createfood.display` | Display block items |
| `Create: Food - Fluids` | `tab.createfood.fluid` | Fluid bucket items |

Items listed in `hide_items` are filtered out of all tabs automatically; a display block is hidden with its base item, a bucket with its fluid. The main tab also leaves out the empty container blocks (plate, small plate, bowl, large bowl, bottle) and `pumpkin_pie_block`, and the display tab leaves out the two generic display blocks.

---

## 2. Tooltips

### How Tooltips Work

- **Ingredients** — a list prefixed with `+`, shown under an "Ingredients" header
- **Compatibility** — a mod name shown in blue when the item requires a compat mod

Tooltips respect the `require_shift` setting.

### Tooltip Key Naming

```
tooltip.createfood.<ingredient_key>_ingredient
```

In code (new helper syntax):
```java
// Ingredient keys only (no compat). Keys are short: tips() adds tooltip.createfood. / tooltip.compat.
food("my_sandwich", 8, 0.7f, tips(null, "beef_ingredient", "lettuce_ingredient"));

// With compat key
bottle("my_bottle", 5, 0.8f, tips("peanut_butter", "peanut_butter_ingredient"));
```

> **Toolkit:** Ingredient key selection is in the Ingredients section of the Item tab. Existing keys are shown as clickable buttons. Custom keys can be added (they generate a lang entry automatically). The compat key toggle is also in the Tooltips section.

**Existing ingredient keys:** alfredo_sauce, apple, apple_cider, apple_cream_frosting, apple_custard, apple_ice_cream, apple_jam, asparagus, avocado, bacon, bayberry, beef, beef_meatballs, beetroot, bell_pepper, berry, berry_cream_frosting, berry_custard, berry_ice_cream, berry_jam, blueberry, bran_flakes, broccoli, brown_mushroom, butter, butterscotch, butterscotch_chips, butterscotch_fudge, cabbage, cacao_mass, calamari, cane_syrup, caramel, caramel_chips, caramel_fudge, carrot, cauliflower, cheese, cheese_sauce, cherry_blossom, chicken, chili_pepper, chocolate, chocolate_chips, chocolate_cream_frosting, chocolate_custard, chocolate_fudge, chocolate_ganache, chocolate_graham_cracker_pie_crust, chocolate_ice_cream, chorus_fruit, chorus_fruit_cream_frosting, chorus_fruit_custard, chorus_fruit_ice_cream, chorus_fruit_jam, cobweb, coffee, cookie_crumbs, corn, cranberry, cream_cheese, cream_frosting, crimson_fungus, croutons, cucumber, custard, dark_chocolate, dark_chocolate_chips, dark_chocolate_ganache, egg, egg_yolk, eggplant, ender_pearl, endermite, endermite_meatballs, fish, flesh, fried_egg, frikandel, fruit, garlic, ghast_tear, ginger, glow_berry, glow_berry_cream_frosting, glow_berry_custard, glow_berry_ice_cream, glow_berry_jam, goat_cheese, graham_cracker_pie_crust, gravy, green_tea, ham, hash_browns, honey, ice_cream, jam, kelp, ketchup, kroket, lemon, lettuce, marshmallow, mashed_potatoes, mayonnaise, melon, melon_cream_frosting, melon_custard, melon_ice_cream, melon_jam, mushroom, mutton, onion, peanut_butter, persimmon, pork, pork_meatballs, potato, pressed_cocoa, protein, pumpkin_custard, rabbit, rabbit_meatballs, raspberry, red_mushroom, rice, ricotta, rotten_flesh, ruby_chocolate, salmon, salt, sausage, scrambled_egg, slime, slime_apple, slimeballs, soul_berry, sour_cream, spider_eye, squid_ink, strider_meatballs, sugar, sweet_potato, syrup, taco_sauce, tea, toast, toffee, toffee_chips, toffee_fudge, tomato, tomato_sauce, turnip, ube, ube_cream_frosting, vegetable, vegetable_meatballs, warped_fungus, white_chocolate, white_chocolate_chips, white_chocolate_ganache, wither_berry, zucchini

### Custom Tooltips (Config)

The `custom_tooltips` config list adds ingredient tooltips to items from other mods. Format:

```
"mod:item_id|ingredient_key1,ingredient_key2[|compat_key]"
```

Custom tooltip changes require a game restart.

> Custom tooltips are a player/server config feature. Use `tips(...)` in `ItemRegistry.java` for items defined in the mod itself.

---

## 3. Cloth Filter Interactions

Holding a filled cloth filter in main hand and pressing RMB performs a filter interaction. The system reads from the `filter_interactions` config list.

Format: `"filter_item|offhand_item|filter_result|container_result"`

### Default Interactions

| Filter (main hand) | Offhand | Filter becomes | Produces |
|---|---|---|---|
| `cloth_filter_egg` | `minecraft:glass_bottle` | `cloth_filter_egg_yolk` | `egg_whites_bottle` |
| `cloth_filter_egg_yolk` | *(empty)* | `cloth_filter` | `egg_yolk` |
| `cloth_filter_cacao_mass` | `minecraft:bucket` | `cloth_filter_pressed_cocoa` | `cacao_butter_bucket` |
| `cloth_filter_pressed_cocoa` | *(empty)* | `cloth_filter` | `pressed_cocoa` |

In the config an empty off-hand is written as `none`, and every id is namespaced (`createfood:cloth_filter_egg|minecraft:glass_bottle|…`).

To disable: set `enable_filter_interactions = false`.

---

## 4. Handcrafting

Holding an item in main hand and a compatible item in offhand, then pressing RMB, attempts to craft a result from any vanilla 2-ingredient recipe.

### Filtering

The `filter` config list restricts outputs to a whitelist:

| Format | Example | Matches |
|--------|---------|---------|
| `mod:mod_id` | `mod:createfood` | Any item from that mod |
| `item:mod_id:item_id` | `item:farmersdelight:hamburger` | One specific item |
| `tag:mod_id:tag_name` | `tag:c:foods` | Any item matching the tag |

The `exclude` list uses the same format but blocks specific outputs regardless of the whitelist.

Additional options: `allow_single_item` (default: `false`) enables crafting from one item alone in main hand; `enable_particles` (default: `true`) toggles particle feedback on craft.

To disable: set `enable_handcrafting = false`.

---

## 5. Campfire Cooking

Holding a raw or cookable item and standing near any block tagged `farmersdelight:heat_sources` (within `horizontal_range` blocks sideways and `vertical_range` blocks up or down of the player, 3 and 1 by default) will slowly cook it using vanilla campfire cooking recipes. Smoke particles appear during cooking; flame particles and a campfire crackle sound play on completion.

The feature is off by default (`enable_campfire_cooking = false`). Once enabled, any campfire recipe is eligible; set `sticks_only = true` to restrict it to items that produce a `*_stick` result — intended for marshmallow sticks and hot dog sticks. The Shift key must be held unless `require_shift = false`.

| Config | Default | Effect |
|--------|---------|--------|
| `enable_campfire_cooking` | `false` | Toggle manual campfire cooking |
| `require_shift` | `true` | Only cook while the player is holding Shift |
| `sticks_only` | `false` | Restrict to results whose ID ends in `_stick` |
| `horizontal_range` | `3` | Blocks sideways to search for a heat source (1–16) |
| `vertical_range` | `1` | Blocks up or down to search for a heat source (0–8) |
| `campfire_cooking_exclude` | *(empty)* | Blacklist results, in the `mod:` / `item:` / `tag:` format of §4 |
| `campfire_cooking_filter` | *(empty)* | Whitelist results in the same format (if non-empty, only these cook) |

---

## 6. Crafting Remainders

### Egg Impact Remainder

Thrown egg → `eggshell` dropped at impact. Toggle with `enable_egg_impact_remainder`.

### Custom Crafting Remainders

Format: `"input_item|remainder_item"`. Default: `"minecraft:egg|createfood:eggshell"`, and `minecraft:mushroom_stew`, `minecraft:rabbit_stew`, `minecraft:beetroot_soup` → `"|minecraft:bowl"`.

> Only applies to vanilla crafting table recipes.

---

## 7. Storage Items

Two storage container items with configurable food-handling behavior.

### Cloth Sack

A placeable bag. Its options live in the server config under `blocks.storage.cloth_sack`.

| Config | Default | Effect |
|--------|---------|--------|
| `cloth_sack_allow_food` | `false` | Always accept food, whatever the filter says (see below) |
| `cloth_sack_eat_from_item` | `false` | Allow eating food directly from the sack |
| `cloth_sack_inventory` | `true` | When off, the sack has no working inventory and is purely cosmetic |
| `cloth_sack_stack` | `true` | Each slot holds a full stack; when off, one item per slot |
| `cloth_sack_exclude` | `item:createfood:cloth_sack` | Items blocked from entering the sack |
| `cloth_sack_filter` | *(empty)* | Items allowed in the sack (whitelist; if non-empty, only these) |

### Ration Box

A placeable box, under `blocks.storage.ration_box`. With food always allowed and no filter, it holds only food, and direct eating is enabled.

| Config | Default | Effect |
|--------|---------|--------|
| `ration_box_allow_food` | `true` | Always accept food, whatever the filter says (see below) |
| `ration_box_eat_from_item` | `true` | Allow eating food directly from the box |
| `ration_box_inventory` | `true` | When off, the box has no working inventory and is purely cosmetic |
| `ration_box_stack` | `false` | Each slot holds a full stack; when off, one item per slot |
| `ration_box_exclude` | *(empty)* | Items blocked from entering the box |
| `ration_box_filter` | *(empty)* | Items allowed in the box (whitelist; if non-empty, only these) |

**How the lists combine** (`ConfigParser.isStorageItemAllowed`): an excluded item is always refused. Otherwise food is accepted when `allow_food` is on; anything else is accepted if the filter is non-empty and matches it. With an empty filter the container takes *only food* when `allow_food` is on, and *anything* when it is off. Exclude and filter entries use the `mod:` / `item:` / `tag:` format of §4.

---

## 8. Display Blocks

Decorative blocks. Not obtainable via recipes — placed and interacted with in world.

### Plates

- **Place:** Bowl in hand, `Shift + RMB` on any surface
- **Toggle plate size:** Empty-handed, `Shift + RMB` on empty plate
- **Add serving:** `RMB` with compatible food; `Shift + RMB` for all at once
- **Remove serving:** `RMB` (one); `Shift + RMB` (all)
- **Eat from plate:** `Shift + LMB` — consumes one serving directly
- **Cut or roll:** `RMB` holding a tool, in either hand, processes one serving with Farmer's Delight cutting recipes for that tool. A rolling pin (`c:tools/rolling_pin`) also runs single-ingredient Ube's Delight baking mat recipes, Create pressing, and unheated single-item Create compacting. Items in `display_interactions_exclude` are skipped. Works without Farmer's Delight, Create or Ube's Delight (see Dipping below). Gated by `enable_cutting_board`; the pin's baking mat, pressing and compacting also by `enable_rolling_pin`
- **Break:** `LMB` — drops food block (full) or individual items + bowl (partial)

When `enable_generic_display` is `true` (the default), any item not explicitly registered can still be placed on an empty plate or bowl and rendered generically.

Empty display surfaces cycle between four forms with `Shift + RMB`: plate → small plate → bowl → large bowl → plate. A bowl or large bowl only toggles when it is a single one, and a large bowl only while it holds no fluid. Placing a food configured for a bowl display fills the bowl up as servings are added (instead of arranging them on a plate).

### Bottles & Bowls

- **Place:** `Shift + RMB` on any surface
- **Retrieve:** `RMB` on placed block
- **Break:** `LMB` — drops block version

Drinking a placed bottle, or decanting it with an empty glass bottle, leaves an empty bottle block (`createfood:bottle_block`) behind, the way a bowl already leaves `bowl_block`. Retrieving the drink whole still clears the block, since the item carries its own bottle. `RMB` that empty bottle with a filled bottle to stand that drink back up; `RMB` it empty-handed for the glass bottle. An emptied bottle keeps the glass shape of the drink it held; `Shift + RMB` it empty-handed to cycle that shape (standard, mug, jar, tall, goblet, juice).

### Auto-Registration

> **Toolkit:** Most items are automatically caught by existing pattern-matching in `DisplayRegistry`. The toolkit checks the item ID against these patterns and informs you if new code is needed. The Display Block section in the Item tab only shows for regular items (not blocks or fluids, which are always auto-caught).

Matching is by **substring**, tried in `DisplayRegistry`'s declaration order, and the **first pattern an item ID contains wins** — so a specific pattern must be declared before the general one it contains (`kelp_roll_slice` before `slice`, `_jam_bottle` before `_bottle`). Entries marked *+ small plate* register both a plate and a small plate display.

| Type | Patterns, in order |
|------|----------|
| Plate food (`PLATE_FOOD`) | `_plate` |
| Plate | `kelp_roll`, `cannoli`, `cream_mini_waffle`, `honeyed_mini_waffle`, `mini_waffle`, `pizza`, `salt_dough`, `cheese_block`, `gyro`, `waffle`, `cake`, `pie`, `burger`, `meatball_sandwich`, `hash_browns_sandwich`, `sandwich`, `toast`, `smore`, `hot_dog`, `wrap`, `taco`, `burrito`, `ice_cream_stick`, `cotton_candy_stick`, `stick`, `cone`, `bar_of`, `popsicle`, `breakfast_bar`, `protein_bar`, `pemmican` |
| Plate + small plate | `_truffle`, `kelp_roll_slice`, `meringue_cookie`, `gelatin_dessert`, `scotch_egg_slice`, `cupcake`, `shortcake`, `cookie_sandwich`, `calzone`, `cookie`, `scone`, `muffin`, `pastry`, `sweet_roll`, `jam_donut`, `jam_chocolate_donut`, `donut`, `fudge`, `baked_potato`, `_chocolate` |
| Small plate | `slice`, `mini_cream_pie`, `mini_smores_pie`, `mini_cookie_cream_pie`, `mini_chocolate_pie`, `tart` |
| Bottle | `hot_chocolate_bottle`, `hot_dark_chocolate_bottle`, `hot_white_chocolate_bottle`, `_jam_bottle`, `cane_syrup_bottle`, `skim_milk_bottle`, `gravy_bottle`, `_sauce_bottle`, `sugar_cane_juice_bottle`, `egg_whites_bottle`, `_juice_bottle`, `_trifle_bottle`, `_ganache_bottle`, `dulce_de_leche_bottle`, `chocolate_bottle`, `dark_chocolate_bottle`, `white_chocolate_bottle`, `chocolate_milk_bottle`, `fruit_smoothie_bottle`, `_bottle` (catch-all) |
| Bowl (display bowl) | `_powder`, `powdered_sugar` |
| Bowl food | `ice_cream_bowl`, `soup_bowl`, `stew_bowl`, `_bowl` (catch-all) |
| Large bowl | `salad` |

The table groups patterns by type; the order that decides a match is the one in `DisplayRegistry`, where the types are interleaved (`slice` sits before `pizza`, `ice_cream_bowl` before `waffle`, `salad` before `cookie`).

**Skip patterns** — items containing any of these substrings are never auto-registered: `raw_`, `stick_1`, `stick_2`, `dough`, `chips`, `dried_coffee_beans`, `chocolate_berries`, `chocolate_apple`, `bread_slice`, `toast_slice`, `apple_slice`, `tropical_fish_slice`, `pretzel_stick`, `taco_shell`, `donut_hole`, `pie_crust`, `tart_shell`, `sliced`. Two exemptions: `salt_dough` and every raw pizza block are displayed despite matching `raw_`/`dough`, because the raw pizza line is assembled on a plate.

### Excluded Items

`apple_slice`, `fish_sticks`, `mozzarella_sticks`, `cookie_crumbs`, `chorus_fruit_slice`, `waffle_cone`, `meat_pie_filling`, `dumpling_wrappers`, `pumpkin_pie_block`, `pumpkin_pie_slice`, `graham_cracker_chocolate_marshmallow`, `graham_cracker_chocolate`, `chocolate_graham_cracker_chocolate_ice_cream`

> **Toolkit:** If your item doesn't match an auto-pattern, the toolkit generates the `EXCLUDED_ITEMS` entry or the `register.add(...)` line as appropriate.

---

## 9. Display Interactions

Using a held item on a placed food combines the two, and a single large bowl (`createfood:large_bowl_block`) doubles as a fluid container you can dip food into.

### Transforming placed food

Right-clicking a placed food with a held item resolves against recipes that already exist, in this order:

1. **Take the contents out** — hold the matching empty container (a glass bottle at a placed drink). You get the drink item and the empty container is left standing.
2. **Top it up with a fluid** — hold a filled container. Its fluid plus the placed food resolves a `create:filling` recipe. The amount must match exactly, so nothing is destroyed; a bucket will not apply to a 250mb recipe.
3. **Apply an ingredient** — a two-ingredient crafting recipe of the placed food plus the held item. This is the same recipe pool handcrafting reads, and needs no Create.
4. **Create deploying recipes** — only for the handful of results that exist nowhere else, such as the chip milkshakes.
5. **Several servings at once** — only when nothing above matched, and only on a block holding more than one serving. A container holding a whole multiple of the recipe's amount fills that many servings: a 250mb ganache bottle tops two caramel shortbreads at 125mb each. Otherwise a shapeless crafting recipe of several placed servings plus the held item: four shortbreads and a caramel piece become four caramel shortbreads. The block must hold at least that many servings, so again nothing is destroyed.

As many servings are converted as the held stack can pay for, one held item per serving or, in step 5, per group of servings. **When the block can represent the whole result it becomes that block** — a placed milkshake bottle plus chocolate chips becomes the chip milkshake bottle; a plate of four bases plus four ingredients becomes a plate of four results. Only a partial conversion, or a result with no block of that family, hands you items instead.

Because this runs off an ordinary right-click, a Create Deployer can drive it.

Excluded foods (`display_interactions_exclude`) are skipped. The list names the food being transformed — an item on it can still be used as an ingredient.

### Dipping

This is the mod's first *functional* Create integration — the ~550 `create:filling` and `create:emptying` recipe JSONs under `data/createfood/recipe/create/` previously only existed for Create's own machines. Create is not a build dependency; the recipes are read at runtime via registry lookup plus reflection, the same approach the plate uses for Farmer's Delight cutting recipes.

**Without Create, Farmer's Delight or Ube's Delight** their recipes are copied onto this mod's own `createfood:adapted_*` types at load, with only that mod's own `mod_loaded` condition removed, so dipping, topping and plate cutting/rolling keep working (Fabric included, where Create does not exist). The library's `RecipeAdapter` does this on the raw JSON before the loader evaluates conditions, so every other condition — `createfood:enabled`, other mods' `mod_loaded`, tag guards, retired recipes — still applies. Copies naming the absent mod's own items are skipped. With the mod installed nothing is copied. See the wiki's Adapted Recipes page for the types and writing them by hand.

### Holding fluid

Only a lone bowl holds fluid; a stack of 2–8 behaves exactly as it always has. Capacity is 4000mb (four buckets), configurable via `large_bowl_capacity_mb`.

Fluid is stored as raw millibuckets and recipes are charged their exact declared amount. Every amount in the mod divides 1000 evenly, so no rounding error is possible across fill/dip cycles. "Servings" (`amount / 125`) lines up exactly with the smallest container — a stick or a bread slice is one serving.

| Source | Amount | Returns |
|--------|--------|---------|
| Any bucket | 1000mb | Empty bucket |
| Concentrate bottle (`create:emptying`) | 500mb | Glass bottle |
| Bottle (`create:emptying`) | 250mb | Glass bottle |
| Filled bowl (`create:emptying`) | 250mb | Bowl |
| Ice cream stick (`create:emptying`) | 125mb | Stick |

A pour is refused outright if it does not fit in full or if the bowl holds a different fluid — nothing is ever partially consumed.

### Taking fluid back out

Dipping an empty container fills it, which is the normal way to empty a bowl: a glass bottle takes 250mb (500mb for a concentrate), a bowl 250mb, a stick or waffle cone 125mb. These come from the 96 container-input filling recipes (87 of ours, plus overrides in the `create` and `delightfulcreators` namespaces; the waffle cone is matched by the `c:waffle_cone` tag) and are allowed by default; add them to `display_interactions_exclude` to restrict dipping to food only.

Buckets are the exception and are handled natively in both directions, because Create's data never covers them — no filling recipe takes `minecraft:bucket` and no emptying recipe produces one. A bucket is all-or-nothing, so only a completely full bowl can fill one.

### Dipping food

One item converts per click; the result goes to the player's inventory, or drops at their feet if it does not fit.

Exclusion is by item or tag (`display_interactions_exclude`, in the `item:` / `tag:` / `mod:` format of §4), never by a name pattern — `createfood:ice_cream_bowl` and `createfood:pretzel_stick` are genuine food dips despite reading like containers, while bare `minecraft:bowl` and `minecraft:stick` are containers.

### Losing the fluid

A filled bowl refuses the plate toggle, refuses pickup, and refuses to be stacked on, so fluid cannot be discarded by accident. Broken at exactly 1000mb it leaves a fluid source block behind; at any lesser amount the fluid is lost.

---

## 10. Config Files Reference

### `createfood-client.toml`

| Setting | Default | Effect |
|---------|---------|--------|
| `show_compatibility` | `true` | Show compat mod name in tooltips |
| `show_ingredients` | `true` | Show ingredient list in tooltips |
| `require_shift` | `false` | Only show tooltip details when Shift is held |
| `custom_tooltips` | *(see §2)* | Add ingredient tooltips to any item. Requires game restart. |
| `always_display_upright` | `false` | Force all display blocks to render upright regardless of placement |
| `show_sack_block_icons` | `true` | Show content icons on placed cloth sack blocks |
| `show_tooltip_icons` | `true` | Show icons in storage item tooltips |
| `cooking_pot_display` | `true` | Show liquid, ingredients and the finished meal inside Farmer's Delight cooking pots; pots only bubble while holding liquid. NeoForge only |

### `createfood-common.toml`

Read before registries are built, so every option here except `hide_items` needs a game restart.

| Setting | Default | Effect |
|---------|---------|--------|
| `hide_items` | *(empty)* | Hide items and disable recipes. Requires `/reload`. Enabled addons add their own entries (Create: Food+ hides its compat items this way). |
| `addons_enabled` | *(all)* | Which addon packs are active |
| `block`, `fluid`, `item` | *(empty)* | Register custom blocks, fluids and items. Formats: `name\|type\|slice_item_id` or `name\|type`; `name` or `name\|slopeFindDistance\|levelDecreasePerBlock`; `name\|type\|nutrition\|saturation` or `name\|type` |
| `display_block` | 7 entries (Create's chocolate bar, builder's tea and sweet roll, Farmer's Delight's pumpkin pie slice and sweet berry cheesecake, vanilla cake and pumpkin pie) | Give another mod's item a display block. Format: `mod:item_id\|display_type\|max_stack[\|height[\|particles]]` |

### `createfood-server.toml`

**Effects**

| Setting | Default | Effect |
|---------|---------|--------|
| `category_overrides` | *(empty)* | Override which effect fires for a named category. Format: `"category_name\|mod_id:effect_id"` |
| `enable_default_effects` | `true` | Apply the built-in effect set; when off only effects configured through `category_overrides`/`item_overrides` fire |
| `stack_duration` | `true` | Sum durations of an effect already active when the same Create: Food effect is applied again |
| `max_stacked_duration` | `36000` | Ticks a stacked effect cannot exceed, 0–1728000 (0 = uncapped) |
| `item_overrides` | *(empty)* | Override or suppress effects on specific items. Format: `"item_id\|category_or_effect_id\|duration\|amplifier[\|chance]"` or `"item_id\|category_or_effect_id\|remove"` — chance is a float 0.0–1.0 |
| `nutrition_saturation` | *(empty)* | Override nutrition and/or saturation for any item. Format: `"item_id\|nutrition\|saturation"` — use `-` to keep the built-in value |

**Interactions**

| Setting | Default | Effect |
|---------|---------|--------|
| `enable_handcrafting` | `true` | Toggle two-ingredient RMB hand crafting |
| `allow_single_item` | `false` | Allow handcrafting with only a main-hand item |
| `enable_particles` | `true` | Show particle effects on handcraft |
| `filter` | *(empty)* | Whitelist hand crafting outputs (see §4 for format) |
| `exclude` | `item:createfood:egg_yolk`, `tag:minecraft:enchantable/durability`, `tag:minecraft:enchantable/vanishing`, `tag:c:tools` | Blacklist specific hand crafting outputs |
| `enable_filter_interactions` | `true` | Toggle cloth filter RMB interactions |
| `filter_interactions` | *(4 default entries)* | Define filter item → result interactions |
| `enable_campfire_cooking` | `false` | Toggle manual campfire cooking (see §5) |
| `sticks_only` | `false` | Restrict campfire cooking to `*_stick` results |
| `require_shift`, `horizontal_range`, `vertical_range` | `true`, `3`, `1` | Campfire cooking trigger and search range (see §5) |
| `campfire_cooking_exclude` | *(empty)* | Blacklist specific campfire cooking results |
| `campfire_cooking_filter` | *(empty)* | Whitelist campfire cooking results |
| `enable_pumpkin_pie_placement` | `false` | Allow placing vanilla pumpkin pie as a block |

**Crafting Remainders**

| Setting | Default | Effect |
|---------|---------|--------|
| `crafting_remainders` | `minecraft:egg\|createfood:eggshell`, and vanilla mushroom stew, rabbit stew and beetroot soup\|`minecraft:bowl` | Add remainder items to vanilla crafting recipes, furnace/smoker smelting and campfire cooking. Fluid buckets already return their bucket without an entry. |
| `enable_egg_impact_remainder` | `true` | Drop eggshell when thrown egg hits surface |

**Create compatibility**

| Setting | Default | Effect |
|---------|---------|--------|
| `expanded_basin_fluids` | `true` | Raise the basin's fluid slots from 2 to 4 per side. Turning it off discards fluid held in slots 3 and 4. |
| `basin_fluid_items` | `true` | Pour a filled bottle or bowl into Create's basin by hand, and fill an empty container from it, using Create's filling and emptying recipes |

**Display**

| Setting | Default | Effect |
|---------|---------|--------|
| `enable_cutting_board` | `true` | Allow cutting tools to process food on plates with cutting recipes |
| `enable_rolling_pin` | `true` | Allow a rolling pin on plates to also press, compact and use baking mat recipes |
| `enable_generic_display` | `true` | Allow any item to display generically on plates and bowls |
| `generic_display_exclude` | `tag:c:tools` | Items blocked from generic plate/bowl placement |
| `large_bowl_capacity_mb` | `4000` | Fluid a lone large bowl holds, 1000–16000 mb |
| `enable_display_interactions` | `true` | Transform placed food with a held item, and dip food into a large bowl of fluid (see §9) |
| `display_interactions_exclude` | *(empty)* | Items blocked from being transformed |

**Storage** (`blocks.storage.cloth_sack` / `blocks.storage.ration_box`)

| Setting | Default (sack / box) | Effect |
|---------|---------|--------|
| `*_allow_food` | `false` / `true` | Always accept food, whatever the filter says |
| `*_eat_from_item` | `false` / `true` | Eat food directly from the container |
| `*_inventory` | `true` / `true` | When off, the container has no working inventory |
| `*_stack` | `true` / `false` | Full stacks per slot instead of one item |
| `*_exclude` | `item:createfood:cloth_sack` / *(empty)* | Items refused |
| `*_filter` | *(empty)* / *(empty)* | Items accepted (see §7 for how the lists combine) |

Every exclude and filter list on this page except `filter_interactions` and `crafting_remainders` uses the `mod:` / `item:` / `tag:` format of §4; a bare item id matches nothing.

---

## 11. Datagen

Datagen runs on NeoForge (providers in `neoforge/.../datagen/provider/`, registered by `DataGeneratorRegistration`) and writes to `common/src/generated/resources`, which both loaders read. Coverage is automatic — every item in `ItemRegistry`, every block in `BlockRegistry`, and every fluid bucket in `FluidRegistry` is included. Each run produces:

- Item tags (`data/c/tags/item/<id>.json`, plus the collection and `_ingredient` tags declared in `ItemTagProvider`) and Farmer's Delight item tags
- Fluid tags (`data/c/tags/fluid/<id>.json`)
- Item models (`assets/createfood/models/item/<id>.json`)
- Blockstates, fluid block models and candle-cake models
- Block loot tables, and the addon loot conditions
- The shaped twin of every two-ingredient shapeless `*_from_crafting` recipe, under `data/createfood/recipe/crafting/shaped/`
- `addon-manifest.txt`

**Files you still write manually (or via toolkit):**
- Lang entries (`en_us.json`)
- Recipe JSONs, apart from the generated shaped twins
- Display block registration code (`DisplayRegistry.java`)
- Java registration lines (`ItemRegistry`, `BlockRegistry`, `FluidRegistry`)
- Block models for cakes, pies, pizzas, their slices and display plates (`assets/createfood/models/block/`)

**Textures you still need to create** (datagen references them but does not generate them):
- `textures/item/<id>.png` for every item
- `textures/block/<id>_top.png`, `_side.png`, `_inner.png` for cake/pie/pizza blocks
- `textures/fluid/<id>_still.png` and `<id>_flow.png` for fluids