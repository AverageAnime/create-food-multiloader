### *** 3.2.0 ***
![newprev320](https://github.com/user-attachments/assets/fd7dd462-dd7e-46b3-9c87-107e2103db15)

#### Changes:
* Various recipe chains have been updated. See the full list of changes [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Recipe-Changelog).

#### Fixes:
* Fix right-click interactions converting non-food blocks from other mods. [(#65)](https://github.com/AverageAnime/create-food-multiloader/issues/65)
  * New block tag `createfood:display_interaction_blocks` to directly opt other mods' blocks into display interactions.
* Fix cooking pot salt recipe issue with Create Slice & Dice by adding load condition. [(#68)](https://github.com/AverageAnime/create-food-multiloader/issues/68)
* Fix bowls and bottles not being consumed when placed against Create's hand crank or valve handle on NeoForge. [(#69)](https://github.com/AverageAnime/create-food-multiloader/issues/69)
* Fix compostable items not being compostable on Fabric.
* Fix cutting a `boiled_egg` always giving two `eggshell`; the second is now a 25% chance.

### *** 3.1.0 ***
![newprev310](https://github.com/user-attachments/assets/b6343c59-4e9f-4a6c-9bc3-837bb160cfbf)

#### Changes:
* Built-in resource packs now only appear when the related mod is present. [(#58)](https://github.com/AverageAnime/create-food-multiloader/issues/58)
* Update ru_ru.json translations. [(#60)](https://github.com/AverageAnime/create-food-multiloader/pull/60)
* Various recipe chains have been updated. See the full list of changes [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Recipe-Changelog).
* Rebalanced nutrition, saturation, and effects for various foods.
  * Cooked meats are now changed to better match vanilla value spread.
  * Foods are no longer worth less than a food they are made from, e.g. pastries, donuts and toast.
* New config option `cooking_pot_display` to show the contents of Farmer's Delight cooking pots, similar to Create's basin. (Default: true)
  * Bubble particles will also only appear while heated with a fluid inside.
* Updated display plate interactions. They no longer require Create or Farmer's Delight installed, can convert multiple servings on a plate at once, and work on placeable blocks from other mods. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Adapted-Recipes).
* An empty `bottle_block` will now keep the shape of the drink it held. Use `Shift + RMB` empty-handed to cycle between shapes.
* Any rolling pin (`c:tools/rolling_pin`) used on placed food now uses pressing, single-ingredient compacting (unheated) and Ube's Delight baking mat recipes.
  * New config option `enable_rolling_pin` to turn this off while keeping knife cutting. (Default: true)
  * Items listed in `display_interactions_exclude` are now also skipped by tools on plates, e.g. `tag:c:ingots` to stop a rolling pin pressing ingots into sheets.
* New display blocks for `salt_dough`, `pizza_dough` and `raw_pizzas` so they can be placed and assembled on plates.
* Farmer's Delight `sweet_berry_cheesecake` can now be placed on plates.
* Delightful Creators and Cultural Creators bowl food buckets (soups, stews, `creamed_corn`, etc.) can now be crafted to and from 4 bowls, same as Create: Food's own soups.
  * Vanilla `mushroom_stew`, `rabbit_stew` and `beetroot_soup` now leave their bowl when used in crafting, added to the `crafting_remainders` default.

#### Fixes:
* Fix Farmer's Respite `coffee_bean` not being tagged making `espresso_powder` recipes not work. [(#45)](https://github.com/AverageAnime/create-food-multiloader/issues/45)
* Fix `ground_mushroom` recipes incorrectly using `c:mushrooms`; now uses `c:any_sliced_mushrooms` tag. [(#59)](https://github.com/AverageAnime/create-food-multiloader/issues/59)
* Fix `sequenced_assembly` recipes being rejected by KubeJS-Create. [(#61)](https://github.com/AverageAnime/create-food-multiloader/issues/61)
* Fix `create:milling` recipes missing `processing_time`. [(#62)](https://github.com/AverageAnime/create-food-multiloader/issues/62)
* Fix missing `create:deploying` and `create:filling` recipes. [(#63)](https://github.com/AverageAnime/create-food-multiloader/issues/63)
* Fix multi-serving plates deleting the other servings when cut; each use now takes one serving, leaving the container when empty.
* Fix chocolate graham cracker + ice cream recipes so they now take two scoops, same as other recipes.
* Fix Farmer's Delight `mutton_wrap` crafting recipe ignoring `hide_items`.
* Fix some pasta plate recipes missing load conditions.
* Fix `paprika` not being made from `nether_wart` in some recipes.
* Fix Create Crafts & Additions `cake_base_baked` not being tagged as `c:cake_base`.

### *** 3.0.0 ***

![newprev300](https://github.com/user-attachments/assets/03ae6e5f-27c5-4fea-9693-ebab9998a33b)

#### Changes:
* New config option `expanded_basin_fluids` to increase max input/output fluids in Create basins from 2 → 4. (Default: true)
* New config option `basin_fluid_items` to fill and empty Create basins by hand with filled container items. (Default: true)
* New config option `enable_default_effects` to turn off the built-in food effects, leaving only the ones set in config. (Default: true)
* New config option `stack_duration` to turn on effect duration stacking. (Default: true)
* New config option `max_stacked_duration` to cap a stacked duration, in ticks. (Default: 36000)
* New config option `addons_enabled` to enable additional config defaults. All cross-mod compat content is now addon-based. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Addons-Guide).
* Renamed `enable_dipping` to `enable_display_interactions` and `dipping_exclude` to `display_interactions_exclude`.
* Displayed food can now be modified by item interactions, based on existing recipes. Works on display blocks and on placeable foods. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Display-Blocks-Guide).
  * Removed 85 now redundant `create:item_application` recipes.
* The `small_bowl` is renamed to `large_bowl` since it carries more fluid. **Existing bowls will be removed**.
* The rice bowls are renamed to include kelp in the id. **Existing rice bowls will be removed**.
* The breakfast plates are renamed onto the `toast_plate` lines. **Existing breakfast plates will be removed**.
* Nutrition and saturation has been rebalanced to be consistently based on the food family, ingredients, and recipe cost.
* Effects are rebalanced to be consistently based on the ingredients, theme, and tier. Effect categories now fall back to a vanilla effect. Comfort effect is no longer used. Read more about food effects [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Food-Effects-Guide).
* Many recipe chains and compatibility recipes have been updated. See the full list of changes [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Recipe-Changelog).
* Standardized fluid amounts to 125mb / 250mb / 500mb / 1000mb (+ 750mb for batch outputs).
* New `bottle_block`, the empty glass bottle left standing when a placed drink is consumed.
* Adjusted display block model orientation in hand, GUI, etc.
* New small plate variants for cupcakes, donuts, pastries, filled chocolates, sweet rolls, calzones, gelatin desserts, cookies, muffins and fudge.
* New tags for use with Almost Unified. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Almost-Unified-Config).
* New built-in resource packs for changes to other mods' textures, models and item names, enabled by default.

#### Fixes:
* Fix bowls not being returned as crafting remainders. [(#54)](https://github.com/AverageAnime/create-food-multiloader/pull/54)
* Fix `cane_syrup_bottle` returning a bowl instead of a glass bottle.
* Fix `chocolate_cream_chocolate_cake_slice` using `chocolate_cream_cake_slice` texture on small plates.
* Fix `egg_whites` fluid duplication.
* Fix `items.effects.category_overrides` entries disabling the effect when a mod is absent.
* Fix `items.effects.item_overrides` being ignored when eating any food from its block form.
* Fix `scrambled_eggs_plate_bacon` using wrong tag.
* Fix cakes, pies, pizzas, waffles, candle cakes and bottle display blocks not applying compat effects when eaten from block.
* Fix generated tag files containing duplicates.
* Fix ration box / cloth sack not applying effects and deleting any returned container.
  * Always-edible food can now be eaten from storage on full hunger.
  * Eating from storage now respects eating speed.
* Fix various cooking recipes not requiring a container.
* Fix various recipe conditions.
* Fix various recipe names.
* Fix various recipe overlap.
* Fix various recipes using incorrect inputs.
* Fix various translation keys.

### *** 2.7.1 ***

#### Changes:
* All cross-mod compat content is now entirely config based. In-game behavior should be identical after regenerating the following lists:
  * `createfood-common.toml` - `block`, `display_block`, `fluid`, and `item`
  * `createfood-client.toml` - `custom_tooltips`
  * `createfood-server.toml` - `effects`
* Config option `block` now accepts the `cake_base`, `cheese` and `gyro_meat` types.
  * `cake` now gets candle-cake variants.
* Config option `display_block` now accepts the `plate_food` display type.
  * `height` field now accepts fractions.
  * `particles` field now also applies to `bowl` and accepts a particle id (e.g. `minecraft:snowflake`).
* Config option `fluid` now accepts a bare `name` field to use default fluid behavior.
* Config option `item` now accepts the `plain_cr` type.
* Config option `custom_tooltips` takes an optional third field, `compat_key`.

#### Fixes:
* Fix issue with custom display blocks and fluids not being created in `createfood-common.toml`.
* Fix custom content not being registered on initial launch.

### *** 2.7.0 ***
![newprev270](https://github.com/user-attachments/assets/a9de6be1-75ac-4d64-99c4-ac9fce31a0ea)

#### Changes:
* Update translations including ru_ru.json. [(#46)](https://github.com/AverageAnime/create-food-multiloader/pull/46)
* Config options `nutrition_saturation` and `item_overrides` (food effects) now allow overrides of any food.
* Added display bowls. Mechanics are the same as display plates, but generically displayed items are always upright and bowls cannot be used as cutting boards.
* Added small display bowls that can hold fluid. `RMB` with a fluid container to pour it in, then `RMB` with a food item to dip it. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Fluid-Dipping-Guide).
  * New config options `enable_dipping` and `dipping_exclude`.
  * Holds 4000mb. Breaking at maximum capacity leaves a fluid source block behind; below that the fluid is lost.
* Empty plates & bowls now stack. 
  * `plate` → 6, `bowl` → 4, `small_plate` → 12, `small_bowl` → 8.
* Rename config option `enable_generic_plates` → `enable_generic_display`.
* Update config option `crafting_remainders` to work the same as native remainders, with some additional modifications. 
  * Default config now includes cake batter buckets → empty bucket.
  * Smelting & smoking recipes now returns the config remainder to the output slot.
    * Create's bulk smoking/blasting now returns the config remainder alongside the result as a dropped item.
  * Campfire cooking recipes returns the config remainder alongside the result as a dropped item. 
    * Hand-held campfire cooking recipes will return the config remainder to the inventory.
* Added/improved compatibility with Fruits Delight, Veggies Delight, Rustic Delight, Hearth and Harvest, Cultural Delights, Expanded Delight, Create: Ratatouille, Create: Ratatouille Fried Delights and Create Confectionery.
  * Support for the food effects from Fruits Delight & Hearth and Harvest. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Compatibility).
  * New recipes using recipe types from other mods.
  * Display name renames & tooltips.
  * Renamed `c:chili_pepper` to `c:pepper` and other various tag updates.
* Full tooltip compatibility with Jade. 
* You can now `RMB` with tools tagged `c:tools/wrench` to pick up display blocks directly.
* New config options `horizontal_range` and `vertical_range` for campfire cooking. (Default: 3/1).
* Reorganized config options.
* Removed `corn_stick` item.

#### Fixes:
* Fixes to handcrafting to prevent tool loss & erroneous offhand block placement. [(#44)](https://github.com/AverageAnime/create-food-multiloader/pull/44)
* Fix `chorus_fruit_cookie` recipes using incorrect inputs. [(#47)](https://github.com/AverageAnime/create-food-multiloader/issues/47)
* Fix client/server issue. Options have been moved from `createfood-client.toml` to `createfood-common.toml`. [(#50)](https://github.com/AverageAnime/create-food-multiloader/issues/50)
* Fix certain items from being deleted when dual wielded + `RMB`. Added `minecraft:enchantable/vanishing` and `minecraft:enchantable/durability` to `handcrafting_exclude` list.
* Fix missing recipes for 2.5.0 items & other minor recipe issues.

### *** 2.6.0 ***

#### Changes:
* Update compat ru_ru.json. [(#43)](https://github.com/AverageAnime/create-food-multiloader/pull/43)
* Campfire recipes can now be crafted by holding items near blocks tagged `farmersdelight:heat_sources` while holding `Shift`. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Campfire-Cooking-Guide).
* Food effects can now have a % chance to occur, which is displayed via tooltip. By default, everything has a 100% chance.
* `RMB` with an excluded item will no longer convert an empty display plate back to a bowl.
* You can now hide fluid buckets via fluid id (_bucket not needed).
* `ube_cake_batter` and `ube_cream_frosting` added to default hide list.
* Changed ID: `buttered_toast` -> `toast_butter`

#### Fixes:
* Fix cane_syrup_bottle_block outline.

### *** 2.5.0 ***
![newprev240](https://github.com/user-attachments/assets/c0ef7c6c-5f4a-40ae-840d-091340765f42)

#### Changes:
* Added `createfood:egg_yolk` and `c:tools` to the default handcrafting exclude list. [(#35)](https://github.com/AverageAnime/create-food-multiloader/issues/35)
* Pumpkin pie slice is now hidden by default. Pumpkin pie slice display plate moved to config. [(#40)](https://github.com/AverageAnime/create-food-multiloader/issues/40)
* You can now eat from display blocks with `Shift + LMB`.
* Added new settings. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Config-Options).
  * `enable_generic_plates` allows plates to generically display any item. (Default: true)
    * `always_display_upright` places the display item vertically. When false, items will be placed horizontally on the plate with only those tagged `create:upright_on_belt` displaying vertically. (Default: true)
    * `generic_display_exclude` exclude items/tags from being displayed. (Default: `c:tools`)
  * `enable_cutting_board` allows plates to act as a Farmer's Delight cutting board. (Default: true)
    * Unlike the cutting board, it does not support stacks and does not automate well, but does allow for off-hand processing.
  * `enable_single_handcraft` to allow handcrafting to work for single items. (Default: false)
  * `enable_handcraft_particles` to add particle effect to handcrafting. (Default: true)
* Vanilla and Create display plates are now made via config.
  * Added vanilla cake display plate.
* Added support for various effects from Brewin' and Chewin', Candlelight, Create: Confectionary, and RunicLib: `raging`, `sweet_heart`, `refreshed`, `well_served`, `rest`, `stimulation`, `adrenaline`, `berserk`, `blood_clot`, `brimstone_vision`, `caffeinated`, `lava_walking`, `perception`, `pyromaniac`, `water_walking`.
  * Most are not used by default.
* Added `minecraft:cat_food` tag for `createfood:raw_tropical_fish_slice`.
* Changed Display Block creative tab to use the breakfast plate block.
* Minor rebalancing of some food effects.
* Candles can now be added to cakes.
* Added tag support for Create: Confectionery, Hearth & Harvest, and Rustic Delight.
* Crafting recipes for ice creams and milkshakes now use bottles.

#### Fixes:
* Fix crash related to `c:tomato_sauce` tag. [(#36)](https://github.com/AverageAnime/create-food-multiloader/issues/36)
* Fix model issues with `farmersdelight:sweet_berry_cheesecake`. [(#38)](https://github.com/AverageAnime/create-food-multiloader/issues/38)
* Fix duplication with storage blocks. [(#39)](https://github.com/AverageAnime/create-food-multiloader/issues/39)
* Fix load conditions for various compat cookie recipes. [(#41)](https://github.com/AverageAnime/create-food-multiloader/issues/41)
* Fix `createfood:chocolate_cream_chocolate_cake` model.
* Fix recipes for `cream_pie_filling`. Now uses `c:heavy_cream` to avoid overlap with `cake_batter`.
* Fix recipes for `tater_tots` to use proper `c:flours/wheat` tag. 
* Fix various inconsistent juice recipe input/output amounts.

### *** 2.4.0 ***
![newprev240](https://github.com/user-attachments/assets/730ab5d3-46b5-4521-8ccf-81a8e88b4d41)

#### Changes:
```
Fabric version released.
```
* Restructure config + added new settings: `custom_item`, `custom_block`, `custom_fluid`, `enable_pumpkin_pie_placement`. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Config-Options).
* Updated recipe chains: `cakes`, `cupcakes`, `butter`, `heavy_cream`, `sour_cream`, `yogurt`, `graham_cracker_pie_crust`, `pumpkin_pie_filling`.
* Removed items: `raw_cake_base`, `raw_ube_cake_base`, `raw_cupcake_base`, `raw_chocolate_cupcake_base`, `raw_muffin_base`, `raw_chocolate_chip_muffin`, `raw_caramel_chip_muffin`, `raw_dark_chocolate_chip_muffin`, `raw_toffee_chip_muffin`, `raw_white_chocolate_chip_muffin`,`raw_butterscotch_chip_muffin`.
* Updated translations: `zh_cn.json` [(#30)](  https://github.com/AverageAnime/create-food-multiloader/pull/30), `ru_ru.json`.
  * Added: `de_de.json`, `fr_fr.json`.
* Updated custard recipes to use new milk tag. [(#33)](https://github.com/AverageAnime/create-food-multiloader/issues/33)
* Update NeoForge version to `21.1.219`.
* Change Farmer's Delight `kelp_roll` recipe to use `c:carrot`.

#### Fixes:
* Fix crash related to brewery effect ids. [(#29)](  https://github.com/AverageAnime/create-food-multiloader/pull/29), [(#32)](https://github.com/AverageAnime/create-food-multiloader/issues/32), [(#34)](https://github.com/AverageAnime/create-food-multiloader/issues/34)
* Fix model/texture mip level issues related to plate textures. [(#31)](https://github.com/AverageAnime/create-food-multiloader/issues/31)
* Fix crafting remainders: `ice_cream_bowls`, `meatball_sticks`.
* Fix some ingredient tooltips.
* Fix some incorrect recipes.

### *** 2.3.0 ***
![newprev230](https://github.com/user-attachments/assets/92ce9b96-dbfe-41eb-9b98-da327b60b537)

#### Changes:
* Farmer's Delight is no longer a required dependency.
* New settings in `createfood-server.toml`.  Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Config-Options).
  * New `handcraft_exclude` list in config. [(#26)](https://github.com/AverageAnime/create-food-multiloader/issues/26)
  * Add your own display blocks with `custom_display_block`.
  * New `nutrition_saturation` setting to modify values on food items.
  * Customize food effects. Read about supported effects [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Compatibility).
* `hand_craft` / `Hand Craft` renamed to `handcraft` / `Handcraft`.
* New storage items: `cloth_sack` and `ration_box`. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Storage-Blocks-Guide).
* Nachos are no longer a compat item and are no longer hidden by default.
* Add ingredient tooltips for Farmer's Delight `kelp_roll`.
* Add more Display Delight translations.

#### Fixes:
* Fix `creme_brulee` not being a drink.
* Fix missing heated requirement for some recipes.
* Fix cheese not being in calzone tooltip.
* Fix various translations, recipes, and textures.
* Fix `marshmallow_dark_chocolate` being hidden by default.

### *** 2.2.0a ***

#### Fixes:
* Fix projectile crash. [(#24)](https://github.com/AverageAnime/create-food-multiloader/issues/24)
* Fix crafting crash. [(#25)](https://github.com/AverageAnime/create-food-multiloader/issues/25)

### *** 2.2.0 ***
![newprev220](https://github.com/user-attachments/assets/944db275-845a-4832-a174-8ba1d8f1c699)

#### Changes:
* New settings in`createfood-server.toml`.  Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Config-Options).
* Crafting recipes with only two ingredients can now be made by holding the ingredients in each hand and using `RMB`. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Handcrafting-Guide).
* Filled cloth filters now have right click interactions to strain the contents. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Cloth-Filters-Guide).
* Display Delight supported items can now be placed onto Create: Food plates.
* Create: Food plates now support bulk serving placement using `Shift + RMB`.
    * Bulk placement does not work for Create: Food supported items placed on Display Delight plates. Only single placement will occur.
* Eggshells can now be obtained by using eggs in crafting recipes and by throwing them.
* Increased amount of eggshells used to make rich soil from 3 to 8.
* Chicken patty recipes have been updated to match new items.
* The following are no longer compat items and are no longer hidden by default:
    * Paprika can now be made from nether wart if chili peppers aren't available
        * Cinder flour can also be used as a substitute for paprika.
    * Spicy chicken nuggets
    * Spicy sausages
* Decreased nutrition values for sausage biscuit items by 2.

#### Fixes:
* Fix milling recipes. [(#11)](https://github.com/AverageAnime/create-food-multiloader/issues/11) / [(#18)](https://github.com/AverageAnime/create-food-multiloader/issues/18)
* Fix ube tags / recipes. [(#13)](https://github.com/AverageAnime/create-food-multiloader/issues/13)
* Fix bowl duplication. [(#14)](https://github.com/AverageAnime/create-food-multiloader/issues/14)
* Fix chocolate cooking pot and mixing recipes. [(#16)](https://github.com/AverageAnime/create-food-multiloader/issues/16)
* Fix tomato sauce and chocolate filling recipes + tags. [(#17)](https://github.com/AverageAnime/create-food-multiloader/issues/17)
* Fix recipe conflict from `c:powderable_eggs` tag. [(#21)](https://github.com/AverageAnime/create-food-multiloader/issues/21)
* Fix stew recipes.
* Restore some blockstate files to remove log errors.
* Fix missing cloth filter remainder.
* Fix missing some bottle crafting remainders.
* Fix pasta with meatballs filling recipe.

### *** 2.1.0 ***

#### Changes:
* Create is no longer a required dependency.
* Most Create: Food items can now be displayed on plates. Read more [here](https://github.com/AverageAnime/create-food-multiloader/wiki/Display-Blocks-Guide).
    * Create's bar of chocolate, builder's tea, and sweet roll can also be displayed.
* Compatibility items are now hidden by default.
* New sliced crimson fungus and sliced warped fungus. 
    * No current uses, will add in next update.

#### Fixes:
* Fix missing recipes for gyro meat slices and Farmer's Delight wrap. [(#3)](https://github.com/AverageAnime/create-food-multiloader/issues/3)
* Fix grain tag used for slime bucket recipe. [(#4)](https://github.com/AverageAnime/create-food-multiloader/issues/4)
* Fix missing loot table. [(#5)](https://github.com/AverageAnime/create-food-multiloader/issues/5)
* Fix missing translation key. [(#10)](https://github.com/AverageAnime/create-food-multiloader/issues/10)
* Fix amount of cheese slices received when using cutting board recipe. 
* Fix amount of stews received in cooking and mixing recipes.
* Fix folder for `create:upright_on_belt` tag.
* Fix missing compat tooltip for corn flour.

### *** 2.0.0a ***

#### Changes:
* Add missing loot tables for block items.

#### Fixes:
* Fix crash on servers. [(#2)](https://github.com/AverageAnime/create-food-multiloader/issues/2)
* Pumpkin pie fixes.
* Fix filled piping bags crafting recipes.

### *** 2.0.0 ***

#### Note: Repository has [moved](https://github.com/AverageAnime/create-food-multiloader). Includes `1.21.1-neoforge`, `1.20.1-fabric`, and `1.20.1-forge`.
![newprev200](https://github.com/user-attachments/assets/7a11cedb-519d-45ac-b0fb-5ec4c350a2f3)

#### Changes:
* 50+ new items.
* Display names are now simplified to be closer to vanilla naming. 
* Ingredient and mod compatibility information is now displayed in tooltips. Recommend enable `searchAdvancedTooltips` if using JEI.
* New config `createfood-client.toml`. Disable items & adjust tooltips to your liking.
* Add upright on belt tags. [(#86)](https://github.com/AverageAnime/create-food/issues/86)
* Basic support for Display Delight. [(#90)](https://github.com/AverageAnime/create-food/issues/90)
* Balancing changes for cake recipes. [(#91)](https://github.com/AverageAnime/create-food/issues/91)
* Pumpkin pie, cheese block, and all frosted cakes are now placeable & sliceable.
* Standardize some fluid amounts.
* Adjust saturation for some biscuit sandwiches.
* Add composting for various items.
* Various minor texture updates.
* Cakes are no longer stackable to match vanilla behavior.
* Changed IDs:
    * `raw_chorus_cookie` -> `raw_chorus_fruit_cookie`
    * `raw_sweet_berry_cookie` -> `raw_berry_cookie`
* Removed items:
    * `mutton_wrap_onion_lettuce_tomato`
    * `mutton_wrap_onion_tomato`

#### Fixes:
* Fix chicken patty recipe. [(#79)](https://github.com/AverageAnime/create-food/issues/79)
* Fix missing melon jam filling recipe. [(#85)](https://github.com/AverageAnime/create-food/issues/85)
* Fix cotton candy stick mixing recipe. [(#92)](https://github.com/AverageAnime/create-food/issues/92)
* Fix cloth filter recipe. [(#95)](https://github.com/AverageAnime/create-food/issues/95)
* Fix crashes/errors related to tomato sauce filling recipes. [(#96)](https://github.com/AverageAnime/create-food/issues/96)
* Fix gelatin dessert block cutting recipe.
* Fix some emptying recipes using old fabric amounts.
* Fix cream cake textures having incorrect sides.
* Fix missing cooking recipes for pumpkin pie.
* Fix some missing saturation values.
* Fix some item application & deploying recipes not having remainder items.

### *** 1.21.1 Beta 3 ***
* 100+ item ID changes for naming consistency. **Existing versions will be removed when updating**. 
* Add translucent fluids.
* Fix blockstates for cakes to fix outlines.
* Remove hot biscuit sandwiches.
* Remove pastry bars. Replaced filled pastry bars with filled pastries.
* Fix Rustic Delight textures & add syrup coffee animated texture.
* Update chocolate cream cake textures to match other chocolate cream textures.
* Update cake item & block textures.
* Fix crash from chocolate filling recipes using incorrect tag. [(#69)](https://github.com/AverageAnime/create-food/issues/69)
* Fix boiled egg cooking recipe. [(#71)](https://github.com/AverageAnime/create-food/issues/71)
* Add cloth filter to salt mixing recipe to prevent overlap when making potions. [(#72)](https://github.com/AverageAnime/create-food/issues/72)
* Fix recipes not requiring heat. [(#74)](https://github.com/AverageAnime/create-food/issues/74)
* Remove wheat dough splashing recipe. [(#76)](https://github.com/AverageAnime/create-food/issues/76)

### *** 1.21.1 Beta 2 ***

* Fix recipes. [(#66)](https://github.com/AverageAnime/create-food/issues/66) & [(#67)](https://github.com/AverageAnime/create-food/issues/67)
* Fix blockstate jsons to prevent log spam.

### *** 1.21.1 Beta ***

* Should include all items/fluids/blocks from 1.1.11. Open an issue on GitHub if you find any missing items or broken recipes/tags.
* Fluid buckets are now in a separate creative tab.
* IDs changed for beef meatball items. More ID changes for other items mentioned in previous changelogs will follow.
* Asset changes for other mods are no longer found in built-in resource packs.
* Mod compatibility is largely intact, but hasn't been fully tested so recipe or tag issues are likely. 
