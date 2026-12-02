# Create Food — New Item Guide

> **Toolkit note:** The toolkit is designed to be used alongside this guide. Steps 1–6 inform the choices you make in the Item tab. Steps 7–8 inform recipe creation in the Recipes tab. The toolkit generates Java registration lines, lang entries and recipe JSONs. Item tags, item models, blockstates, loot tables, fluid tags and fluid block models are covered by datagen — run datagen after adding your registration lines and they are produced automatically. You provide the texture PNGs, and the block models of any food or display block (cakes, pies, pizzas and their slices are hand-authored under `common/src/main/resources/assets/createfood/models/block/`).

---

## Adding a New Item — Step-by-Step

### Step 1 — Determine the Tier

Use the nutrition tier tables in Design §1. Ask:

- How many ingredients does this item have?
- What is its physical form (snack, meal, drink)?
- Is it a standalone dish or a component/topping?

Start at the tier that matches its form, then adjust for ingredient count using the complexity rules in Design §3.

The value you pick is a starting point. `cfood.py balance` prices every food from its family, ingredients and recipe graph (Design §3) and rewrites nutrition and saturation in place on `--apply`; a hand-chosen value survives only if it is pinned in `overrides.json` with a reason.

> **Toolkit:** The tier and its label update automatically as you set nutrition.

### Step 2 — Determine the Saturation Profile

| Purpose | Saturation range |
|---------|-----------------|
| Quick energy (candy, chocolate) | 0.2 – 0.4 |
| Balanced (most meals) | 0.5 – 0.9 |
| Filling (soups, butter-heavy, hot drinks) | 1.0+ |

At Tier 4–5, saturation converges toward 0.6–0.9 regardless of ingredient richness.

### Step 3 — Select the Item Class

Refer to Design §2.

- Bottle form? → `bottle()` helper, stack 16, return glass bottle (`ingredientBottle()` if it is not food)
- Bowl or plate? → `bowlFood()`, stack 16, eaten into a bowl (`bowlFoodCr()` to also return the bowl when crafted)
- Assembled food (sandwich, bun, wrap)? → `food()`, or `fastFood()` for a snack
- On a stick? → `stickFood()` / `stickFoodCr()`, always fast, return a stick
- Piping bag? → `pipingBag()`, stack 2, return piping bag

> **Toolkit:** Item Type, Stack Size, Converts To, and Remainder are in the Registration section. For fluids with bottle items, enable "Has bottle item" — bottle properties have their own Properties section. The toolkit outputs the correct helper method call (e.g. `bottle("id", 5, 0.8f, tips(...))`) for `ItemRegistry.java`.

### Step 4 — Assign Effects

Consult Design §4. Effects are computed, not chosen: `cfood.py balance apply effects` rewrites every `fx(...)` list from the item's tier and ingredients, so what you enter here is a placeholder until that runs.

- Base effect → Nourishment on every family that declares one, its duration set by tier (Comfort is no longer used)
- Bowls and plates from tier 3 → Satiation as well
- Ingredient effects → assigned per ingredient (kelp → Water Breathing, honey → Regeneration, and so on — see Design §4 and `documentation/wiki/FoodEffectsGuide.md`)
- Past the tier's cap → chance-gated rather than dropped; pass a chance float (0.0–1.0) as the 4th argument to `fx()`, shown as a percentage in the tooltip

To keep a hand-set effect, pin it in `overrides.json` with a reason.

> **Toolkit:** Effects section in the Item tab. Add any number of effects (a warning appears at 3+). For blocks, effects are on the slice item (Slice Properties/Slice Effects sections). The toolkit generates `fx(EFFECT, duration)` calls in the helper output.

### Step 5 — Decide on `.fast()`

Consult Design §5. Add `.fast()` for: snack-sized items, single bites, candy/chocolate/bread-slice form. Do not add for meals, bowls, plates, or hot drinks.

> **Toolkit:** "Has fast property" toggle in the Properties section. Maps to the `fastFood()` helper.

### Step 6 — Verify Against Comparable Items

Find 2–3 items already in the mod with the same complexity, form, and tier. Adjust if deviation is >±1 nutrition or >±0.2 saturation without a documented reason.

**Quick reference — comparable items by category:**

| New item type | Compare against |
|---------------|----------------|
| Bottle drink | Custard bottles, milkshakes |
| Bowl meal | Scrambled eggs plate, mashed potatoes bowl |
| Assembled sandwich/bun | Existing burger/taco family at same meat tier |
| Sweet roll / pastry | Butterscotch/toffee/caramel variants |
| Cake slice | Cream cake slices, cheesecake slices |

### Step 7 — Map the Production Chain

Consult Design §7. Work backwards from the finished item to raw ingredients and identify every stage.

**Recipe type decision tree:**

| Question | Recipe Type |
|----------|-------------|
| Solid pressed into chips, crumbs, diced, or ground meat? | Pressing |
| Solid ground into powder or crumbs? | Milling |
| Multiple ingredients blended (cold) into batter, dough, or fluid? | Mixing |
| Multiple ingredients blended with heat? | Mixing (heated) |
| Single raw item cooked with heat alone? | Smelting / Smoking / Campfire |
| Multiple ingredients cooked together? | Cooking Pot |
| Pressed or compacted with heat (cookies, meatballs, taco shell, pita)? | Compacting (heated) |
| Fluid or loose ingredient pressed into solid candy, bar, or raw shape? | Compacting (unheated) |
| Item-to-item addition, building up toppings or closing a sandwich? | Deploying |
| Fluid loaded into a container? | Filling |
| Block-form food portioned into slices? | Cutting |
| Simple dry combination with no processing? | Crafting |

An `_alt` recipe may change the route but never replace an intermediate with its own ingredients — see Design §7 "Alternate recipes".

> **Toolkit:** All recipe types are available in the Recipes tab. Select the recipe type and fill in the inputs. For Create recipes, the fluid input/output toggle and the `fluidEntry|mB` input type are available. Block slice cutting recipes and bottle filling/emptying recipes are auto-generated — they appear in the Recipes tab Files panel automatically.

### Step 8 — Assign the ID, Display Name, and Tags

Consult Design §8.

**ID:** `snake_case` · base → primary flavour → toppings → container suffix. Raw prefix for uncooked forms.

**Display name:** Keep generic. Check the lang file for established patterns in the item's category.

**`berry` vs `sweet_berry`:** Use `berry` in ID, "Sweet Berry" in display name.

**Tags:** The item's own `c:<id>` tag is generated by datagen — run datagen after adding your registration lines. If the item belongs to a grouping or uses a new ingredient concept, add it to the relevant collection or `_ingredient` tag by hand in `ItemTagProvider`, then rerun datagen.

> **Toolkit:** Once you fill in the Item tab, files are generated and listed in the Files panel. The Files panel shows Java registration lines, lang entries and recipe JSONs; tags, item models, blockstates and loot tables are omitted because datagen covers them. Download the zip from the Export tab. The Checklist section lists the texture PNGs you need to create and the Java file edits needed; block models for a new food block are still yours to author.

### Registration reference

**Item table.** `registry/ItemRegistry.java` only calls `init()` on its parts: `ItemRegistryRemainders`
first, then `ItemRegistryA` … `ItemRegistryY`. The table is split by the first letter of each constant
because one class's `<clinit>` cannot hold all of it under the JVM's 64 KB method cap. A new entry goes at
its alphabetical position in the part for its letter; a new crafting-remainder base goes in
`ItemRegistryRemainders`. Every field is an `ItemEntry`:

```java
public static final ItemEntry MY_SANDWICH =
    food("my_sandwich", 8, 0.7f, tips(null, "beef_ingredient", "lettuce_ingredient"));

public static final ItemEntry MY_STEW =
    bowlFood("my_stew", 12, 0.9f,
        tips("peanut_butter", "beef_ingredient"),
        fx(NOURISHMENT, 3600));
```

**Helpers** — `public static` on `registry/type/ItemEntry`:

| Helper | Signature | Item |
|---|---|---|
| `food` / `fastFood` | `(id, nut, sat, [tip], fx...)` | stack 64; `fastFood` eats fast |
| `bowlFood` / `bowlFoodCr` | `(id, nut, sat, [tip], fx...)` | stack 16, eaten into a bowl; `Cr` also returns the bowl when crafted |
| `stickFood` / `stickFoodCr` | `(id, nut, sat, [tip], fx...)` | fast, eaten into a stick; `Cr` also returns the stick when crafted |
| `bottle` | `(id, nut, sat, [tip], fx...)` | `EffectDrink`, stack 16, glass bottle on eating and crafting |
| `plain` | `(id, [tip])` | stack 64 |
| `plainCr` | `(id, remainderId, [tip])` | stack 64, craft remainder by item id |
| `ingredientBottle` | `(id)` | `EffectDrink` without food, stack 16, glass bottle craft remainder |
| `ingredientBowl` | `(id)` | stack 16, bowl craft remainder |
| `pipingBag` | `(id, [tip])` | stack 2, piping bag craft remainder |
| `tool` | `(id, durability)` | damageable; only the rolling pin |

`tips(compat, keys...)` (`util/Tooltips`) takes short keys and prefixes them itself — `tooltip.compat.`
for the compat key (`null` for none), `tooltip.createfood.` for each ingredient key. `fx` is defined on the
package-private `ItemRegistryBase` that every part extends, in three shapes — `(effect, duration)`,
`(effect, duration, amplifier)` and `(effect, duration, amplifier, chance)` — each for both an
`EffectCategories` chain and a vanilla `Holder<MobEffect>` such as `MobEffects.LUCK`.

**Datagen.** The providers are in `neoforge/src/main/java/dev/averageanime/neoforge/datagen/provider/`,
registered by `DataGeneratorRegistration`, and write to `common/src/generated/resources`, which both loaders
read as a resource directory. Adding to `ItemRegistry`, `BlockRegistry` or `FluidRegistry` is picked up on
the next run with no change to the providers.

| Provider | Writes |
|---|---|
| `ItemTagProvider` | `data/c/tags/item/<id>.json` — one single-entry tag per item, block item and fluid bucket, so recipes can name `c:<id>` and other mods can substitute — plus every collection and `_ingredient` tag, which are declared by hand in its code |
| `FluidTagProvider` | `data/c/tags/fluid/<id>.json`, holding the source and flowing fluid |
| `ItemModelProvider` | `item/generated` models for every item and block item; the 16 gelatin dessert blocks in `BLOCK_MODEL_ITEMS` parent their block model instead, and display block items parent their display model |
| `BlockStateProvider` | blockstates for display blocks and food blocks: cakes `bites=0..6` → `block/{id}` + `{id}_slice1..6`; pies and pizzas `bites=0..3` → `{id}_slice1..3`; waffles → shared `{prefix}mini_waffle1..3`; raw pies by `facing`; candle cakes; fluid blocks → `block/{fluid}_block` |
| `BlockModelProvider` | fluid block models (textured `createfood:fluid/{id}_flow`), the raw pizza plate stages, and a handful of display models that share a parent |
| `BlockLootSubProvider` (via vanilla `LootTableProvider`) | cakes (7 slices) and pies/pizzas (4): the whole block at `bites=0` without a knife (`c:tools/knife`), `max − bites` slices with one, and one slice from the last bite; filled plates and bowls drop themselves when full, otherwise the servings plus a bowl; empty plates and bowls drop their bowls, an empty bottle its glass bottle, and everything else drops itself |
| `RecipeGenerator` | `data/createfood/recipe/crafting/shaped/` — a shaped twin of every two-ingredient shapeless `*_from_crafting` recipe, keeping its `compat/<mod>/` segment |

Not generated: texture PNGs, lang entries, hand-written recipes, `DisplayRegistry` patterns, and the
block models of cakes, pies, pizzas, their slices and their display plates, which are hand-authored under
`common/src/main/resources/assets/createfood/models/block/` (a full cake parents `cream_cake_base`, for
example).
