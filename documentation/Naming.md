# Naming & Package Conventions

This project underwent a naming/organization pass across `common`, `fabric`, and `neoforge`. These
conventions are the settled result — follow them for new code so the drift doesn't restart.

## Suffix vocabulary

- **`*Events`** — a loader-side class that only wires a platform event (Fabric callback / NeoForge
  `@SubscribeEvent`) to logic that already lives in `common`. It contains no logic of its own.
  Example: `PlateSliceEvents` (fabric/neoforge) delegates to `common`'s `PlateSliceInteraction`.
- **`*Interaction`** — common-side static logic for a block/item interaction (right-click, placement,
  slicing, etc.), shared by both loaders. Example: `PlateSliceInteraction`, `BowlPlacementInteraction`,
  `BowlDippingInteraction`, `PumpkinPieInteraction`, `FoodEatInteraction`, and the `item/interaction/` classes
  (`CampfireCookingInteraction`, `ClothFilterInteraction`, `HandcraftInteraction`).
- **`*Registry`** (common only) — defines registration *data* (what to register), consumed by both loaders.
  Example: `ItemRegistry`, `BlockRegistry`, `FluidRegistry`, `DisplayRegistry`.
- **`*Registration`** (loader only) — *performs* registration against the loader's platform API, consuming
  the common `*Registry` data. Example: `BlockRegistration`, `ItemRegistration`, `ConfigRegistration`.
  This is the loader-side counterpart to common's `*Registry` — the split is: common defines, loaders
  register.
- **`*Patcher`** — mutates existing (often foreign-mod) data based on config. Example: `FoodPatcher`,
  `ForeignFoodPatcher`, `RemainderPatcher`.
- **`Empty*`** prefix — an unoccupied placeholder block a player interacts with to place something onto it.
  Example: `EmptyPlateBlock`, `EmptySmallPlateBlock`, `EmptyBowlBlock`, `EmptyLargeBowlBlock`,
  `EmptyBottleBlock`. A block without the `Empty` prefix in the same family holds something.
- **`ContainerFoodBlock`** vs **`DisplayFoodBlock`** — the two abstract bases under `block/type/display/`,
  both extending `FoodBlock`. `ContainerFoodBlock` reverts to an injected base block when its last serving
  is removed by hand (`PlateBlock`, `BowlBlock`, `SmallPlateBlock`). `DisplayFoodBlock` vanishes instead
  (`PlateFoodBlock`, `BowlFoodBlock`, `LargeBowlFoodBlock`, `BottleFoodBlock`). When adding a new
  food-display block, pick whichever of the two matches the removal behavior — don't reimplement
  `handleLastItemRemoved`. Behaviour on the last serving being *eaten* is a separate hook:
  `BottleFoodBlock` vanishes when its drink is taken by hand, but overrides `handleLastItemEaten` to leave
  an `EmptyBottleBlock` in the drink's glass shape.
- **`Generic*`** prefix — reserved for the item-agnostic display variants (`GenericDisplayPlateBlock`,
  `GenericDisplayBowlBlock`, etc.) that hold an arbitrary player-chosen item, to keep them unambiguous
  against the food-specific display blocks in the same package.

## Package layout

- **Records that represent a data spec belong in a `type/` sub-package**, not flat in their parent package.
  Established in `registry/type/` (`BlockEntry`, `ItemEntry`, `EffectEntry`) and `config/type/`
  (`ItemEffectOverride`, `ItemNutritionOverride`). `FluidEntry` and `DisplayEntry`
  live in the shared library (`lib.fluid`, `lib.registry`). Keep this rule when adding new registry or
  config records.
- **Mixins are always named `<Target>Mixin`** (e.g. `CampfireBlockEntityMixin`), never left bare and never
  shadowing the vanilla class name. Use `<Target><Method>Mixin` only when two mixins target the same class
  and need disambiguating. Accessor mixins follow the same rule: `<Target>AccessorMixin` (e.g. `ItemAccessorMixin`).
- **fabric and neoforge mirror common's package layout** for anything that exists in both — same relative
  path under `block/type/...`, `menu/type/...`, etc. A loader diverging from common's layout is a bug, not
  a style choice.
- **Loader classes that only delegate to common logic must not share the common class's simple name.**
  If they do, every call site is forced into a fully-qualified reference because the import collides with
  the class being defined. Name the loader class for what it actually is (`*Events`, `*Registration`)
  instead.
- **A loader subclass of a common class takes the loader's name as a prefix**: `FabricClothSackBlockEntity`
  and `NeoForgeClothSackBlockEntity` extend common's `ClothSackBlockEntity`, as `FabricPlatform` and
  `NeoForgePlatform` implement `Platform`. The same goes for the items, the menus and `NeoForgeEffectFood`.
  If the subclass would only pass its registered type to a concrete common constructor, don't write it:
  register the common class directly, as `GenericDisplayBlockEntity` and `LargeBowlBlockEntity` are.
- **Blind find-and-replace renames are not safe near vendor library types.** `ModConfig` collided with both
  `porting_lib.config.ModConfigSpec` (fabric) and `net.neoforged.neoforge.common.ModConfigSpec` (neoforge)
  during this pass — a plain string rename of `ModConfig` → `ConfigRegistration` silently mangled the vendor
  type into `ConfigRegistrationSpec` in both files, and only surfaced as a compile error. Before a blind
  rename of a common word (`Config`, `Registry`, `Block`, `Item`, ...), grep the target files first for
  fully-qualified vendor/vanilla usages that contain the token as a substring. The same hazard applies to
  prose and paths: a blind rename once left `fluidBlock` / `fluidEntry` through the documentation where "fluid" was meant,
  including paths such as `data/c/tags/fluid/` and the key `tab.createfood.fluid`.

## Known exceptions

Classes that predate or sit outside these conventions. They are recorded here so the rules above stay
true; rename one only as its own change, never as a side effect.

- **`BasinFluidInteraction`** (neoforge, `compat/create/`) is a loader-side `*Interaction`: it is built on
  NeoForge's fluid capabilities (`IFluidHandler`), and Create exists only on NeoForge.
- **`FanProcessingRemainderMixin`** is named for what it does because it has two targets
  (`AllFanProcessingTypes$SmokingType` and `$BlastingType`), so no single `<Target>Mixin` name fits.
