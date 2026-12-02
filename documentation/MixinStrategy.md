# Create Food — Mixin Strategy & Compatibility Reference

How and when this mod uses mixins to enhance or extend features, and how each candidate enhancement stays minimally invasive and conflict-free across a wide range of mods.

> **Scope:** Minecraft 1.21.1, Mojmap/Parchment mappings, Mixin 0.8.5 + MixinExtras 0.4.1 (compile-only in common; both loader runtimes bundle 0.5.x, so 0.4.x features like `@WrapMethod` are runtime-safe). Core constraint: prefer loader APIs over bytecode injection, and when injection is unavoidable, use only additive, chain-safe patterns. Note that 1.21.1 predates the 1.21.2 `Consumable` component rework — nothing here references `Consumable`/`ConsumableListener`; food behavior on this version lives in `DataComponents.FOOD` (`FoodProperties`) and the `Item.craftingRemainingItem` field.

---

## Table of Contents

1. [Mixin Policy](#1-mixin-policy)
2. [Current-State Audit](#2-current-state-audit)
3. [Area A — Remainder Coverage](#3-area-a--remainder-coverage)
4. [Area B — Consumption Hooks & Foreign-Food Overrides](#4-area-b--consumption-hooks--foreign-food-overrides)
5. [Area C — Display Block Interactions](#5-area-c--display-block-interactions)
6. [Area D — Client Rendering](#6-area-d--client-rendering)
7. [Prioritized Recommendations](#7-prioritized-recommendations)
8. [Appendix — 1.21.1 Target Signature Reference](#8-appendix--1211-target-signature-reference)

---

## 1. Mixin Policy

Rules for every current and future mixin in this repository:

1. **Events first.** Never mixin where a loader event or extension interface covers the need. NeoForge ships no NeoForge-specific mixins for vanilla gaps (`ProjectileImpactEvent` and `IClientFluidTypeExtensions` cover what it needs) — keep it that way. Beyond the shared common configs, which both loaders load, its only mixins are the cross-mod exceptions to rule 5. Mixins are a Fabric fallback and, rarely, a shared-in-common necessity when *neither* loader has an API.
2. **Additive injectors only.** `@Inject` at `HEAD`/`RETURN` by default. When a value must change, use MixinExtras (`@ModifyVariable`, `@ModifyExpressionValue`, `@ModifyReturnValue`, `@WrapOperation`, `@WrapMethod`) — these chain with other mods' handlers instead of fighting them. **Never `@Redirect` or `@Overwrite`**; both are non-chainable and are the leading cause of inter-mod crashes.
3. **Cancellation is exceptional.** `cancellable = true` only when the feature is impossible otherwise, and always behind a config/condition check so vanilla flow is untouched by default.
4. **Failure posture matches criticality.** Cosmetic mixins set `require = 0` (log-and-continue if another mod changed the target); gameplay mixins keep the config default `defaultRequire = 1` (fail loudly).
5. **Vanilla targets only.** No mixins into other mods' classes, into interfaces, or into anonymous/synthetic inner classes (fragile names, remap hazards). The documented exceptions (Create and Farmer's Delight, NeoForge only, string-targeted or `remap = false`, plugin-gated) are listed under [Rule-5 exceptions](#rule-5-exceptions--mixing-into-other-mods).
6. **Conventions.** Handler methods carry the `createfood$` prefix here and `aalib$` in aa-modlib's mixins; client-only mixins go in the `client` array of the mixin config; every mixin added to the project gets an entry in this document.

Where mixins live:

| Config | Package | Use for |
|---|---|---|
| `common/src/main/resources/createfood.mixins.json` | `dev.averageanime.mixin` | Hooks needed identically on both loaders (no event on either) |
| `fabric/src/main/resources/createfood.fabric.mixins.json` | `dev.averageanime.fabric.mixin` | Fabric-only gaps where NeoForge has an event |
| `common/src/main/resources/createfood.lib.common.mixins.json` | `${shared_relocate_root}.mixin.recipe` (aa-modlib) | Library mixins needed on both loaders (`RecipePrepareAdaptMixin`) |
| `fabric/src/main/resources/createfood.lib.mixins.json` | `${shared_relocate_root}.mixin` (aa-modlib) | Fabric library client mixins (`FogRendererMixin`, `ScreenEffectRendererMixin`) |
| `neoforge/src/main/resources/createfood.create.mixins.json` | `dev.averageanime.neoforge.mixin` | Create cross-mod mixins; dropped when Create is absent (`CreateCompatMixinPlugin`) |
| `neoforge/src/main/resources/createfood.lib.create.mixins.json` | `${shared_relocate_root}.mixin.create` (aa-modlib) | The library's basin mixins; same plugin |
| `neoforge/src/main/resources/createfood.farmersdelight.mixins.json` | `dev.averageanime.neoforge.mixin` | Farmer's Delight cross-mod mixins (client array); dropped when it is absent (`FarmersDelightCompatMixinPlugin`) |

Every config above is already registered in `fabric.mod.json` / `neoforge.mods.toml` — a new mixin in an existing config needs **no build changes**, only a class and a config entry. A new config must be registered in the loader's manifest, and a cross-mod one needs a presence plugin.

---

## 2. Current-State Audit

> **Status:** All seven prioritized recommendations are implemented (see [§7](#7-prioritized-recommendations) for per-item notes). The table below is the post-implementation state.

Mixins in the repository, by config:

| Mixin | Config | Target (Mojmap) | Injection | Risk | Notes |
|---|---|---|---|---|---|
| `ItemAccessorMixin` | common | `Item.craftingRemainingItem` / `Item.components` | `@Accessor` (`@Mutable`) | Very low | Accessor-only — **no method-body injection**. Shared by the A0 remainder applier and the B0 foreign-food applier. |
| `CampfireBlockEntityMixin` | common | `CampfireBlockEntity.cookTick` → `Containers.dropItemStack` | `@WrapOperation` + `@Local` | Medium | Drops the configured remainder alongside a placed campfire's cooked result. Chains with other campfire wrappers; `defaultRequire 1` (fail-loud, gameplay). |
| `AbstractFurnaceBlockEntityMixin` | common | `AbstractFurnaceBlockEntity.serverTick` / `saveAdditional` / `loadAdditional` | `@Inject` HEAD + TAIL on `serverTick`; TAIL on save/load | Medium | Smelting/smoking/blasting remainder, delivered through the **output slot** so a hopper or the player collects it with the result. Detection is signature-independent (captures the input at HEAD, recognizes a completed cook by the slot-0 count drop at TAIL) because **NeoForge patches the private `burn` method's parameter list** — a `@WrapOperation`/`@Local` on `burn` fails to apply on NeoForge. Replaces the retired Fabric `FurnaceResultSlotMixin` and NeoForge `ItemSmeltedEvent` handler. |
| `PotionContentsMixin` | common | `PotionContents.addPotionTooltip(Iterable, Consumer, float, float)` (static overload) | `@WrapMethod`, `require = 0` | Low | Filters `item_overrides` removed/replaced effects out of foreign mods' effect tooltips at generation time — locale-independent, no per-mod code (mods that cache their effect list at construction still render it through this vanilla helper). Scoped by `TooltipContext` (pushed by `ItemStackTooltipMixin`, Jade compat, and the display-block tooltip delegations), so it is a pass-through for stacks without overrides. Skips the wrapped call when filtering empties a non-empty list, suppressing vanilla's gray "No Effects" fallback line. |
| `ItemStackFinishUsingItemMixin` | common | `ItemStack.finishUsingItem` → `Item.finishUsingItem` | `@WrapOperation` | Low | Opens and closes the `EffectContext` around the item's own consumption so `LivingEntityMixin` knows which stack's `item_overrides` apply. Gameplay, `defaultRequire 1`. |
| `LivingEntityMixin` | common | `LivingEntity.addEffect(MobEffectInstance, Entity)` | `@Inject` HEAD (cancellable) + `@ModifyVariable` | Medium | Cancels effects an override removes, swaps in overridden duration/amplifier, and sums durations of equal-amplifier effects while a Create: Food item is being consumed (effect duration stacking). Cancels only when an override says `remove`; gameplay, `defaultRequire 1`. |
| `ItemStackTooltipMixin` | common | `ItemStack.getTooltipLines` → `Item.appendHoverText` | `@WrapOperation`, `require = 0` | Low | Pushes `TooltipContext` for the duration of the item's own tooltip so `PotionContentsMixin` can filter, and appends override-aware effect lines for foreign (non-`EffectFood`) items. Cosmetic. |
| `RecipePrepareAdaptMixin` | common, **from aa-modlib** (`createfood.lib.common.mixins.json`) | `SimpleJsonResourceReloadListener.prepare` | `@Inject` RETURN | Medium | Runs the library's `RecipeAdapter` over the raw recipe JSON before the loader evaluates conditions, copying Create / Farmer's Delight / Ube's Delight recipes onto the `createfood:adapted_*` types when that mod is absent (see Features §9). Gameplay, `defaultRequire 1`; `aalib$` prefix. |
| `ThrownEggMixin` | Fabric | `ThrownEgg.onHit` | `@Inject` HEAD | Low | Egg-impact eggshell parity with NeoForge's `ProjectileImpactEvent`. Config-gated in the common handler. |
| `FogRendererMixin` | Fabric (client), **from aa-modlib** | `FogRenderer.setupColor` / `setupFog` | `@Inject` RETURN, `require = 0` | Low | Custom-fluid fog. `require = 0` (cosmetic). Now reads per-fluid fog distances (D3). |
| `ScreenEffectRendererMixin` | Fabric (client), **from aa-modlib** | `ScreenEffectRenderer.renderScreenEffect` | `@Inject` RETURN, `require = 0` | Low | Submersion overlay for custom fluids (D2). NeoForge gets this via `IClientFluidTypeExtensions.renderOverlay`. |
| `BasinFluidCapacityMixin` | NeoForge, **from aa-modlib** (`createfood.lib.create.mixins.json`) | **Create** `BasinBlockEntity.addBehaviours` → `SmartFluidTankBehaviour.<init>` | Two `@ModifyArg` (`ordinal = 0` input / `ordinal = 1` output, both `index = 2`) | Medium | **Documented exception to rule 5.** Raises the basin's fluid segments from 2 to 4 on *both* sides — inputs so mixing recipes can take more than two distinct fluids, outputs so they can produce more than two. The 1000 mB per-segment capacity is untouched. The ordinal picks the tank: the input is constructed first, the output second. Handlers are `int → int`, so nothing compiles against Create. Config-gated by `compat.create.expanded_basin_fluids`, which the mod installs on the shared `BasinFluidCapacity.gate` at construction; when off both return their argument unchanged and the basin is stock Create. See the rule-5 exception note below. |
| `BasinRecipeFluidLimitMixin` | NeoForge, **from aa-modlib** (`createfood.lib.create.mixins.json`) | **Create** `BasinRecipe.getMaxFluidInputCount` and `.getMaxFluidOutputCount` | `@ModifyReturnValue` ×2 | Low | **Documented exception to rule 5.** Companion to the above — lifts both recipe-side caps to 4. **Required, not cosmetic:** on 1.21.1 `ProcessingRecipe.validate()` returns a problem list wired into the recipe codec via `MapCodec.validate`, so an over-cap recipe fails codec validation rather than merely logging a warning (this differs from 1.20.1, where it was a `logger.warn`; note Create `6.0.4-50` still only logs — the codec wiring was verified on `6.0.11-295`). `MixingRecipe` and `CompactingRecipe` inherit both methods rather than overriding them, so both are covered; `EmptyingRecipe` declares its own `getMaxFluidOutputCount` on a different class and is untouched. Handlers are `int → int`; same config gate. |
| `FanProcessingRemainderMixin` | NeoForge (`createfood.create.mixins.json`) | **Create** `AllFanProcessingTypes$SmokingType` / `$BlastingType` `.process(ItemStack, Level)` | `@ModifyReturnValue`, `require = 0` | Medium | **Documented exception to rule 5** (mixes into a mod, not vanilla). Appends the configured remainder to Create's encased-fan Bulk Smoking/Blasting output. String-targeted (`remap = false`) with a vanilla-only handler, so nothing compiles against Create; gated by `CreateCompatMixinPlugin.shouldApplyMixin` (mod presence via `LoadingModList`, never a class probe — see below) so it is skipped entirely when Create is absent. `require = 0` is a deliberate departure from the gameplay default: a Create refactor silently loses the fan remainder instead of aborting the launch. See the rule-5 exception note below. |
| `CookingPotBlockEntityMixin` | NeoForge client (`createfood.farmersdelight.mixins.json`) | **Farmer's Delight** `CookingPotBlockEntity.animationTick` → `Level.addParticle` | `@WrapWithCondition`, `require = 0` | Low | **Documented exception to rule 5.** Suppresses FD's `BUBBLE_POP` particle (never its steam) when the pot holds no fluid, so bubbles agree with the fluid display; FD's own bubbles are kept when `cooking_pot_display` is off. Targets FD's class directly (`remap = false`), gated by `FarmersDelightCompatMixinPlugin` (a `ModPresenceMixinPlugin`) so it is skipped when FD is absent. Cosmetic, hence `require = 0`. |

**Retired:** `ResultSlotMixin` and `FurnaceResultSlotMixin` (Fabric) and the Fabric `item/remainder/CraftingRemainder` delegation wrapper were deleted — vanilla-native crafting remainders make the crafting-grid injection redundant, and smelting remainders moved to the common `AbstractFurnaceBlockEntityMixin` (which covers hoppers, unlike the old player-take mixin). NeoForge's `ItemCraftedEvent` and `ItemSmeltedEvent` handlers were removed. Apart from the common configs that both loaders load, NeoForge ships **only** the four deliberate cross-mod exceptions below — `FanProcessingRemainderMixin`, `BasinFluidCapacityMixin`, `BasinRecipeFluidLimitMixin` (Create) and `CookingPotBlockEntityMixin` (Farmer's Delight); `onEggImpact` (`neoforge/.../item/remainder/EggRemainderEvents.java`) remains its only remainder *event* handler. The basin pair now lives in the shared `aa-modlib` clone rather than in this repo; see "Shared with aa-modlib" below.

Notes:

- The common mixin config carries seven mixins, loaded by both loaders, each allowed by policy rule 1's "shared-in-common necessity" clause (no event or API on either loader). It gained a `"refmap"` key so the common mixins remap correctly in a production Fabric jar (verified: `createfood.refmap.json` contains intermediary mappings for `ItemAccessorMixin` and `CampfireBlockEntityMixin`).
- The zero-mixin access-widener / access-transformer route ([A0](#a0--vanilla-native-remainder-integration-primary) option b) was not taken; the accessor mixin (option a) needs neither file.

### Rule-5 exceptions — mixing into other mods

Rule 5 forbids mixins into other mods' classes. Four mixins are deliberate exceptions because the target mod exposes **no event or API** for what they need:

- `FanProcessingRemainderMixin` — encased-fan Bulk Smoking/Blasting produces its output purely in code (`AllFanProcessingTypes$SmokingType/$BlastingType.process` → `RecipeApplier.applyRecipeOn(..., false)`), so the `crafting_remainders` feature cannot reach it any other way.
- `BasinFluidCapacityMixin` + `BasinRecipeFluidLimitMixin` — the basin's two fluid slots per side are hardcoded constructor arguments in `BasinBlockEntity.addBehaviours` with no config, API, or datapack hook. Every consumer downstream of it is already arity-agnostic (`BasinRecipe.apply` walks `getTanks()`, `acceptFluidOutputsIntoBasin` fills whatever handler it is given, `CombinedTankWrapper` wraps N handlers, the renderer and mixer iterate the segment array, and JEI's `BasinCategory` lays inputs out in a dynamic 3-wide grid), so raising the two constants is the whole change.
- `CookingPotBlockEntityMixin` — a heated pot's bubbles come from Farmer's Delight's static `CookingPotBlockEntity.animationTick`, with no hook. Once the pot draws its contents (`cooking_pot_display`), bubbles over an empty or solids-only pot would contradict it, so only the bubble particle is gated.

Each is kept as narrow and safe as the policy allows:

- **Additive & chain-safe:** `@ModifyReturnValue` / `@ModifyArg` only, never `@Redirect`/`@Overwrite` — they compose with any other mod touching the same call.
- **No compile coupling:** targets are referenced only as strings (`@Mixin(targets = …, remap = false)`) and every handler signature is a vanilla or primitive type (`List<ItemStack>`/`ItemStack` via `@Local`; `int → int` for the basin pair), so the project never compiles against Create. Confirmed against Create `6.0.11-295` for 1.21.1 by disassembling the published jar rather than by adding a dependency.
- **Absent-Create safe:** `CreateCompatMixinPlugin` (an `IMixinConfigPlugin` named by **both** `createfood.create.mixins.json` and `createfood.lib.create.mixins.json`) returns `false` from `shouldApplyMixin` when Create isn't loaded, so all three are dropped before their targets are ever resolved — no crash, no `require` failure. **Detection must not load a class.** The plugin uses `LoadingModList.get().getModFileById("create")`, *not* `Class.forName`: config plugins run during mixin config **prepare**, and loading any Create class resolves its supertypes with it — probing `BasinBlockEntity` pulls in `SmartBlockEntity` and then vanilla `BlockEntity`, dragging a vanilla class onto the classloader before other mods' configs are prepared. Lithium holds a mixin on `BlockEntity` and aborts the launch with `MixinTargetAlreadyLoadedException` when that happens. This also rules out per-target gating (probing each mixin's own target class), so a Create refactor that moves a target surfaces as a loud `require` failure instead, bounded by the `[6.0.0,6.1.0)` pin in `neoforge.mods.toml`.
- **Config-gated:** the basin pair is behind `compat.create.expanded_basin_fluids` (server spec, default on). Turned off, both handlers return their input unchanged and Create behaves exactly as shipped.
- **NeoForge-only, isolated configs:** Create for Fabric 1.21.1 does not exist and Fabric's mixin compiler can't validate an unresolved target, so these live in the neoforge module under `createfood.create.mixins.json` and `createfood.lib.create.mixins.json`. The Farmer's Delight mixin lives in its own `createfood.farmersdelight.mixins.json` for the same reason, with a plugin of its own. They are the only NeoForge-specific mixins (NeoForge also loads the two shared common configs); they do not touch the "vanilla-only" common/Fabric configs.

### Shared with aa-modlib

The basin pair is not authored in this repo. Both mixins and the `BasinFluidCapacity` holder live in the `aa-modlib` clone at `libs/aa-shared`, because nothing about raising Create's basin is specific to food -- Create: Metalwork needs the same widening for multi-metal alloy recipes, and two hand-maintained copies of an `@ModifyArg` against an obfuscation-sensitive constructor signature is the copy that goes stale.

Consequences worth knowing before editing them:

- **Edit them in `libs/aa-shared/src/neoforge/java/dev/averageanime/lib/mixin/create/`**, not in this repo. The copies under `neoforge/build/generated/shared-src/` are relocated build output.
- **They are relocated**, so their runtime package is `dev.averageanime.createfood.lib.mixin.create`, which is why `createfood.lib.create.mixins.json` needs its own `package` and cannot be merged into `createfood.create.mixins.json` -- a mixin config declares exactly one package, and `FanProcessingRemainderMixin` stays in this mod's own.
- **The config gate is installed, not imported.** A library class must not name a Create: Food type, so the mixins read a `BooleanSupplier` that `CreateFood`'s constructor points at `ConfigValues::isExpandedBasinFluidsEnabled`. Remove that call and the widening silently becomes unconditional rather than failing.
- **Both mods may apply their own relocated copy at once.** That is safe only because each injection is `Math.max(n, INPUT_TANKS)` / `Math.max(n, OUTPUT_TANKS)`; keep it idempotent, never additive.
- **A change there affects Create: Metalwork too.** Build both before considering it done.

Two caveats accepted for the basin pair:

- **Fill height saturates (cosmetic).** Create derives the basin's visible fluid height from a hardcoded "full" constant of `2000` (its stock 2 × 1000 mB input capacity) — in `BasinRenderer.renderFluids` as `Mth.clamp(getTotalFluidUnits(pt) / 2000, 0, 1)` feeding `yMax`, and again in `BasinBlockEntity`'s fluid-particle spawner as the particle surface height. `getTotalFluidUnits` sums **both** tanks, so with 4 input + 4 output segments the basin can hold 8000 mB against a clamp that pegs at 2000 — it renders brim-full and stops responding well before it is full. (This was already true at stock output: 2 + 2 segments reach 4000.) Purely visual — matching, the fluid capability, spout filling and JEI all read real mB amounts. The *width* split needs nothing: each segment already gets `units / totalUnits` of the slab width. Deliberately not fixed. If it is ever picked up, the chain-safe form is a MixinExtras `@ModifyExpressionValue` on the `getTotalFluidUnits` call at **both** sites (they must agree or particles detach from the surface), scaling the returned `float` by `0.25f` at the current 8000 mB capacity — *not* `@ModifyConstant`, which is Redirect-family and would conflict with any other mod touching the same constant (rule 2). The renderer half is client-only and would need a `client` array added to `createfood.lib.create.mixins.json`.
- **Fluid loss on opt-out.** `SmartFluidTankBehaviour.read` skips saved list entries past `tanks.length`, so turning the toggle off — or removing createfood — **silently discards whatever is held in segments 3 and 4** of existing basins, in the output tank as well as the input. Stated in the config tooltip.

---

## 3. Area A — Remainder Coverage

**State before A0** (kept for context; the [§2](#2-current-state-audit) audit is current). Config `crafting_remainders` (`input_item|remainder_item`) was applied by mod code: on Fabric via the two slot mixins, on NeoForge via `PlayerEvent.ItemCraftedEvent` / `ItemSmeltedEvent`, plus `ProjectileImpactEvent` for eggshells (then in `neoforge/.../item/remainder/CraftingRemainder.java`, now `EggRemainderEvents.java`). Remainders were inserted into the **crafting player's inventory**, so player-less paths (crafter block, hoppers, Create's mechanical crafter) were not covered.

### A0 — Vanilla-native remainder integration (Primary)

Make config remainders **be** vanilla remainders: at config load/reload, write the `Item.craftingRemainingItem` field on each configured input item (tracking originals so a reload restores then reapplies). Everything that honors `Recipe.getRemainingItems()` then works with zero further code:

- Crafting table — including vanilla's put-back-into-grid behavior
- **Crafter block** — ejects remainders out the front natively
- Furnace **fuel** slot (lava-bucket-style)
- Modded benches that call the vanilla recipe methods (Create's mechanical crafter, most crafting-grid mods)

Two implementation options:

| Option | Mechanism | Trade-off |
|---|---|---|
| **(a) Common accessor mixin** | `@Mixin(Item.class)` interface with `@Mutable @Accessor("craftingRemainingItem")` setter, in `createfood.mixins.json` | Single shared implementation. Accessor mixins inject **nothing into method bodies** — near-zero conflict surface. Recommended. |
| (b) Zero-mixin | Fabric access widener (`accessible` + `mutable` on the field) + NeoForge access transformer (`public-f`) — both file paths already wired in the build | No mixin at all, but the setter call must live in loader modules (common may not compile against the widened field), duplicating a small amount of code. |

Consequences and caveats to accept:

- **Retire `ResultSlotMixin` (Fabric) and the crafting branch of NeoForge's `ItemCraftedEvent` handler** — keeping either would double-grant remainders. Net result: *fewer* injections than today.
- Behavioral change: crafting remainders return to the grid slot when possible (vanilla behavior) rather than directly to the player inventory. This is the intended outcome — config remainders become indistinguishable from vanilla ones.
- Last-write-wins on items that already have a remainder (e.g., buckets); originals are recorded and restored on reload.
- Remainders now also apply when a configured item is used as furnace fuel — document as a feature.
- NeoForge's stack-sensitive `IItemExtension.getCraftingRemainingItem(ItemStack)` defaults to the vanilla field, so the field write is honored there too.
- Hot config reload works: restore all recorded originals, then apply the new list.

**Risk: very low.** No method-body injection (option a) or none at all (option b); the mutation is data-level, the same mechanism `Item.Properties.craftRemainder()` uses at construction.

### A1 — Egg-impact parity on Fabric (Do it)

`enable_egg_impact_remainder` (`ConfigSchema.java`, server spec, `items.remainders`) was **silently dead on Fabric** — NeoForge handles it via `ProjectileImpactEvent`, but no Fabric handler existed. Fabric has no projectile-impact callback, and pulling a Porting Lib events module for one hook is heavier than ten lines of mixin.

- Target: `ThrownEgg.onHit(HitResult)`, `@Inject` HEAD → `CraftingRemainder.handleEggImpact`, Fabric mixin config.
- **Risk: low.** Few mods touch `ThrownEgg`; the inject is additive. Fixes a real parity bug behind an existing config option.

### A3 — Campfire remainders (Do it, two-part)

Vanilla has no remainder concept for cooked inputs, so this stays a separate path from A0. Both parts reuse the existing `crafting_remainders` list and are config-gated.

1. **Hand-held cooking (zero mixins).** The mod's own `CampfireCookingInteraction` (cook while holding items near a heat source) is pure mod code — grant the remainder in the interaction handler when cooking completes. Zero compat risk.
2. **Placed campfires (common mixin).** Neither loader fires an event when a campfire finishes cooking. Target: the `Containers.dropItemStack` call inside `CampfireBlockEntity.cookTick`, wrapped with MixinExtras `@WrapOperation` — drop the remainder alongside the cooked result, then call the original. The input stack is known inside `cookTick`, so the remainder resolves directly from config with no recipe-type check. **Risk: medium** — cooking-overhaul mods commonly patch campfires; `@WrapOperation` chains cleanly with other wrappers, and the config gate means default behavior is untouched.

---

## 4. Area B — Consumption Hooks & Foreign-Food Overrides

**Goal.** Let the existing config overrides (`items.nutrition_saturation`, `items.effects.item_overrides`, `items.effects.category_overrides`, including per-effect chance) apply to **any mod's food items**, not just this mod's `EffectFood`/`EffectDrink`.

### B0 — Implemented as a component swap at config load (deviation from the design below)

> **Implemented approach.** The default-component-events design below was **not** used. Those events (`DefaultItemComponentEvents.MODIFY` / `ModifyDefaultComponentsEvent`) fire during item registration at game startup, but the override lists live in the **SERVER** config, which does not load until world/server start (Porting Lib loads it at `SERVER_STARTING` from the per-world `<world>/serverconfig/`). The values simply aren't available when the events fire. Instead, foreign-item overrides are applied by swapping `Item.components` through the shared [`ItemAccessorMixin`](#2-current-state-audit) at the server-config `Loading`/`Reloading` hook (with snapshot/restore on `Unloading`), the same mechanism and lifecycle A0 uses for remainders. Consequences:
>
> - **Hot reload now works for foreign items too** — the stated limitation of the events design (startup-only) no longer applies. (Caveat: item stacks capture their component prototype at construction, so a mid-session reload affects stacks created/deserialized afterwards; relogging refreshes an inventory.)
> - Own items are untouched and keep their runtime `EffectFood` path; the foreign path is keyed on **namespaced** ids (`minecraft:apple`), own items on bare paths — no collision.
> - Client tooltip mods (AppleSkin, etc.) still see the overridden values, because the config syncs to the client and fires `Reloading` there, which re-applies the swap.
> - Prereq refactor was done: `EffectFood.applyNutritionOverride`/effect-rebuild logic was extracted into static, item-id-parameterized helpers (`applyNutritionOverride(base, itemId)`, `findOverrideForEffect`, `resolveEffect`, `withEffects`) reused by `ForeignFoodPatcher`. This refactor also fixed a latent saturation-inflation / eat-speed-reset bug in the own-item rebuild path (it went through `FoodProperties.Builder`, which re-multiplies saturation and resets `eatSeconds`; the helpers now construct the record directly).
>
> The patchers live in `common/.../config/` (`FoodPatcher`, `ForeignFoodPatcher`, `RemainderPatcher`); loader listeners are `fabric/.../config/ConfigEvents.java` and the `ModConfigEvent` listeners in the NeoForge `CreateFood` constructor.

The original zero-mixin design (kept for reference):

Both loaders provide a sanctioned API to rewrite the default `DataComponents.FOOD` of *any* registered item at load time:

- **Fabric:** `DefaultItemComponentEvents.MODIFY` (fabric-item-api-v1; present in Fabric API 0.116.11+1.21.1)
- **NeoForge:** `ModifyDefaultComponentsEvent` (mod event bus)

Chance-based effects map directly onto `FoodProperties.Builder.effect(MobEffectInstance, float probability)` — `FoodProperties.PossibleEffect` carries the probability natively, so deferred/chance semantics survive the translation.

**Hybrid design — createfood's own items are untouched:**

- **Own items** keep the existing consumption-time path in `EffectFood.finishUsingItem` (reads config at runtime) → **hot config reload keeps working exactly as today**, zero behavior change.
- **Foreign items** (namespaced ids like `minecraft:apple`, `farmersdelight:apple_pie_slice` in config) are handled by the default-component events. Limitation to document: these apply at startup, so foreign-item overrides need a restart — own-item overrides do not.

Why this beats any mixin: other mods (AppleSkin, tooltip renderers, diet/hunger mods) read the item's food component and automatically see the *overridden* values — no injection ordering, no conflict surface. It also fixes an existing loader asymmetry: NeoForge's `EffectFood` subclass overrides `getFoodProperties(ItemStack, LivingEntity)` (`IItemExtension`) so external systems see overrides, while Fabric has no equivalent today.

Prerequisites (small refactor, documented here for when this is implemented):

1. Extract static variants of `EffectFood.applyNutritionOverride` / `applyEffectOverrides` (currently `protected` instance methods keyed on `this`) so the foreign-item path can reuse the same logic.
2. Make config lookups namespace-aware. `EffectFood` derives its key via `BuiltInRegistries.ITEM.getKey(this).getPath()` — bare path, no namespace — in five places (`EffectFood.java` lines 110/145/168/184/220), and `ConfigLogic` compares with raw string equality. Foreign ids already *parse* (the validators don't restrict the id field) but can never *match*. Convention: bare-path keys remain the format for createfood items (backward compatible); namespaced ids route to the foreign-item path.

### B1 — `Player.eat` runtime hook (Fallback only)

Only if hot-reload of *foreign*-item overrides ever becomes a requirement: MixinExtras `@ModifyVariable` at HEAD with `argsOnly = true` on the `FoodProperties` parameter of `Player.eat(Level, ItemStack, FoodProperties)`. The patched value flows into both `FoodData.eat` and the effect application in `LivingEntity.eat`, and `@ModifyVariable` chains with other mods' modifications.

**Risk: medium.** `Player.eat`/`FoodData` are among the hottest food-mod targets (AppleSkin reads them; Spice of Life-style and diet mods modify them); ordering between multiple modifiers is unspecified. Do not implement while B0 satisfies requirements.

---

## 5. Area C — Display Block Interactions

**Conclusion: no new mixins needed — verified.**

- Food **placement** interception and shift-left-click **eat-from-block** are fully event-based on both loaders: Fabric `UseBlockCallback` + `AttackBlockCallback` (`fabric/.../block/type/misc/FoodPlacementEvents.java`), NeoForge `UseItemOnBlockEvent` + `PlayerInteractEvent.LeftClickBlock` (`neoforge/.../block/type/misc/FoodPlacementEvents.java`). Both delegate eating to common `FoodEatInteraction`.
- `FoodBlock.tryEat` consumes via `finishUsingItem` on a copied stack — block-eating already routes through the normal item pipeline, so every Area B improvement (nutrition/effect/chance overrides, foreign-food support) **propagates to display blocks automatically** with no additional hooks.

Any future display-block feature should extend these existing handlers rather than introduce injection.

---

## 6. Area D — Client Rendering

NeoForge needs nothing here: custom-fluid fog is handled by `IClientFluidTypeExtensions.modifyFogColor` / `modifyFogRender` in aa-modlib's NeoForge `lib/fluid/FluidBlock.java`, reading the same per-fluid `fogStart`/`fogEnd` from `lib/fluid/FluidEntry` as the Fabric mixin. Fabric lacks an equivalent API for fluids that report `FogType.NONE` (all custom fluids in 1.21.1), hence the mixin.

| # | Candidate | Target | Pattern | Risk | Verdict |
|---|---|---|---|---|---|
| D1 | Harden existing fog mixin | `FogRenderer.setupColor` / `setupFog` | Keep `@Inject` RETURN; **add `require = 0`**; keep the `FogType.NONE` guard | Low — Sodium keeps `FogRenderer`; Iris bypasses vanilla fog (graceful no-op) | **Do it** — two-annotation change |
| D2 | Submersion overlay for custom fluids | `ScreenEffectRenderer.renderScreenEffect` | `@Inject` RETURN, draw the fluid's still texture when the camera is inside a mod fluid; Fabric only (NeoForge gets it free via `IClientFluidTypeExtensions.renderOverlay`) | Low — rarely-mixined class | Good next feature |
| D3 | Per-fluid fog density | same injection as D1 | Read per-`FluidEntry` fog start/end instead of the hardcoded `0.5f`/`1.5f`; mirror on NeoForge inside `modifyFogRender` | Low — no new injection point | Nice-to-have |

---

## 7. Prioritized Recommendations

All seven are **implemented** (status noted per item):

1. **A0 — vanilla-native remainder integration.** ✅ Done via the `ItemAccessorMixin` accessor mixin + `RemainderPatcher` at the server-config load/reload hook. Config remainders behave like vanilla ones everywhere (grid put-back, crafter block, furnace fuel, modded benches); retired `ResultSlotMixin`, the Fabric wrapper, and NeoForge's crafting-event branch — net fewer injections.
2. **B0 — foreign-food overrides.** ✅ Done, but as a **component swap at config load** rather than default-component events (see the deviation note in [§4](#b0--implemented-as-a-component-swap-at-config-load-deviation-from-the-design-below)) — the events fire before the SERVER config loads. Own items keep their hot-reloadable runtime path; foreign overrides are now hot-reloadable too.
3. **A1 — Fabric `ThrownEgg` mixin.** ✅ Done. `ThrownEggMixin` @Inject HEAD → common `handleEggImpact`; fixes the parity bug behind `enable_egg_impact_remainder`.
4. **A3 part 1 — hand-held campfire cooking remainders.** ✅ Done in `CampfireCookingInteraction` (pure mod code), gated by the `crafting_remainders` list.
5. **Hardening.** ✅ Done. `require = 0` on `FogRendererMixin`; Fabric `CraftingRemainder` delegation wrapper deleted; common mixin config gained its `refmap` key; the Fabric `"client"` entrypoint (missing, so client rendering never ran) was added.
6. **A3 part 2 — placed-campfire remainder mixin.** ✅ Done. `CampfireBlockEntityMixin` common `@WrapOperation` + `@Local`, gated by the `crafting_remainders` list.
7. **D2 submersion overlay; D3 per-fluid fog parameters.** ✅ Done. `ScreenEffectRendererMixin` (Fabric) + `renderOverlay` (NeoForge) share `FluidOverlayRenderer`; `fogStart`/`fogEnd` threaded through the library's `FluidEntry` into both loaders' fog rendering (defaults unchanged).

---

## 8. Appendix — 1.21.1 Target Signature Reference

Mojmap signatures for every target referenced above (verify against Parchment before implementing):

| Class | Member | Signature |
|---|---|---|
| `net.minecraft.world.inventory.ResultSlot` | `onTake` | `public void onTake(Player player, ItemStack stack)` |
| `net.minecraft.world.inventory.FurnaceResultSlot` | `checkTakeAchievements` | `protected void checkTakeAchievements(ItemStack stack)` |
| `net.minecraft.world.item.Item` | `craftingRemainingItem` | `@Nullable private final Item craftingRemainingItem` (field; set via `Item.Properties.craftRemainder`) |
| `net.minecraft.world.item.crafting.Recipe` | `getRemainingItems` | `default NonNullList<ItemStack> getRemainingItems(T input)` (`T extends RecipeInput`) |
| `net.minecraft.world.entity.projectile.ThrownEgg` | `onHit` | `protected void onHit(HitResult result)` |
| `net.minecraft.world.level.block.CrafterBlock` | `dispenseFrom` | `protected void dispenseFrom(BlockState state, ServerLevel level, BlockPos pos)` |
| `net.minecraft.world.level.block.entity.CampfireBlockEntity` | `cookTick` | `public static void cookTick(Level level, BlockPos pos, BlockState state, CampfireBlockEntity campfire)` — result dropped via `Containers.dropItemStack` |
| `net.minecraft.world.entity.player.Player` | `eat` | `public ItemStack eat(Level level, ItemStack food, FoodProperties foodProperties)` |
| `net.minecraft.world.food.FoodProperties` | — | record with `nutrition`, `saturation`, `canAlwaysEat`, `eatSeconds`, `usingConvertsTo`, `effects` (`PossibleEffect(MobEffectInstance, float probability)`) |
| `net.minecraft.client.renderer.FogRenderer` | `setupColor` | `public static void setupColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount)` |
| `net.minecraft.client.renderer.FogRenderer` | `setupFog` | `public static void setupFog(Camera camera, FogRenderer.FogMode fogMode, float renderDistance, boolean nearFog, float partialTick)` |
| `net.minecraft.client.renderer.ScreenEffectRenderer` | `renderScreenEffect` | `public static void renderScreenEffect(Minecraft minecraft, PoseStack poseStack)` |

Loader APIs referenced:

| Loader | API | Purpose |
|---|---|---|
| Fabric | `net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents.MODIFY` | Rewrite default `DataComponents.FOOD` of any item at load |
| NeoForge | `net.neoforged.neoforge.event.ModifyDefaultComponentsEvent` | Same, mod event bus |
| NeoForge | `IClientFluidTypeExtensions.modifyFogColor` / `modifyFogRender` / `renderOverlay` | Custom fluid fog + submersion overlay without mixins |
| NeoForge | `IItemExtension.getCraftingRemainingItem(ItemStack)` | Stack-sensitive remainder; defaults to the vanilla field, so A0's field write is honored |
