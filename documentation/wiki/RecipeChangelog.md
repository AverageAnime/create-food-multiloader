### ***3.2.0***

---

* Compacting a `cheese_block` from milk now also yields 1000mB of `whey`. Mixing `cream_cheese` and `liquid_cheese` from milk now also yields 250mB of `whey`.
* Milling `wheat` can now also yield `wheat_bran`.
* Compacting `sugar_cane` can now also yield `bagasse`.
* Boiling `cane_syrup` into `molasses` now also yields 18 `sugar`, and `molasses` into `blackstrap_molasses` 8 `sugar`.
* Apple, berry, chorus fruit and glow berry juices now also yield `fruit_pomace`, and so do Farmer's Respite apple cider and melon juice made in the mixer.
* Jams can now be made with `fruit_pomace` in place of one fruit: 1 fruit, `fruit_pomace` and 2 `sugar` compact into 1000mB, and the Cooking Pot jam bucket takes 1 fruit and `fruit_pomace` in place of 2 fruit.
* `cocoa_beans` can now be pressed, or cut with a rolling pin (`c:tools/rolling_pin`), into `cacao_nibs` and `cacao_husk`.
* New rolling pin cutting recipes: `wheat` into `wheat_bran`, `sugar_cane` into `bagasse`, and fruits (`c:fruits`) into `fruit_pomace`.
* `cheesecake_filling` can now be made from `ricotta`.
* `farmersdelight:horse_feed` can now be crafted with 2 `wheat_bran` in place of a hay bale.
* New ingredient alternatives, accepted wherever the original is:
  * `whey` in place of water in doughs (`c:dough_liquid`): butter, sugar, chocolate sugar, salt, ube sugar and pumpernickel doughs, Create's and Farmer's Delight's wheat dough, `protein_bar` and `breakfast_bar`.
    * `whey_bucket` in place of a water bucket (`c:dough_liquid_bucket`).
  * `wheat_bran` in place of flour (`c:baking_flour`): muffin batter and pumpernickel dough.
  * `whey_powder` in place of `milk_powder` (`c:dairy_powder`): `protein_bar` and `breakfast_bar`.
  * `bagasse` in Create's `cardboard_pulp` (`create:pulpifiable`).
  * `fruit_pomace` in place of fruit in `vinegar` (`c:vinegar_fruit`).
  * `molasses` in place of honey (`c:liquid_sweetener`): `graham_cracker` and `chocolate_graham_cracker`.
  * `egg_yolk` in place of an egg (`c:egg_wash`): coating raw chicken patty, fish sticks, mozzarella sticks and onion rings by hand, vegetable meatballs, and Cooking Pot `french_toast_slice`.
  * Any frying fat (`c:frying_fat`), `tallow` included, in Ratatouille: Fried Delights frying; Fried Delights', Hearth and Harvest's and Rustic Delight's oil bottles in the hand frying recipes.
  * Buttermilk and skim milk (`c:cooking_milk`) in Farmer's Delight and Delightful Creators stuffed potato and shepherd's pie, and Cultural Delights eggplant parmesan and spicy curry.
  * Skim milk (`c:any_milk`) in Create's builder's tea, Farmer's Delight hot cocoa, onion soup and pumpkin soup, and Cultural Delights creamed corn and elote.

---

### ***3.1.0***

---

* `bread_crumbs`, `cookie_crumbs`, `graham_cracker_crumbs` and `chocolate_graham_cracker_crumbs` cutting recipes now use a rolling pin (`c:tools/rolling_pin`) instead of a knife.
* `paprika` cutting, milling and Kaleidoscope Cookery millstone recipes now use `c:paprika_ingredient`, which adds `nether_wart`, matching pressing.
* `butter` is now pressed from `heavy_cream` (250mB), which also yields 125mB of `buttermilk`. The crafting recipe takes a `heavy_cream_bottle` alone and no longer needs `salt`.
* New ingredient alternatives, accepted wherever the original is:
  * `dulce_de_leche_bottle` in place of `caramel` (`c:any_caramel`): caramel apples, berries, chocolates, pastries, sweet rolls, toast, popcorn, pretzel and marshmallow sticks, `panna_cotta_bowl_caramel`.
  * `buttermilk` in place of milk in cooking (`c:cooking_milk_bottle`, `c:cooking_milk_bucket`): cake, muffin and waffle batters, `cheese_block`, yogurt, graham crackers, `french_toast_slice` and mashed potatoes.
  * `tallow` in place of `vegetable_oil_bottle` for frying (`c:frying_fat`): donut bases, croutons, `chicken_patty`, `fish_sticks`, `mozzarella_sticks`, `onion_rings`, `potato_chips`, `tater_tots`, pita bread and `fried_apple_pie`.
  * `sweet_berries` and `glow_berries` wherever `c:fruits` is accepted.
  * `skim_milk` in `hot_cocoa`.
* Removed `create:deploying` recipes that applied a fluid from its container. Use their existing `create:filling` recipes instead.
* Removed vanilla `mushroom_stew`, `rabbit_stew` and `beetroot_soup` crafting recipes in favor of the cooking pot.
* Removed crafting recipes that skipped an intermediate by using its ingredients instead:
  * `heavy_cream` + `salt` in place of `butter`: `toast_butter`, `scone_butter`, `french_toast_slice_butter`, `baked_potato_butter`, `pasta_plate_butter`, `pasta_plate_butter_cheese`, `raw_pastry_base`, `raw_chocolate_pastry_base`.
  * Chips in place of a hollow chocolate: `butterscotch_*`, `caramel_*`, `toffee_*` and `marshmallow_*` chocolates, `graham_cracker_chocolate`.
  * Crumbs, `butter` and `sugar` in place of the pie crust: `raw_cream_pie_graham_cracker`, `raw_cream_pie_chocolate_graham_cracker`.
  * Filling ingredients in place of `meat_pie_filling`: `raw_meat_pie`.
  * `raw_sausages` + `paprika` in place of `raw_spicy_sausages`: `raw_spicy_sausage_roll`.
* Removed remaining redundant `create:item_application` recipes.

---

### ***3.0.0***

---

* Milling `beetroot` now yields red dye, beetroot seeds and shredded beetroot.
* Removed `cocoa_beans` → `chocolate_chips` cutting recipe.
* Removed `condensed_milk` alt recipes that used `milk_powder`.
* Removed all mixing recipes that creates a filled bucket, bottle, or bowl.
* `*_jam` now uses heat.
* `*_juice` now uses 1 fruit down from 4.
* `*_waffle` cooking recipes updated to match mixing recipes.
* `cacao_butter` and `cream_cheese` now yields 4 from a bucket instead of 3.
* `cheese_block` now uses vinegar.
* `cheese_potato_dumplings` and `egg_dumplings` cooking recipes now yield 2.
* `chocolate`, `dark_chocolate`, and `white_chocolate` now uses sugar.
  * `chocolate` and `white_chocolate` now use milk powder.
* `cocoa_powder` cutting now yields 3.
* `cream_cheese` now uses heavy cream.
* `dark_chocolate` now uses cacao butter.
* `fried_pita_bread`, `donut_base` and `chocolate_donut_base` now use a `vegetable_oil_bottle`.
* `graham_cracker` and `chocolate_graham_cracker` cooking recipes now yields 8.
* `ground_beef` now cuts from `beef_cuts` rather than `minced_beef`.
* `heavy_cream` no longer requires heat and produces skim milk.
* `ice_cream_stick` now yields 2 per bowl instead of 3.
* `kelp_soup` now uses 250mb water instead of 1000mb.
* `milk_powder` is now made with skim milk and heated compacting.
* `paprika` now comes from a pepper slices rather than whole peppers.
* `pasta`, `macaroni`, `marshmallow`, `magma_cream_marshmallow`, `gelatin` and `boiled_egg` cooking recipes now use a water bottle.
* `raw_*_pizza` and `raw_*_calzone` now use raw toppings.
* `raw_cinnamon_sweet_roll_base` now uses butter.
* `shakshuka` now uses 1 egg down from 2.
* `yogurt` now uses 4:1 milk to vinegar consistently.

## New Recipes

Added new recipes for existing chains:

* `*_batter`
* `*_bowl_cheese`
* `*_chips`
* `*_chocolate_chips`
* `*_cream_frosting`
* `*_custard`
* `*_graham_cracker`
* `*_ice_cream`
* `*_milkshake`
* `*_pie_filling`
* `*_pudding`
* `cheesecake_filling`
* `condensed_milk`
* `cream_cheese`
* `diced_*`
* `ground_*`
* `pumpernickel_dough`
* `shredded_*`
* `sour_cream`
* `taco_sauce`
* `vinegar`
* `yogurt`
* `donut_base`
* `chocolate_donut_base`
* `fried_pita_bread`
* `potato_chips`
* `onion_rings`
* `tater_tots`
* `chicken_patty`
* `fish_sticks`
* `mozzarella_sticks`

## Cross-Mod Recipe Compatibility

Create, Cultural Creators, Cultural Delights, Delightful Creators and Farmer's Delight recipes are now changed to match this mod.

* All recipes now use tags and carry load conditions.
* Fix `hot_cocoa` and `cake` recipes using Fabric fluid amounts and other fluid duplication.
* Fruits Delight and My Nether's Delight popsicles now compact in a Create basin.
* Fruits Delight, Hearth & Harvest and Veggies Delight juices now press in Expanded Delight's juicer and can be mixed by hand.
* Recipes calling for an apple, carrot, potato, beetroot, tomato, onion, mushroom or fungus now also take this mod's sliced, diced and shredded forms.
* Recipes calling for sugar now take `c:sugar`.
* Removed recipes that skip a step this mod's chains require.
  * `cookie`, `pie_crust` and `wheat_dough` no longer come from raw wheat.
  * `hamburger`, `sweet_berry_cheesecake`, `chocolate_pie` and `pasta_with_mutton_chop` now go through their assembly.
* Rice dishes now take `c:cooked_rice`.
* `apple_pie` no longer uses flour, and Farmer's Delight's no longer takes three raw wheat on top of its pie crust.
* `beef_patty` and `minced_beef` now come from compacting `beef_meatball` and `raw_beef_meatball`.
* `blueberry_muffin` and `cranberry_muffin` now bake from `muffin_batter`.
* `bread` now bakes from any wheat dough.
* `cookie`, `honey_cookie` and `sweet_berry_cookie` compacting recipes now require heat and use `c:sweet_dough`.
* `frying_oil` now comes from `vegetable_oil`.
* `glow_berry_custard` now requires heat and uses `c:egg_yolk`.
* `hot_cocoa`, `apple_cider` and `melon_juice` now bottle from a bucket.
* `pie_crust` now bakes from `raw_pie_crust`.
