package dev.averageanime.registry;

import dev.averageanime.createfood.lib.effect.EffectChain;
import dev.averageanime.registry.type.EffectEntry;
import dev.averageanime.registry.type.ItemEntry;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Tiers;

import static dev.averageanime.item.effect.EffectCategories.*;
import static dev.averageanime.registry.type.ItemEntry.*;
import static dev.averageanime.util.Tooltips.tips;

/*
 * The item table is split into one part per starting letter because one class's <clinit> cannot hold
 * all of it: the JVM caps a method at 64 KB of bytecode, and the whole table is past that. Letters fit
 * comfortably: C, the largest at ~250 entries, compiles to about 15 KB, under a quarter of the cap.
 *
 * init() calls the parts in alphabetical order, and that call order is the registration order seen by
 * ItemEntry.ALL. A new entry goes at its alphabetical position in the part named by its constant's first
 * letter. A letter with no part yet gets a new ItemRegistry<letter> class and one init() line at its
 * alphabetical position; a letter that outgrows the cap splits into <letter>1, <letter>2 the same way.
 * The one exception is a new crafting-remainder base, which goes in ItemRegistryRemainders -- see there.
 */
public final class ItemRegistry {
    private ItemRegistry() {}

    public static void init() {
        ItemRegistryRemainders.init();
        ItemRegistryA.init();
        ItemRegistryB.init();
        ItemRegistryC.init();
        ItemRegistryD.init();
        ItemRegistryE.init();
        ItemRegistryF.init();
        ItemRegistryG.init();
        ItemRegistryH.init();
        ItemRegistryI.init();
        ItemRegistryJ.init();
        ItemRegistryK.init();
        ItemRegistryL.init();
        ItemRegistryM.init();
        ItemRegistryN.init();
        ItemRegistryO.init();
        ItemRegistryP.init();
        ItemRegistryR.init();
        ItemRegistryS.init();
        ItemRegistryT.init();
        ItemRegistryU.init();
        ItemRegistryV.init();
        ItemRegistryW.init();
        ItemRegistryY.init();
    }
}

/** Holds the fx overloads so every part inherits them; the entry lines call fx(...) unqualified. */
class ItemRegistryBase {
    static EffectEntry fx(EffectChain e, int dur)                           { return EffectEntry.of(e, dur); }
    static EffectEntry fx(EffectChain e, int dur, int amp)                  { return EffectEntry.of(e, dur, amp); }
    static EffectEntry fx(EffectChain e, int dur, int amp, float chance)    { return EffectEntry.of(e, dur, amp, chance); }
    static EffectEntry fx(Holder<MobEffect> e, int dur)                    { return EffectEntry.ofRaw(e, dur); }
    static EffectEntry fx(Holder<MobEffect> e, int dur, int amp)           { return EffectEntry.ofRaw(e, dur, amp); }
    static EffectEntry fx(Holder<MobEffect> e, int dur, int amp, float chance) { return EffectEntry.ofRaw(e, dur, amp, chance); }
}

@SuppressWarnings("unused")
class ItemRegistryRemainders extends ItemRegistryBase {
    static void init() {}

    // These seven head the whole table: plainCr(...) entries further down name them as
    // crafting remainders, so they have to be registered before anything that refers to them.
    public static final ItemEntry PIPING_BAG                          = plain("piping_bag");
    public static final ItemEntry CLOTH_FILTER                        = plain("cloth_filter");
    public static final ItemEntry CLOTH_FILTER_PRESSED_COCOA          = plainCr("cloth_filter_pressed_cocoa", "cloth_filter", tips(null, "pressed_cocoa_ingredient"));
    public static final ItemEntry CLOTH_FILTER_EGG_YOLK               = plainCr("cloth_filter_egg_yolk", "cloth_filter", tips(null, "egg_yolk_ingredient"));
    public static final ItemEntry CLOTH_FILTER_EGG                    = plainCr("cloth_filter_egg", "cloth_filter_egg_yolk", tips(null, "egg_ingredient"));
    public static final ItemEntry CLOTH_FILTER_CACAO_MASS             = plainCr("cloth_filter_cacao_mass", "cloth_filter_pressed_cocoa", tips(null, "cacao_mass_ingredient"));
    public static final ItemEntry EGGSHELL                            = plain("eggshell");
}

@SuppressWarnings("unused")
class ItemRegistryA extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry ALFREDO_SAUCE_BOTTLE                = ingredientBottle("alfredo_sauce_bottle");
    public static final ItemEntry APPLE_CHEESECAKE_SLICE              = food("apple_cheesecake_slice", 3, 0.3f, fx(ANIMAL_CHARM, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(ASTRINGENT, 600, 0, 0.25f));
    public static final ItemEntry APPLE_CREAM_CAKE_SLICE              = food("apple_cream_cake_slice", 2, 0.3f, tips(null, "apple_cream_frosting_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_CREAM_CHOCOLATE               = fastFood("apple_cream_chocolate", 6, 0.6f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_CREAM_CHOCOLATE_CUPCAKE       = fastFood("apple_cream_chocolate_cupcake", 5, 1.2f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_CREAM_CHOCOLATE_DONUT         = food("apple_cream_chocolate_donut", 6, 1.0f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_CREAM_CHOCOLATE_PASTRY        = food("apple_cream_chocolate_pastry", 9, 1.0f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(ANIMAL_CHARM, 900, 0, 0.50f));
    public static final ItemEntry APPLE_CREAM_CHOCOLATE_SWEET_ROLL    = food("apple_cream_chocolate_sweet_roll", 7, 0.8f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(ANIMAL_CHARM, 900, 0, 0.50f));
    public static final ItemEntry APPLE_CREAM_CUPCAKE                 = fastFood("apple_cream_cupcake", 5, 1.2f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_CREAM_DARK_CHOCOLATE          = fastFood("apple_cream_dark_chocolate", 6, 0.8f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f), fx(STIMULATION, 600, 0, 0.25f));
    public static final ItemEntry APPLE_CREAM_DONUT                   = food("apple_cream_donut", 5, 0.8f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_CREAM_FROSTING_BOTTLE         = bottle("apple_cream_frosting_bottle", 4, 0.3f);
    public static final ItemEntry APPLE_CREAM_FROSTING_PIPING_BAG     = pipingBag("apple_cream_frosting_piping_bag", tips(null, "apple_cream_frosting_ingredient"));
    public static final ItemEntry APPLE_CREAM_MINI_WAFFLE             = fastFood("apple_cream_mini_waffle", 5, 1.2f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry APPLE_CREAM_PASTRY                  = food("apple_cream_pastry", 5, 1.0f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_CREAM_SWEET_ROLL              = food("apple_cream_sweet_roll", 6, 0.8f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_CREAM_WHITE_CHOCOLATE         = food("apple_cream_white_chocolate", 6, 0.7f, tips(null, "apple_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f), fx(SWEETENING, 600, 0, 0.25f));
    public static final ItemEntry APPLE_CUSTARD_BOTTLE                = bottle("apple_custard_bottle", 7, 0.9f, fx(NOURISHMENT, 900), fx(ANIMAL_CHARM, 900));
    public static final ItemEntry APPLE_CUSTARD_TART                  = food("apple_custard_tart", 8, 1.0f, tips(null, "apple_custard_ingredient"), fx(NOURISHMENT, 900), fx(ANIMAL_CHARM, 900));
    public static final ItemEntry APPLE_ICE_CREAM_BOWL                = bowlFoodCr("apple_ice_cream_bowl", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_ICE_CREAM_CONE                = fastFood("apple_ice_cream_cone", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_ICE_CREAM_SANDWICH            = food("apple_ice_cream_sandwich", 7, 1.0f, tips(null, "apple_ice_cream_ingredient"), fx(NOURISHMENT, 900), fx(TUNDRA_STRIDER, 900), fx(ANIMAL_CHARM, 900, 0, 0.50f), fx(MobEffects.REGENERATION, 900, 0, 0.35f), fx(SWEET_HEART, 900, 0, 0.25f));
    public static final ItemEntry APPLE_ICE_CREAM_STICK               = stickFoodCr("apple_ice_cream_stick", 2, 1.2f, fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_JAM_BOTTLE                    = bottle("apple_jam_bottle", 3, 1.2f);
    public static final ItemEntry APPLE_JAM_CHOCOLATE_DONUT           = food("apple_jam_chocolate_donut", 5, 1.2f, tips(null, "apple_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_JAM_DONUT                     = food("apple_jam_donut", 4, 0.7f, tips(null, "apple_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_JAM_SANDWICH                  = fastFood("apple_jam_sandwich", 6, 0.8f, tips(null, "apple_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_JAM_TART                      = food("apple_jam_tart", 6, 0.8f, tips(null, "apple_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry APPLE_JUICE_BOTTLE                  = bottle("apple_juice_bottle", 2, 1.2f, fx(ANIMAL_CHARM, 600, 0, 0.50f));
    public static final ItemEntry APPLE_MILKSHAKE_BOTTLE              = bottle("apple_milkshake_bottle", 5, 1.2f, fx(NOURISHMENT, 600), fx(ANIMAL_CHARM, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f));
    public static final ItemEntry APPLE_POPSICLE                      = stickFood("apple_popsicle", 3, 0.5f, fx(ANIMAL_CHARM, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.50f));
    public static final ItemEntry APPLE_SLICE                         = fastFood("apple_slice", 2, 0.4f);
    public static final ItemEntry APPLE_TRIFLE_BOTTLE                 = bottle("apple_trifle_bottle", 8, 1.2f, fx(NOURISHMENT, 900), fx(ANIMAL_CHARM, 900), fx(SUGAR_RUSH, 900, 0, 0.50f), fx(RESTED, 900));
}

@SuppressWarnings("unused")
class ItemRegistryB extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry BACON_BITS                          = food("bacon_bits", 1, 0.3f);
    public static final ItemEntry BACON_CALZONE                       = fastFood("bacon_calzone", 6, 0.6f, tips(null, "cheese_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 600), fx(SATIATED_SHIELD, 600, 0, 0.50f), fx(RAGING, 600, 0, 0.35f), fx(MobEffects.HEALTH_BOOST, 600, 0, 0.25f));
    public static final ItemEntry BACON_PIZZA_SLICE                   = food("bacon_pizza_slice", 6, 0.8f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(RECOVERING, 600, 0, 0.35f), fx(RAGING, 600, 0, 0.25f), fx(SATIATED_SHIELD, 600, 0, 0.20f), fx(MobEffects.HEALTH_BOOST, 600, 0, 0.20f));
    public static final ItemEntry BACON_SANDWICH                      = food("bacon_sandwich", 8, 0.8f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(RAGING, 900));
    public static final ItemEntry BACON_SANDWICH_LETTUCE              = food("bacon_sandwich_lettuce", 9, 0.8f, tips(null, "bacon_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 1200), fx(RAGING, 900), fx(REFRESHING, 900, 0, 0.50f));
    public static final ItemEntry BAGASSE                             = plain("bagasse");
    public static final ItemEntry BAKED_POTATO_BUTTER                 = food("baked_potato_butter", 4, 0.8f, tips(null, "butter_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f), fx(VIGOR, 600, 0, 0.35f));
    public static final ItemEntry BAKED_POTATO_BUTTER_BACON           = food("baked_potato_butter_bacon", 5, 1.0f, tips(null, "butter_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f), fx(VIGOR, 600, 0, 0.35f), fx(RAGING, 600, 0, 0.25f));
    public static final ItemEntry BAKED_POTATO_BUTTER_CHEESE          = food("baked_potato_butter_cheese", 5, 0.9f, tips(null, "butter_ingredient", "cheese_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f), fx(VIGOR, 600, 0, 0.35f), fx(SATIATED_SHIELD, 600, 0, 0.25f));
    public static final ItemEntry BAKED_POTATO_BUTTER_FISH            = food("baked_potato_butter_fish", 5, 0.9f, tips(null, "butter_ingredient", "fish_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.35f), fx(VIGOR, 600, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.20f));
    public static final ItemEntry BAKED_POTATO_BUTTER_FRIED_EGG       = food("baked_potato_butter_fried_egg", 6, 0.8f, tips(null, "butter_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f), fx(VIGOR, 600, 0, 0.35f), fx(BONDING, 600, 0, 0.25f));
    public static final ItemEntry BAKED_POTATO_BUTTER_MUSHROOM        = food("baked_potato_butter_mushroom", 4, 0.9f, tips(null, "butter_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f), fx(FORTUNE, 600, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.25f), fx(VIGOR, 600, 0, 0.20f));
    public static final ItemEntry BAKED_POTATO_BUTTER_SAUSAGE         = food("baked_potato_butter_sausage", 6, 0.9f, tips(null, "butter_ingredient", "sausage_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f), fx(VIGOR, 600, 0, 0.35f), fx(COMBUSTION, 600, 0, 0.25f));
    public static final ItemEntry BAKED_POTATO_BUTTER_SOUR_CREAM      = food("baked_potato_butter_sour_cream", 5, 0.9f, tips(null, "butter_ingredient", "sour_cream_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f), fx(ASTRINGENT, 600, 0, 0.35f), fx(VIGOR, 600, 0, 0.25f));
    public static final ItemEntry BAR_OF_DARK_CHOCOLATE               = food("bar_of_dark_chocolate", 7, 0.3f, fx(NOURISHMENT, 900), fx(STIMULATION, 900));
    public static final ItemEntry BAR_OF_WHITE_CHOCOLATE              = food("bar_of_white_chocolate", 5, 0.4f, fx(NOURISHMENT, 600), fx(SWEETENING, 600, 0, 0.50f));
    public static final ItemEntry BATTER_BOWL                         = ingredientBowl("batter_bowl");
    public static final ItemEntry BEEF_BUN                            = food("beef_bun", 7, 0.6f);
    public static final ItemEntry BEEF_BUN_BACON                      = food("beef_bun_bacon", 9, 0.7f, tips(null, "bacon_ingredient"));
    public static final ItemEntry BEEF_BUN_BACON_LETTUCE              = food("beef_bun_bacon_lettuce", 9, 0.9f, tips(null, "bacon_ingredient", "lettuce_ingredient"));
    public static final ItemEntry BEEF_BUN_BACON_LETTUCE_TOMATO       = food("beef_bun_bacon_lettuce_tomato", 10, 0.7f, tips(null, "bacon_ingredient", "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE                     = food("beef_bun_cheese", 8, 0.9f, tips(null, "cheese_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_BACON               = food("beef_bun_cheese_bacon", 9, 0.9f, tips(null, "cheese_ingredient", "bacon_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_BACON_LETTUCE       = food("beef_bun_cheese_bacon_lettuce", 10, 0.8f, tips(null, "cheese_ingredient", "bacon_ingredient", "lettuce_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_BACON_LETTUCE_TOMATO = food("beef_bun_cheese_bacon_lettuce_tomato", 10, 0.9f, tips(null, "cheese_ingredient", "bacon_ingredient", "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_LETTUCE             = food("beef_bun_cheese_lettuce", 9, 0.8f, tips(null, "cheese_ingredient", "lettuce_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_LETTUCE_TOMATO      = food("beef_bun_cheese_lettuce_tomato", 9, 0.9f, tips(null, "cheese_ingredient", "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_ONION               = food("beef_bun_cheese_onion", 9, 0.8f, tips(null, "cheese_ingredient", "onion_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_ONION_BACON         = food("beef_bun_cheese_onion_bacon", 10, 0.8f, tips(null, "cheese_ingredient", "onion_ingredient", "bacon_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_ONION_BACON_LETTUCE = food("beef_bun_cheese_onion_bacon_lettuce", 10, 0.9f, tips(null, "cheese_ingredient", "onion_ingredient", "bacon_ingredient", "lettuce_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_ONION_LETTUCE       = food("beef_bun_cheese_onion_lettuce", 9, 0.9f, tips(null, "cheese_ingredient", "onion_ingredient", "lettuce_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_ONION_LETTUCE_TOMATO = food("beef_bun_cheese_onion_lettuce_tomato", 10, 0.8f, tips(null, "cheese_ingredient", "onion_ingredient", "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry BEEF_BUN_CHEESE_TOMATO              = food("beef_bun_cheese_tomato", 9, 0.8f, tips(null, "cheese_ingredient", "tomato_ingredient"));
    public static final ItemEntry BEEF_BUN_CRIMSON_FUNGUS             = food("beef_bun_crimson_fungus", 8, 0.6f, tips(null, "crimson_fungus_ingredient"));
    public static final ItemEntry BEEF_BUN_LETTUCE                    = food("beef_bun_lettuce", 8, 0.6f, tips(null, "lettuce_ingredient"));
    public static final ItemEntry BEEF_BUN_LETTUCE_TOMATO             = food("beef_bun_lettuce_tomato", 9, 0.5f, tips(null, "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry BEEF_BUN_ONION                      = food("beef_bun_onion", 8, 0.6f, tips(null, "onion_ingredient"));
    public static final ItemEntry BEEF_BUN_ONION_BACON                = food("beef_bun_onion_bacon", 9, 0.8f, tips(null, "onion_ingredient", "bacon_ingredient"));
    public static final ItemEntry BEEF_BUN_ONION_BACON_LETTUCE        = food("beef_bun_onion_bacon_lettuce", 10, 0.7f, tips(null, "onion_ingredient", "bacon_ingredient", "lettuce_ingredient"));
    public static final ItemEntry BEEF_BUN_ONION_LETTUCE              = food("beef_bun_onion_lettuce", 9, 0.5f, tips(null, "onion_ingredient", "lettuce_ingredient"));
    public static final ItemEntry BEEF_BUN_ONION_LETTUCE_TOMATO       = food("beef_bun_onion_lettuce_tomato", 9, 0.6f, tips(null, "onion_ingredient", "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry BEEF_BUN_TOMATO                     = food("beef_bun_tomato", 8, 0.6f, tips(null, "tomato_ingredient"));
    public static final ItemEntry BEEF_BUN_WARPED_FUNGUS              = food("beef_bun_warped_fungus", 8, 0.6f, tips(null, "warped_fungus_ingredient"));
    public static final ItemEntry BEEF_BURRITO_RICE                   = food("beef_burrito_rice", 11, 0.7f, tips(null, "beef_ingredient", "rice_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(SUSTENANCE, 1200));
    public static final ItemEntry BEEF_CALZONE                        = fastFood("beef_calzone", 6, 0.6f, tips(null, "cheese_ingredient", "beef_ingredient"), fx(NOURISHMENT, 600), fx(SATIATED_SHIELD, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f));
    public static final ItemEntry BEEF_CUTS                           = plain("beef_cuts");
    public static final ItemEntry BEEF_MEATBALL                       = food("beef_meatball", 4, 0.5f);
    public static final ItemEntry BEEF_MEATBALL_SANDWICH              = food("beef_meatball_sandwich", 10, 0.5f, tips(null, "beef_meatballs_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1));
    public static final ItemEntry BEEF_MEATBALL_STICK_1               = stickFood("beef_meatball_stick_1", 5, 0.7f, fx(MobEffects.DAMAGE_BOOST, 600));
    public static final ItemEntry BEEF_MEATBALL_STICK_2               = stickFood("beef_meatball_stick_2", 6, 0.6f, fx(MobEffects.DAMAGE_BOOST, 1200));
    public static final ItemEntry BEEF_MEATBALL_STICK_3               = stickFood("beef_meatball_stick_3", 6, 0.7f, fx(MobEffects.DAMAGE_BOOST, 1800));
    public static final ItemEntry BEEF_PLATE                          = bowlFood("beef_plate", 5, 0.7f, fx(NOURISHMENT, 600), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f));
    public static final ItemEntry BEEF_PLATE_MASHED_POTATOES          = bowlFood("beef_plate_mashed_potatoes", 8, 0.9f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.35f));
    public static final ItemEntry BEEF_PLATE_MASHED_POTATOES_CARROT   = bowlFood("beef_plate_mashed_potatoes_carrot", 9, 0.9f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.25f));
    public static final ItemEntry BEEF_PLATE_MASHED_POTATOES_FRIED_EGG = bowlFood("beef_plate_mashed_potatoes_fried_egg", 10, 0.7f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(BONDING, 1200, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 1200, 1, 0.35f));
    public static final ItemEntry BEEF_PLATE_MASHED_POTATOES_GRAVY    = bowlFood("beef_plate_mashed_potatoes_gravy", 11, 0.6f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 1200, 1, 0.35f));
    public static final ItemEntry BEEF_PLATE_MASHED_POTATOES_GRAVY_CARROT = bowlFood("beef_plate_mashed_potatoes_gravy_carrot", 11, 0.7f, tips(null, "gravy_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(MobEffects.DAMAGE_BOOST, 1200, 1, 0.25f));
    public static final ItemEntry BEEF_PLATE_MASHED_POTATOES_GRAVY_FRIED_EGG = bowlFood("beef_plate_mashed_potatoes_gravy_fried_egg", 11, 0.7f, tips(null, "gravy_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(BONDING, 1200, 0, 0.35f), fx(MobEffects.DAMAGE_BOOST, 1200, 1, 0.25f));
    public static final ItemEntry BEEF_PLATE_MASHED_POTATOES_GRAVY_MUSHROOM = bowlFood("beef_plate_mashed_potatoes_gravy_mushroom", 11, 0.7f, tips(null, "gravy_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(FORTUNE, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f), fx(MobEffects.DAMAGE_BOOST, 1200, 1, 0.20f));
    public static final ItemEntry BEEF_PLATE_MASHED_POTATOES_MUSHROOM = bowlFood("beef_plate_mashed_potatoes_mushroom", 9, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.20f));
    public static final ItemEntry BEEF_PLATE_RICE                     = bowlFood("beef_plate_rice", 8, 0.7f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.50f), fx(SUSTENANCE, 900, 0, 0.35f));
    public static final ItemEntry BEEF_PLATE_RICE_CARROT              = bowlFood("beef_plate_rice_carrot", 9, 0.7f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f));
    public static final ItemEntry BEEF_PLATE_RICE_FRIED_EGG           = bowlFood("beef_plate_rice_fried_egg", 10, 0.6f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(BONDING, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f));
    public static final ItemEntry BEEF_PLATE_RICE_MUSHROOM            = bowlFood("beef_plate_rice_mushroom", 9, 0.7f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.25f), fx(SUSTENANCE, 900, 0, 0.20f));
    public static final ItemEntry BEEF_RICE_BOWL_KELP                 = bowlFood("beef_rice_bowl_kelp", 8, 0.7f, tips(null, "kelp_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.20f));
    public static final ItemEntry BEEF_TACO                           = food("beef_taco", 9, 0.6f, tips(null, "beef_ingredient"), fx(NOURISHMENT, 1200), fx(MobEffects.DAMAGE_BOOST, 900));
    public static final ItemEntry BEEF_TACO_LETTUCE                   = food("beef_taco_lettuce", 10, 0.5f, tips(null, "beef_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REFRESHING, 1200));
    public static final ItemEntry BEEF_TACO_LETTUCE_TACO_SAUCE        = food("beef_taco_lettuce_taco_sauce", 11, 0.6f, tips(null, "beef_ingredient", "lettuce_ingredient", "taco_sauce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REFRESHING, 1200), fx(WARMTH, 1200, 0, 0.50f));
    public static final ItemEntry BEEF_WRAP_LETTUCE_BEETROOT          = food("beef_wrap_lettuce_beetroot", 10, 0.7f, tips(null, "beef_ingredient", "lettuce_ingredient", "beetroot_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REFRESHING, 1200), fx(BALANCED, 1200, 0, 0.50f));
    public static final ItemEntry BERRY_CREAM_CAKE_SLICE              = food("berry_cream_cake_slice", 2, 0.4f, tips(null, "berry_cream_frosting_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_CAKE_SLICE_CHORUS_FRUIT = food("berry_cream_cake_slice_chorus_fruit", 3, 0.5f, tips(null, "berry_cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.25f), fx(MobEffects.JUMP, 600, 0, 0.20f));
    public static final ItemEntry BERRY_CREAM_CAKE_SLICE_GLOW_BERRY   = food("berry_cream_cake_slice_glow_berry", 3, 0.3f, tips(null, "berry_cream_frosting_ingredient", "glow_berry_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f), fx(MobEffects.GLOWING, 600, 0, 0.20f));
    public static final ItemEntry BERRY_CREAM_CAKE_SLICE_SWEET_BERRY  = food("berry_cream_cake_slice_sweet_berry", 2, 0.4f, tips(null, "berry_cream_frosting_ingredient", "berry_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_CHOCOLATE               = fastFood("berry_cream_chocolate", 6, 0.6f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_CHOCOLATE_CUPCAKE       = fastFood("berry_cream_chocolate_cupcake", 5, 1.2f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_CHOCOLATE_DONUT         = food("berry_cream_chocolate_donut", 6, 1.0f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_CHOCOLATE_PASTRY        = food("berry_cream_chocolate_pastry", 9, 1.0f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry BERRY_CREAM_CHOCOLATE_SWEET_ROLL    = food("berry_cream_chocolate_sweet_roll", 7, 0.8f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry BERRY_CREAM_CHOCOLATE_SWEET_ROLL_SWEET_BERRY = food("berry_cream_chocolate_sweet_roll_sweet_berry", 7, 0.8f, tips(null, "berry_cream_frosting_ingredient", "berry_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry BERRY_CREAM_CUPCAKE                 = fastFood("berry_cream_cupcake", 5, 1.2f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_DARK_CHOCOLATE          = fastFood("berry_cream_dark_chocolate", 6, 0.8f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(STIMULATION, 600, 0, 0.25f));
    public static final ItemEntry BERRY_CREAM_DONUT                   = food("berry_cream_donut", 5, 0.8f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_FROSTING_BOTTLE         = bottle("berry_cream_frosting_bottle", 4, 0.4f);
    public static final ItemEntry BERRY_CREAM_FROSTING_PIPING_BAG     = pipingBag("berry_cream_frosting_piping_bag", tips(null, "berry_cream_frosting_ingredient"));
    public static final ItemEntry BERRY_CREAM_MINI_WAFFLE             = fastFood("berry_cream_mini_waffle", 5, 1.2f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry BERRY_CREAM_MINI_WAFFLE_SWEET_BERRY = fastFood("berry_cream_mini_waffle_sweet_berry", 5, 1.2f, tips(null, "berry_cream_frosting_ingredient", "berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry BERRY_CREAM_PASTRY                  = food("berry_cream_pastry", 5, 1.0f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_SWEET_ROLL              = food("berry_cream_sweet_roll", 6, 0.8f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_SWEET_ROLL_SWEET_BERRY  = food("berry_cream_sweet_roll_sweet_berry", 6, 0.6f, tips(null, "berry_cream_frosting_ingredient", "berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_CREAM_WHITE_CHOCOLATE         = fastFood("berry_cream_white_chocolate", 6, 0.7f, tips(null, "berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(SWEETENING, 600, 0, 0.25f));
    public static final ItemEntry BERRY_CUSTARD_BOTTLE                = bottle("berry_custard_bottle", 7, 0.9f, fx(NOURISHMENT, 900), fx(SWEET_HEART, 900));
    public static final ItemEntry BERRY_CUSTARD_TART                  = food("berry_custard_tart", 8, 1.0f, tips(null, "berry_custard_ingredient"), fx(NOURISHMENT, 900), fx(SWEET_HEART, 900));
    public static final ItemEntry BERRY_ICE_CREAM_BOWL                = bowlFoodCr("berry_ice_cream_bowl", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_ICE_CREAM_CONE                = fastFood("berry_ice_cream_cone", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_ICE_CREAM_SANDWICH            = food("berry_ice_cream_sandwich", 7, 1.0f, tips(null, "berry_ice_cream_ingredient"), fx(NOURISHMENT, 900), fx(TUNDRA_STRIDER, 900), fx(SWEET_HEART, 900, 0, 0.50f), fx(MobEffects.REGENERATION, 900, 0, 0.35f));
    public static final ItemEntry BERRY_ICE_CREAM_STICK               = stickFoodCr("berry_ice_cream_stick", 2, 1.2f, fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_JAM_BOTTLE                    = bottle("berry_jam_bottle", 4, 1.2f);
    public static final ItemEntry BERRY_JAM_CHOCOLATE_DONUT           = food("berry_jam_chocolate_donut", 6, 1.2f, tips(null, "berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_JAM_DONUT                     = food("berry_jam_donut", 5, 0.6f, tips(null, "berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_JAM_SANDWICH                  = food("berry_jam_sandwich", 8, 0.6f, tips(null, "berry_jam_ingredient"), fx(NOURISHMENT, 1200), fx(SUGAR_RUSH, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry BERRY_JAM_TART                      = food("berry_jam_tart", 6, 0.9f, tips(null, "berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_JUICE_BOTTLE                  = bottle("berry_juice_bottle", 2, 1.2f, fx(SWEET_HEART, 600, 0, 0.50f));
    public static final ItemEntry BERRY_MILKSHAKE_BOTTLE              = bottle("berry_milkshake_bottle", 5, 1.2f, fx(NOURISHMENT, 600), fx(SWEET_HEART, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f));
    public static final ItemEntry BERRY_MUFFIN                        = food("berry_muffin", 3, 0.8f, tips(null, "berry_ingredient"), fx(SWEET_HEART, 600, 0, 0.50f));
    public static final ItemEntry BERRY_PIE_SLICE                     = food("berry_pie_slice", 3, 0.4f, fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_POPSICLE                      = stickFood("berry_popsicle", 3, 0.5f, fx(SWEET_HEART, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.50f));
    public static final ItemEntry BERRY_SHORTCAKE_SCONE               = food("berry_shortcake_scone", 5, 0.8f, tips(null, "cream_frosting_ingredient", "berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry BERRY_TRIFLE_BOTTLE                 = bottle("berry_trifle_bottle", 8, 1.2f, fx(NOURISHMENT, 900), fx(SWEET_HEART, 900), fx(SUGAR_RUSH, 900, 0, 0.50f), fx(RESTED, 900));
    public static final ItemEntry BISCUIT                             = fastFood("biscuit", 6, 0.6f);
    public static final ItemEntry BLACKSTRAP_MOLASSES_BOTTLE          = bottle("blackstrap_molasses_bottle", 1, 2.5f);
    public static final ItemEntry BLACK_GELATIN_DESSERT_SLICE         = food("black_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry BLUE_GELATIN_DESSERT_SLICE          = food("blue_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry BOILED_EGG                          = plainCr("boiled_egg", "eggshell");
    public static final ItemEntry BOILED_EGG_PEELED                   = fastFood("boiled_egg_peeled", 6, 0.1f);
    public static final ItemEntry BOILED_EGG_PEELED_SALT              = fastFood("boiled_egg_peeled_salt", 6, 0.1f, tips(null, "salt_ingredient"));
    public static final ItemEntry BRAN_FLAKES                         = food("bran_flakes", 2, 0.5f);
    public static final ItemEntry BRAN_FLAKES_BOWL_MILK               = bowlFoodCr("bran_flakes_bowl_milk", 7, 0.9f, tips(null, "bran_flakes_ingredient"), fx(NOURISHMENT, 900));
    public static final ItemEntry BREAD_CARROT                        = food("bread_carrot", 6, 0.5f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f));
    public static final ItemEntry BREAD_CRUMBS                        = plain("bread_crumbs");
    public static final ItemEntry BREAD_FRIED_EGG                     = food("bread_fried_egg", 7, 0.5f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 1200), fx(BONDING, 900));
    public static final ItemEntry BREAD_LETTUCE                       = food("bread_lettuce", 6, 0.5f, tips(null, "lettuce_ingredient"), fx(NOURISHMENT, 600), fx(REFRESHING, 600, 0, 0.50f));
    public static final ItemEntry BREAD_LETTUCE_CARROT                = food("bread_lettuce_carrot", 7, 0.5f, tips(null, "lettuce_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(REFRESHING, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f));
    public static final ItemEntry BREAD_PUDDING_BOWL                  = bowlFoodCr("bread_pudding_bowl", 6, 1.0f, fx(NOURISHMENT, 600));
    public static final ItemEntry BREAD_PUDDING_BOWL_HONEY            = bowlFood("bread_pudding_bowl_honey", 7, 1.0f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.REGENERATION, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry BREAD_SLICE                         = fastFood("bread_slice", 4, 0.5f);
    public static final ItemEntry BREAD_SLICE_APPLE_JAM               = food("bread_slice_apple_jam", 6, 0.5f, tips(null, "apple_jam_ingredient"));
    public static final ItemEntry BREAD_SLICE_BACON                   = food("bread_slice_bacon", 7, 0.6f, tips(null, "bacon_ingredient"));
    public static final ItemEntry BREAD_SLICE_BACON_LETTUCE           = food("bread_slice_bacon_lettuce", 8, 0.7f, tips(null, "bacon_ingredient", "lettuce_ingredient"));
    public static final ItemEntry BREAD_SLICE_BACON_LETTUCE_TOMATO    = food("bread_slice_bacon_lettuce_tomato", 8, 0.7f, tips(null, "bacon_ingredient", "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry BREAD_SLICE_BEETROOT                = food("bread_slice_beetroot", 6, 0.5f, tips(null, "beetroot_ingredient"));
    public static final ItemEntry BREAD_SLICE_BEETROOT_LETTUCE        = food("bread_slice_beetroot_lettuce", 7, 0.5f, tips(null, "beetroot_ingredient", "lettuce_ingredient"));
    public static final ItemEntry BREAD_SLICE_BERRY_JAM               = food("bread_slice_berry_jam", 6, 0.5f, tips(null, "berry_jam_ingredient"));
    public static final ItemEntry BREAD_SLICE_CHEESE                  = food("bread_slice_cheese", 6, 0.8f, tips(null, "cheese_ingredient"));
    public static final ItemEntry BREAD_SLICE_CHORUS_FRUIT_JAM        = food("bread_slice_chorus_fruit_jam", 7, 0.4f, tips(null, "chorus_fruit_jam_ingredient"));
    public static final ItemEntry BREAD_SLICE_GLOW_BERRY_JAM          = food("bread_slice_glow_berry_jam", 6, 0.5f, tips(null, "glow_berry_jam_ingredient"));
    public static final ItemEntry BREAD_SLICE_HONEY                   = food("bread_slice_honey", 5, 0.6f, tips(null, "honey_ingredient"));
    public static final ItemEntry BREAD_SLICE_LETTUCE                 = food("bread_slice_lettuce", 6, 0.4f, tips(null, "lettuce_ingredient"));
    public static final ItemEntry BREAD_SLICE_LETTUCE_TOMATO          = food("bread_slice_lettuce_tomato", 7, 0.4f, tips(null, "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry BREAD_SLICE_MELON_JAM               = food("bread_slice_melon_jam", 6, 0.5f, tips(null, "melon_jam_ingredient"));
    public static final ItemEntry BREAD_SLICE_MUTTON                  = food("bread_slice_mutton", 6, 0.5f, tips(null, "mutton_ingredient"));
    public static final ItemEntry BREAD_SLICE_MUTTON_BEETROOT         = food("bread_slice_mutton_beetroot", 7, 0.5f, tips(null, "mutton_ingredient", "beetroot_ingredient"));
    public static final ItemEntry BREAD_SLICE_SCRAMBLED_EGG           = food("bread_slice_scrambled_egg", 8, 0.7f, tips(null, "scrambled_egg_ingredient"));
    public static final ItemEntry BREAD_SLICE_TOMATO                  = food("bread_slice_tomato", 6, 0.5f, tips(null, "tomato_ingredient"));
    public static final ItemEntry BREAKFAST_BAR                       = food("breakfast_bar", 2, 2.5f);
    public static final ItemEntry BROWN_GELATIN_DESSERT_SLICE         = food("brown_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry BROWN_SUGAR                         = plain("brown_sugar");
    public static final ItemEntry BUN                                 = fastFood("bun", 4, 0.7f);
    public static final ItemEntry BUTTER                              = plain("butter");
    public static final ItemEntry BUTTERMILK_BOTTLE                   = bottle("buttermilk_bottle", 4, 0.5f, fx(NOURISHMENT, 600));
    public static final ItemEntry BUTTERSCOTCH                        = fastFood("butterscotch", 1, 1.0f, fx(CHARISMA, 600, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_APPLE                  = food("butterscotch_apple", 7, 0.8f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 900), fx(CHARISMA, 900), fx(ANIMAL_CHARM, 900, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_APPLE_SLICE            = fastFood("butterscotch_apple_slice", 4, 0.5f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 600), fx(CHARISMA, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry BUTTERSCOTCH_BERRIES                = food("butterscotch_berries", 7, 0.8f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 900), fx(CHARISMA, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_CHIPS                  = plain("butterscotch_chips");
    public static final ItemEntry BUTTERSCOTCH_CHIP_CANNOLI           = food("butterscotch_chip_cannoli", 6, 0.8f, tips(null, "ricotta_ingredient", "butterscotch_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f));
    public static final ItemEntry BUTTERSCOTCH_CHIP_CHOCOLATE_CANNOLI = food("butterscotch_chip_chocolate_cannoli", 7, 0.9f, tips(null, "ricotta_ingredient", "butterscotch_chips_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(CHARISMA, 900, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_CHIP_CHOCOLATE_COOKIE  = food("butterscotch_chip_chocolate_cookie", 3, 0.7f, tips(null, "butterscotch_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f));
    public static final ItemEntry BUTTERSCOTCH_CHIP_CHOCOLATE_MILKSHAKE_BOTTLE = bottle("butterscotch_chip_chocolate_milkshake_bottle", 6, 1.2f, tips(null, "butterscotch_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry BUTTERSCOTCH_CHIP_COOKIE            = food("butterscotch_chip_cookie", 2, 0.6f, tips(null, "butterscotch_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f));
    public static final ItemEntry BUTTERSCOTCH_CHIP_ICE_CREAM_CONE    = fastFood("butterscotch_chip_ice_cream_cone", 3, 1.2f, tips(null, "butterscotch_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f), fx(CHARISMA, 600, 0, 0.25f));
    public static final ItemEntry BUTTERSCOTCH_CHIP_MILKSHAKE_BOTTLE  = bottle("butterscotch_chip_milkshake_bottle", 5, 1.2f, tips(null, "butterscotch_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry BUTTERSCOTCH_CHIP_MINI_WAFFLE       = fastFood("butterscotch_chip_mini_waffle", 3, 1.2f, tips(null, "butterscotch_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f), fx(MobEffects.LUCK, 600, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_CHIP_MUFFIN            = fastFood("butterscotch_chip_muffin", 4, 0.7f, tips(null, "butterscotch_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f));
    public static final ItemEntry BUTTERSCOTCH_CHOCOLATE              = food("butterscotch_chocolate", 6, 0.6f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 600), fx(CHARISMA, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry BUTTERSCOTCH_CHOCOLATE_PASTRY       = food("butterscotch_chocolate_pastry", 9, 1.0f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 900), fx(CHARISMA, 900), fx(SUGAR_RUSH, 900, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_CHOCOLATE_SWEET_ROLL   = food("butterscotch_chocolate_sweet_roll", 6, 0.7f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 600), fx(CHARISMA, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry BUTTERSCOTCH_DARK_CHOCOLATE         = food("butterscotch_dark_chocolate", 7, 0.6f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 900), fx(CHARISMA, 900), fx(STIMULATION, 900, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_FUDGE                  = food("butterscotch_fudge", 3, 0.6f, fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f));
    public static final ItemEntry BUTTERSCOTCH_FUDGE_ICE_CREAM_BOWL   = bowlFood("butterscotch_fudge_ice_cream_bowl", 6, 1.2f, tips(null, "butterscotch_fudge_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry BUTTERSCOTCH_MARSHMALLOW_STICK      = stickFood("butterscotch_marshmallow_stick", 3, 0.4f, tips(null, "butterscotch_ingredient"), fx(CHARISMA, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f));
    public static final ItemEntry BUTTERSCOTCH_PASTRY                 = food("butterscotch_pastry", 2, 0.8f, tips(null, "butterscotch_ingredient"), fx(CHARISMA, 600, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_PRETZEL_STICK          = fastFood("butterscotch_pretzel_stick", 3, 0.5f, tips(null, "butterscotch_ingredient"), fx(CHARISMA, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_SWEET_ROLL             = food("butterscotch_sweet_roll", 5, 0.5f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 600), fx(CHARISMA, 600, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_TOAST                  = food("butterscotch_toast", 5, 0.8f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 600), fx(CHARISMA, 600, 0, 0.50f));
    public static final ItemEntry BUTTERSCOTCH_WHITE_CHOCOLATE        = food("butterscotch_white_chocolate", 6, 0.7f, tips(null, "butterscotch_ingredient"), fx(NOURISHMENT, 600), fx(CHARISMA, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry BUTTER_DOUGH                        = plain("butter_dough");
    public static final ItemEntry BUTTER_DOUGH_SMALL                  = plain("butter_dough_small");
}

@SuppressWarnings("unused")
class ItemRegistryC extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry CACAO_BUTTER                        = plain("cacao_butter");
    public static final ItemEntry CACAO_HUSK                          = plain("cacao_husk");
    public static final ItemEntry CACAO_HUSK_TEA_BOTTLE               = bottle("cacao_husk_tea_bottle", 2, 0.4f, fx(CAFFEINATED, 600, 0, 0.50f));
    public static final ItemEntry CACAO_NIBS                          = plain("cacao_nibs");
    public static final ItemEntry CANE_SYRUP_BOTTLE                   = bottle("cane_syrup_bottle", 1, 2.5f, fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CANNOLI                             = food("cannoli", 5, 0.9f, tips(null, "ricotta_ingredient"), fx(NOURISHMENT, 600));
    public static final ItemEntry CANNOLI_SHELL                       = food("cannoli_shell", 2, 0.7f);
    public static final ItemEntry CARAMEL                             = fastFood("caramel", 1, 1.0f, fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f));
    public static final ItemEntry CARAMEL_APPLE                       = food("caramel_apple", 7, 0.8f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.DAMAGE_BOOST, 900), fx(ANIMAL_CHARM, 900, 0, 0.50f));
    public static final ItemEntry CARAMEL_APPLE_SLICE                 = fastFood("caramel_apple_slice", 4, 0.5f, fx(NOURISHMENT, 600), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry CARAMEL_BERRIES                     = food("caramel_berries", 7, 0.8f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.DAMAGE_BOOST, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry CARAMEL_CHIPS                       = plain("caramel_chips");
    public static final ItemEntry CARAMEL_CHIP_CANNOLI                = food("caramel_chip_cannoli", 6, 0.8f, tips(null, "ricotta_ingredient", "caramel_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f));
    public static final ItemEntry CARAMEL_CHIP_CHOCOLATE_CANNOLI      = food("caramel_chip_chocolate_cannoli", 7, 0.9f, tips(null, "ricotta_ingredient", "caramel_chips_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.50f));
    public static final ItemEntry CARAMEL_CHIP_CHOCOLATE_COOKIE       = food("caramel_chip_chocolate_cookie", 3, 0.7f, tips(null, "caramel_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f));
    public static final ItemEntry CARAMEL_CHIP_CHOCOLATE_MILKSHAKE_BOTTLE = bottle("caramel_chip_chocolate_milkshake_bottle", 6, 1.2f, tips(null, "caramel_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry CARAMEL_CHIP_COOKIE                 = food("caramel_chip_cookie", 2, 0.5f, tips(null, "caramel_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f));
    public static final ItemEntry CARAMEL_CHIP_ICE_CREAM_CONE         = fastFood("caramel_chip_ice_cream_cone", 3, 1.2f, tips(null, "caramel_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.25f));
    public static final ItemEntry CARAMEL_CHIP_MILKSHAKE_BOTTLE       = bottle("caramel_chip_milkshake_bottle", 5, 1.2f, tips(null, "caramel_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry CARAMEL_CHIP_MINI_WAFFLE            = fastFood("caramel_chip_mini_waffle", 3, 1.1f, tips(null, "caramel_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f), fx(MobEffects.LUCK, 600, 0, 0.50f));
    public static final ItemEntry CARAMEL_CHIP_MUFFIN                 = fastFood("caramel_chip_muffin", 3, 0.9f, tips(null, "caramel_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f));
    public static final ItemEntry CARAMEL_CHOCOLATE                   = food("caramel_chocolate", 6, 0.6f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry CARAMEL_CHOCOLATE_PASTRY            = food("caramel_chocolate_pastry", 9, 1.0f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.DAMAGE_BOOST, 900), fx(SUGAR_RUSH, 900, 0, 0.50f));
    public static final ItemEntry CARAMEL_CHOCOLATE_SWEET_ROLL        = food("caramel_chocolate_sweet_roll", 6, 0.7f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry CARAMEL_DARK_CHOCOLATE              = food("caramel_dark_chocolate", 7, 0.6f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.DAMAGE_BOOST, 900), fx(STIMULATION, 900, 0, 0.50f));
    public static final ItemEntry CARAMEL_FUDGE                       = food("caramel_fudge", 4, 0.6f, fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f));
    public static final ItemEntry CARAMEL_FUDGE_ICE_CREAM_BOWL        = bowlFood("caramel_fudge_ice_cream_bowl", 7, 1.2f, tips(null, "caramel_fudge_ingredient"), fx(NOURISHMENT, 900), fx(SATIATION, 900), fx(SUGAR_RUSH, 900, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.35f), fx(TUNDRA_STRIDER, 900, 0, 0.25f));
    public static final ItemEntry CARAMEL_MARSHMALLOW_STICK           = stickFood("caramel_marshmallow_stick", 3, 0.4f, tips(null, "caramel_ingredient"), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f));
    public static final ItemEntry CARAMEL_PASTRY                      = food("caramel_pastry", 2, 0.8f, tips(null, "caramel_ingredient"), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f));
    public static final ItemEntry CARAMEL_PRETZEL_STICK               = fastFood("caramel_pretzel_stick", 3, 0.5f, tips(null, "caramel_ingredient"), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f));
    public static final ItemEntry CARAMEL_SWEET_ROLL                  = food("caramel_sweet_roll", 5, 0.5f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f));
    public static final ItemEntry CARAMEL_TOAST                       = food("caramel_toast", 5, 0.8f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f));
    public static final ItemEntry CARAMEL_WHITE_CHOCOLATE             = food("caramel_white_chocolate", 6, 0.7f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry CHEESEBURGER                        = food("cheeseburger", 11, 0.8f, fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1));
    public static final ItemEntry CHEESEBURGER_BACON                  = food("cheeseburger_bacon", 11, 0.9f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(RAGING, 1200, 0, 0.50f));
    public static final ItemEntry CHEESEBURGER_BACON_LETTUCE          = food("cheeseburger_bacon_lettuce", 12, 0.8f, tips(null, "bacon_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(RAGING, 1200, 0, 0.50f), fx(REFRESHING, 1200, 0, 0.35f));
    public static final ItemEntry CHEESEBURGER_BACON_LETTUCE_TOMATO   = food("cheeseburger_bacon_lettuce_tomato", 12, 0.8f, tips(null, "bacon_ingredient", "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(RAGING, 1200, 0, 0.50f), fx(REFRESHING, 1200, 0, 0.35f), fx(RECOVERING, 1200, 0, 0.25f));
    public static final ItemEntry CHEESEBURGER_LETTUCE                = food("cheeseburger_lettuce", 11, 0.9f, tips(null, "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REFRESHING, 1200, 0, 0.50f));
    public static final ItemEntry CHEESEBURGER_LETTUCE_TOMATO         = food("cheeseburger_lettuce_tomato", 11, 0.9f, tips(null, "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REFRESHING, 1200, 0, 0.50f), fx(RECOVERING, 1200, 0, 0.35f));
    public static final ItemEntry CHEESEBURGER_ONION                  = food("cheeseburger_onion", 11, 0.9f, tips(null, "onion_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REPULSION, 1200, 0, 0.50f));
    public static final ItemEntry CHEESEBURGER_ONION_BACON            = food("cheeseburger_onion_bacon", 12, 0.8f, tips(null, "onion_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REPULSION, 1200, 0, 0.50f), fx(RAGING, 1200, 0, 0.35f));
    public static final ItemEntry CHEESEBURGER_ONION_BACON_LETTUCE    = food("cheeseburger_onion_bacon_lettuce", 12, 0.8f, tips(null, "onion_ingredient", "bacon_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REPULSION, 1200, 0, 0.50f), fx(RAGING, 1200, 0, 0.35f), fx(REFRESHING, 1200, 0, 0.25f));
    public static final ItemEntry CHEESEBURGER_ONION_LETTUCE          = food("cheeseburger_onion_lettuce", 11, 0.9f, tips(null, "onion_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REPULSION, 1200, 0, 0.50f), fx(REFRESHING, 1200, 0, 0.35f));
    public static final ItemEntry CHEESEBURGER_ONION_LETTUCE_TOMATO   = food("cheeseburger_onion_lettuce_tomato", 12, 0.8f, tips(null, "onion_ingredient", "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REPULSION, 1200, 0, 0.50f), fx(REFRESHING, 1200, 0, 0.35f), fx(RECOVERING, 1200, 0, 0.25f));
    public static final ItemEntry CHEESEBURGER_TOMATO                 = food("cheeseburger_tomato", 11, 0.9f, tips(null, "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(RECOVERING, 1200, 0, 0.50f));
    public static final ItemEntry CHEESECAKE_SLICE                    = food("cheesecake_slice", 3, 0.3f, fx(SWEET_HEART, 600, 0, 0.50f), fx(ASTRINGENT, 600, 0, 0.35f));
    public static final ItemEntry CHEESE_BISCUIT                      = food("cheese_biscuit", 11, 0.8f, tips(null, "cheese_ingredient"));
    public static final ItemEntry CHEESE_BISCUIT_SANDWICH             = food("cheese_biscuit_sandwich", 13, 0.6f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATED_SHIELD, 1800));
    public static final ItemEntry CHEESE_CALZONE                      = fastFood("cheese_calzone", 5, 0.5f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 600), fx(SATIATED_SHIELD, 600, 0, 0.50f));
    public static final ItemEntry CHEESE_PIZZA_SLICE                  = food("cheese_pizza_slice", 5, 0.7f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(RECOVERING, 600, 0, 0.35f), fx(SATIATED_SHIELD, 600, 0, 0.25f));
    public static final ItemEntry CHEESE_POTATO_DUMPLINGS             = food("cheese_potato_dumplings", 6, 0.7f, tips(null, "potato_ingredient", "cheese_ingredient", "onion_ingredient"), fx(NOURISHMENT, 600), fx(VIGOR, 600, 0, 0.50f), fx(REPULSION, 600, 0, 0.35f), fx(REFRESHING, 600, 0, 0.25f), fx(SATIATED_SHIELD, 600, 0, 0.20f));
    public static final ItemEntry CHEESE_PRETZEL_STICK                = fastFood("cheese_pretzel_stick", 5, 0.7f, tips(null, "cheese_ingredient"), fx(SATIATED_SHIELD, 600), fx(MobEffects.MOVEMENT_SPEED, 600));
    public static final ItemEntry CHEESE_SANDWICH                     = food("cheese_sandwich", 8, 0.8f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATED_SHIELD, 900));
    public static final ItemEntry CHEESE_SLICE                        = fastFood("cheese_slice", 2, 0.3f);
    public static final ItemEntry CHICKEN_BUN                         = food("chicken_bun", 9, 0.6f);
    public static final ItemEntry CHICKEN_BUN_BACON                   = food("chicken_bun_bacon", 10, 0.8f, tips(null, "bacon_ingredient"));
    public static final ItemEntry CHICKEN_BUN_BACON_LETTUCE           = food("chicken_bun_bacon_lettuce", 10, 0.9f, tips(null, "bacon_ingredient", "lettuce_ingredient"));
    public static final ItemEntry CHICKEN_BUN_CHEESE                  = food("chicken_bun_cheese", 10, 0.8f, tips(null, "cheese_ingredient"));
    public static final ItemEntry CHICKEN_BUN_CHEESE_BACON            = food("chicken_bun_cheese_bacon", 11, 0.7f, tips(null, "cheese_ingredient", "bacon_ingredient"));
    public static final ItemEntry CHICKEN_BUN_CHEESE_BACON_LETTUCE    = food("chicken_bun_cheese_bacon_lettuce", 11, 0.8f, tips(null, "cheese_ingredient", "bacon_ingredient", "lettuce_ingredient"));
    public static final ItemEntry CHICKEN_BUN_CHEESE_LETTUCE          = food("chicken_bun_cheese_lettuce", 10, 0.9f, tips(null, "cheese_ingredient", "lettuce_ingredient"));
    public static final ItemEntry CHICKEN_BUN_CHEESE_LETTUCE_TOMATO   = food("chicken_bun_cheese_lettuce_tomato", 11, 0.7f, tips(null, "cheese_ingredient", "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry CHICKEN_BUN_CHEESE_TOMATO           = food("chicken_bun_cheese_tomato", 11, 0.9f, tips(null, "cheese_ingredient", "tomato_ingredient"));
    public static final ItemEntry CHICKEN_BUN_LETTUCE                 = food("chicken_bun_lettuce", 10, 0.5f, tips(null, "lettuce_ingredient"));
    public static final ItemEntry CHICKEN_BUN_LETTUCE_TOMATO          = food("chicken_bun_lettuce_tomato", 10, 0.6f, tips(null, "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry CHICKEN_BUN_TOMATO                  = food("chicken_bun_tomato", 10, 0.5f, tips(null, "tomato_ingredient"));
    public static final ItemEntry CHICKEN_BURGER                      = food("chicken_burger", 11, 0.7f, fx(NOURISHMENT, 2400), fx(VIGOR, 1200));
    public static final ItemEntry CHICKEN_BURGER_BACON                = food("chicken_burger_bacon", 12, 0.8f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 2400), fx(RAGING, 1200), fx(VIGOR, 1200));
    public static final ItemEntry CHICKEN_BURGER_BACON_LETTUCE        = food("chicken_burger_bacon_lettuce", 12, 0.8f, tips(null, "bacon_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(RAGING, 1200), fx(REFRESHING, 1200), fx(VIGOR, 1200, 0, 0.50f));
    public static final ItemEntry CHICKEN_BURGER_LETTUCE              = food("chicken_burger_lettuce", 12, 0.6f, tips(null, "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(REFRESHING, 1200), fx(VIGOR, 1200));
    public static final ItemEntry CHICKEN_BURGER_LETTUCE_TOMATO       = food("chicken_burger_lettuce_tomato", 12, 0.7f, tips(null, "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(REFRESHING, 1200), fx(RECOVERING, 1200), fx(VIGOR, 1200, 0, 0.50f));
    public static final ItemEntry CHICKEN_BURGER_TOMATO               = food("chicken_burger_tomato", 11, 0.8f, tips(null, "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(RECOVERING, 1200), fx(VIGOR, 1200));
    public static final ItemEntry CHICKEN_BURRITO_RICE                = food("chicken_burrito_rice", 12, 0.7f, tips(null, "chicken_ingredient", "rice_ingredient"), fx(NOURISHMENT, 2400), fx(VIGOR, 1200), fx(SUSTENANCE, 1200));
    public static final ItemEntry CHICKEN_CALZONE                     = fastFood("chicken_calzone", 6, 0.6f, tips(null, "cheese_ingredient", "chicken_ingredient"), fx(NOURISHMENT, 600), fx(SATIATED_SHIELD, 600, 0, 0.50f), fx(VIGOR, 600, 0, 0.35f));
    public static final ItemEntry CHICKEN_CHEESEBURGER                = food("chicken_cheeseburger", 12, 0.8f, fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(VIGOR, 1200));
    public static final ItemEntry CHICKEN_CHEESEBURGER_BACON          = food("chicken_cheeseburger_bacon", 13, 0.7f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATED_SHIELD, 1800), fx(RAGING, 1800), fx(VIGOR, 1800, 0, 0.50f));
    public static final ItemEntry CHICKEN_CHEESEBURGER_BACON_LETTUCE  = food("chicken_cheeseburger_bacon_lettuce", 13, 0.7f, tips(null, "bacon_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATED_SHIELD, 1800), fx(RAGING, 1800), fx(REFRESHING, 1800, 0, 0.50f), fx(VIGOR, 1800, 0, 0.35f));
    public static final ItemEntry CHICKEN_CHEESEBURGER_LETTUCE        = food("chicken_cheeseburger_lettuce", 12, 0.8f, tips(null, "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(REFRESHING, 1200), fx(VIGOR, 1200, 0, 0.50f));
    public static final ItemEntry CHICKEN_CHEESEBURGER_LETTUCE_TOMATO = food("chicken_cheeseburger_lettuce_tomato", 12, 0.8f, tips(null, "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(REFRESHING, 1200), fx(RECOVERING, 1200, 0, 0.50f), fx(VIGOR, 1200, 0, 0.35f));
    public static final ItemEntry CHICKEN_CHEESEBURGER_TOMATO         = food("chicken_cheeseburger_tomato", 12, 0.8f, tips(null, "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(RECOVERING, 1200), fx(VIGOR, 1200, 0, 0.50f));
    public static final ItemEntry CHICKEN_NUGGETS                     = food("chicken_nuggets", 7, 0.9f, fx(VIGOR, 900));
    public static final ItemEntry CHICKEN_PATTY                       = food("chicken_patty", 7, 0.3f);
    public static final ItemEntry CHICKEN_PLATE                       = bowlFood("chicken_plate", 7, 0.6f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f));
    public static final ItemEntry CHICKEN_PLATE_MASHED_POTATOES       = bowlFood("chicken_plate_mashed_potatoes", 9, 0.8f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f));
    public static final ItemEntry CHICKEN_PLATE_MASHED_POTATOES_CARROT = bowlFood("chicken_plate_mashed_potatoes_carrot", 10, 0.8f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f));
    public static final ItemEntry CHICKEN_PLATE_MASHED_POTATOES_FRIED_EGG = bowlFood("chicken_plate_mashed_potatoes_fried_egg", 11, 0.6f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(BONDING, 1200, 0, 0.50f));
    public static final ItemEntry CHICKEN_PLATE_MASHED_POTATOES_GRAVY = bowlFood("chicken_plate_mashed_potatoes_gravy", 11, 0.7f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f));
    public static final ItemEntry CHICKEN_PLATE_MASHED_POTATOES_GRAVY_CARROT = bowlFood("chicken_plate_mashed_potatoes_gravy_carrot", 12, 0.6f, tips(null, "gravy_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f));
    public static final ItemEntry CHICKEN_PLATE_MASHED_POTATOES_GRAVY_FRIED_EGG = bowlFood("chicken_plate_mashed_potatoes_gravy_fried_egg", 12, 0.6f, tips(null, "gravy_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(BONDING, 1200, 0, 0.35f));
    public static final ItemEntry CHICKEN_PLATE_MASHED_POTATOES_GRAVY_MUSHROOM = bowlFood("chicken_plate_mashed_potatoes_gravy_mushroom", 11, 0.8f, tips(null, "gravy_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(FORTUNE, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f));
    public static final ItemEntry CHICKEN_PLATE_MASHED_POTATOES_MUSHROOM = bowlFood("chicken_plate_mashed_potatoes_mushroom", 10, 0.7f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(FORTUNE, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f));
    public static final ItemEntry CHICKEN_PLATE_RICE                  = bowlFood("chicken_plate_rice", 9, 0.7f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(SUSTENANCE, 900, 0, 0.35f));
    public static final ItemEntry CHICKEN_PLATE_RICE_CARROT           = bowlFood("chicken_plate_rice_carrot", 10, 0.7f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MobEffects.NIGHT_VISION, 1200), fx(VIGOR, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f));
    public static final ItemEntry CHICKEN_PLATE_RICE_FRIED_EGG        = bowlFood("chicken_plate_rice_fried_egg", 10, 0.8f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(BONDING, 1200), fx(VIGOR, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f));
    public static final ItemEntry CHICKEN_PLATE_RICE_MUSHROOM         = bowlFood("chicken_plate_rice_mushroom", 10, 0.7f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f), fx(VIGOR, 1200, 0, 0.35f), fx(SUSTENANCE, 1200, 0, 0.25f));
    public static final ItemEntry CHICKEN_RICE_BOWL_KELP              = bowlFood("chicken_rice_bowl_kelp", 9, 0.7f, tips(null, "kelp_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(VIGOR, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.20f));
    public static final ItemEntry CHICKEN_TACO                        = food("chicken_taco", 10, 0.6f, tips(null, "chicken_ingredient"), fx(NOURISHMENT, 2400), fx(VIGOR, 1200));
    public static final ItemEntry CHICKEN_TACO_LETTUCE                = food("chicken_taco_lettuce", 10, 0.7f, tips(null, "chicken_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(VIGOR, 1200), fx(REFRESHING, 1200));
    public static final ItemEntry CHICKEN_TACO_LETTUCE_TACO_SAUCE     = food("chicken_taco_lettuce_taco_sauce", 12, 0.5f, tips(null, "chicken_ingredient", "lettuce_ingredient", "taco_sauce_ingredient"), fx(NOURISHMENT, 2400), fx(VIGOR, 1200), fx(REFRESHING, 1200), fx(WARMTH, 1200, 0, 0.50f));
    public static final ItemEntry CHICKEN_WRAP_ONION_TOMATO           = food("chicken_wrap_onion_tomato", 11, 0.7f, tips(null, "chicken_ingredient", "onion_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(VIGOR, 1200), fx(REPULSION, 1200), fx(RECOVERING, 1200, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_APPLE                     = food("chocolate_apple", 7, 1.0f, tips(null, "chocolate_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(ANIMAL_CHARM, 900, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_APPLE_SLICE               = fastFood("chocolate_apple_slice", 5, 0.7f, tips(null, "chocolate_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_BOTTLE                    = bottle("chocolate_bottle", 7, 0.4f, fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CHOCOLATE_CANNOLI                   = food("chocolate_cannoli", 6, 1.1f, tips(null, "ricotta_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CANNOLI_SHELL             = food("chocolate_cannoli_shell", 3, 1.0f);
    public static final ItemEntry CHOCOLATE_CHIPS                     = plain("chocolate_chips");
    public static final ItemEntry CHOCOLATE_CHIP_CANNOLI              = food("chocolate_chip_cannoli", 6, 1.1f, tips(null, "ricotta_ingredient", "chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CHIP_CHOCOLATE_CANNOLI    = food("chocolate_chip_chocolate_cannoli", 7, 0.9f, tips(null, "ricotta_ingredient", "chocolate_chips_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CHOCOLATE_CHIP_CHOCOLATE_COOKIE     = food("chocolate_chip_chocolate_cookie", 2, 0.9f, tips(null, "chocolate_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CHIP_CHOCOLATE_MILKSHAKE_BOTTLE = bottle("chocolate_chip_chocolate_milkshake_bottle", 5, 1.2f, tips(null, "chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_CHIP_ICE_CREAM_CONE       = fastFood("chocolate_chip_ice_cream_cone", 3, 1.2f, tips(null, "chocolate_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_CHIP_MILKSHAKE_BOTTLE     = bottle("chocolate_chip_milkshake_bottle", 5, 1.2f, tips(null, "chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_CHIP_MINI_WAFFLE          = fastFood("chocolate_chip_mini_waffle", 3, 1.2f, tips(null, "chocolate_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.LUCK, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CHIP_MUFFIN               = fastFood("chocolate_chip_muffin", 4, 0.9f, tips(null, "chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CHOCOLATE_PASTRY          = food("chocolate_chocolate_pastry", 9, 1.1f, tips(null, "chocolate_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CHOCOLATE_CREAM_CAKE_SLICE          = food("chocolate_cream_cake_slice", 2, 0.5f, tips(null, "chocolate_cream_frosting_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CREAM_CAKE_SLICE_BUTTERSCOTCH = food("chocolate_cream_cake_slice_butterscotch", 3, 0.4f, tips(null, "chocolate_cream_frosting_ingredient", "butterscotch_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_CREAM_CAKE_SLICE_CARAMEL  = food("chocolate_cream_cake_slice_caramel", 3, 0.4f, tips(null, "chocolate_cream_frosting_ingredient", "caramel_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_CREAM_CAKE_SLICE_CHOCOLATE = food("chocolate_cream_cake_slice_chocolate", 3, 0.3f, tips(null, "chocolate_cream_frosting_ingredient", "chocolate_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CREAM_CAKE_SLICE_DARK_CHOCOLATE = food("chocolate_cream_cake_slice_dark_chocolate", 4, 0.4f, tips(null, "chocolate_cream_frosting_ingredient", "dark_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(STIMULATION, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_CREAM_CAKE_SLICE_TOFFEE   = food("chocolate_cream_cake_slice_toffee", 3, 0.4f, tips(null, "chocolate_cream_frosting_ingredient", "toffee_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_CREAM_CAKE_SLICE_WHITE_CHOCOLATE = food("chocolate_cream_cake_slice_white_chocolate", 3, 0.4f, tips(null, "chocolate_cream_frosting_ingredient", "white_chocolate_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_CREAM_CHOCOLATE_CAKE_SLICE = food("chocolate_cream_chocolate_cake_slice", 2, 0.5f, tips(null, "chocolate_cream_frosting_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CREAM_CHOCOLATE_CUPCAKE   = fastFood("chocolate_cream_chocolate_cupcake", 5, 1.2f, tips(null, "chocolate_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CREAM_CHOCOLATE_DONUT     = food("chocolate_cream_chocolate_donut", 6, 1.0f, tips(null, "chocolate_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CREAM_CHOCOLATE_SWEET_ROLL = food("chocolate_cream_chocolate_sweet_roll", 7, 0.8f, tips(null, "chocolate_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CHOCOLATE_CREAM_CUPCAKE             = fastFood("chocolate_cream_cupcake", 5, 1.2f, tips(null, "chocolate_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CREAM_DONUT               = food("chocolate_cream_donut", 5, 0.9f, tips(null, "chocolate_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CREAM_FROSTING_BOTTLE     = bottle("chocolate_cream_frosting_bottle", 4, 0.4f);
    public static final ItemEntry CHOCOLATE_CREAM_FROSTING_PIPING_BAG = pipingBag("chocolate_cream_frosting_piping_bag", tips(null, "chocolate_cream_frosting_ingredient"));
    public static final ItemEntry CHOCOLATE_CREAM_MINI_WAFFLE         = fastFood("chocolate_cream_mini_waffle", 5, 1.2f, tips(null, "chocolate_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry CHOCOLATE_CREAM_SWEET_ROLL          = food("chocolate_cream_sweet_roll", 6, 0.7f, tips(null, "chocolate_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_CUPCAKE_BASE              = food("chocolate_cupcake_base", 3, 1.0f);
    public static final ItemEntry CHOCOLATE_CUSTARD_BOTTLE            = bottle("chocolate_custard_bottle", 7, 1.2f, fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CHOCOLATE_CUSTARD_TART              = food("chocolate_custard_tart", 8, 1.2f, tips(null, "chocolate_custard_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CHOCOLATE_DONUT_BASE                = food("chocolate_donut_base", 4, 1.2f);
    public static final ItemEntry CHOCOLATE_DONUT_HOLE                = food("chocolate_donut_hole", 2, 0.9f, fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_DONUT_HOLE_SUGAR          = food("chocolate_donut_hole_sugar", 2, 0.9f, tips(null, "sugar_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_DONUT_SUGAR               = food("chocolate_donut_sugar", 4, 1.2f, tips(null, "sugar_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_FUDGE                     = food("chocolate_fudge", 3, 0.6f, fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_FUDGE_ICE_CREAM_BOWL      = bowlFood("chocolate_fudge_ice_cream_bowl", 6, 1.2f, tips(null, "chocolate_fudge_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_GANACHE_BOTTLE            = ingredientBottle("chocolate_ganache_bottle");
    public static final ItemEntry CHOCOLATE_GANACHE_TART              = food("chocolate_ganache_tart", 5, 0.8f, tips(null, "chocolate_ganache_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER            = food("chocolate_graham_cracker", 4, 0.9f, fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_APPLE_ICE_CREAM = food("chocolate_graham_cracker_apple_ice_cream", 5, 1.1f, tips(null, "apple_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f), fx(SUGAR_RUSH, 600, 0, 0.25f), fx(MobEffects.REGENERATION, 600, 0, 0.20f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_BERRY_ICE_CREAM = food("chocolate_graham_cracker_berry_ice_cream", 5, 1.1f, tips(null, "berry_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(SUGAR_RUSH, 600, 0, 0.25f), fx(MobEffects.REGENERATION, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_CHOCOLATE_ICE_CREAM = food("chocolate_graham_cracker_chocolate_ice_cream", 5, 1.1f, tips(null, "chocolate_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(MobEffects.REGENERATION, 600, 0, 0.25f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_CHORUS_FRUIT_ICE_CREAM = food("chocolate_graham_cracker_chorus_fruit_ice_cream", 6, 1.0f, tips(null, "chorus_fruit_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(SUGAR_RUSH, 600, 0, 0.25f), fx(MobEffects.REGENERATION, 600, 0, 0.20f), fx(MobEffects.JUMP, 600, 0, 0.20f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_CRUMBS     = plain("chocolate_graham_cracker_crumbs");
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_GLOW_BERRY_ICE_CREAM = food("chocolate_graham_cracker_glow_berry_ice_cream", 5, 1.1f, tips(null, "berry_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(SUGAR_RUSH, 600, 0, 0.25f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.20f), fx(MobEffects.REGENERATION, 600, 0, 0.20f), fx(MobEffects.GLOWING, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_ICE_CREAM  = food("chocolate_graham_cracker_ice_cream", 5, 1.1f, tips(null, "ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(MobEffects.REGENERATION, 600, 0, 0.25f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_MELON_ICE_CREAM = food("chocolate_graham_cracker_melon_ice_cream", 5, 1.1f, tips(null, "melon_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f), fx(SUGAR_RUSH, 600, 0, 0.25f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_NEAPOLITAN_SCOOP_1 = food("chocolate_graham_cracker_neapolitan_scoop_1", 5, 0.9f, tips(null, "chocolate_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(MobEffects.REGENERATION, 600, 0, 0.25f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_NEAPOLITAN_SCOOP_2 = food("chocolate_graham_cracker_neapolitan_scoop_2", 5, 1.0f, tips(null, "chocolate_ice_cream_ingredient", "ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(MobEffects.REGENERATION, 600, 0, 0.25f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_NEAPOLITAN_SCOOP_3 = food("chocolate_graham_cracker_neapolitan_scoop_3", 6, 0.9f, tips(null, "chocolate_ice_cream_ingredient", "ice_cream_ingredient", "berry_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f), fx(MobEffects.REGENERATION, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_GRAHAM_CRACKER_PIE_CRUST  = food("chocolate_graham_cracker_pie_crust", 5, 0.9f);
    public static final ItemEntry CHOCOLATE_ICE_CREAM_BOWL            = bowlFoodCr("chocolate_ice_cream_bowl", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_ICE_CREAM_CONE            = fastFood("chocolate_ice_cream_cone", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_ICE_CREAM_SANDWICH        = food("chocolate_ice_cream_sandwich", 6, 1.2f, tips(null, "chocolate_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(MobEffects.REGENERATION, 600, 0, 0.25f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry CHOCOLATE_ICE_CREAM_STICK           = stickFood("chocolate_ice_cream_stick", 2, 1.2f, fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_MARSHMALLOW_STICK         = stickFood("chocolate_marshmallow_stick", 5, 0.5f, tips(null, "chocolate_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_MILKSHAKE_BOTTLE          = bottle("chocolate_milkshake_bottle", 5, 1.2f, fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f));
    public static final ItemEntry CHOCOLATE_MILK_BOTTLE               = bottle("chocolate_milk_bottle", 5, 0.7f, fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_PASTRY                    = food("chocolate_pastry", 8, 1.0f, tips(null, "chocolate_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CHOCOLATE_PASTRY_BASE               = food("chocolate_pastry_base", 4, 0.9f);
    public static final ItemEntry CHOCOLATE_PIE_GRAHAM_CRACKER_SLICE  = food("chocolate_pie_graham_cracker_slice", 4, 0.5f, tips(null, "graham_cracker_pie_crust_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_PRETZEL_STICK             = fastFood("chocolate_pretzel_stick", 5, 0.7f, tips(null, "chocolate_ingredient"), fx(SUGAR_RUSH, 600), fx(MobEffects.MOVEMENT_SPEED, 600));
    public static final ItemEntry CHOCOLATE_SUGAR_DOUGH               = plain("chocolate_sugar_dough");
    public static final ItemEntry CHOCOLATE_SUGAR_DOUGH_SMALL         = plain("chocolate_sugar_dough_small");
    public static final ItemEntry CHOCOLATE_SWEET_ROLL_BASE           = food("chocolate_sweet_roll_base", 5, 0.7f);
    public static final ItemEntry CHOCOLATE_TOAST                     = food("chocolate_toast", 6, 1.0f, tips(null, "chocolate_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHOCOLATE_TRUFFLE                   = food("chocolate_truffle", 3, 0.9f, fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CHORUS_FRUIT_CHEESECAKE_SLICE       = food("chorus_fruit_cheesecake_slice", 3, 0.4f, fx(SWEET_HEART, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f), fx(ASTRINGENT, 600, 0, 0.20f));
    public static final ItemEntry CHORUS_FRUIT_COOKIE                 = food("chorus_fruit_cookie", 2, 0.7f, tips(null, "chorus_fruit_ingredient"), fx(MobEffects.SLOW_FALLING, 600, 0, 0.50f), fx(MobEffects.JUMP, 600, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CAKE_SLICE       = food("chorus_fruit_cream_cake_slice", 3, 0.5f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CAKE_SLICE_CHORUS_FRUIT = food("chorus_fruit_cream_cake_slice_chorus_fruit", 4, 0.3f, tips(null, "chorus_fruit_cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CAKE_SLICE_GLOW_BERRY = food("chorus_fruit_cream_cake_slice_glow_berry", 4, 0.4f, tips(null, "chorus_fruit_cream_frosting_ingredient", "glow_berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.25f), fx(MobEffects.JUMP, 600, 0, 0.20f), fx(MobEffects.GLOWING, 600, 0, 0.20f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CAKE_SLICE_SWEET_BERRY = food("chorus_fruit_cream_cake_slice_sweet_berry", 4, 0.4f, tips(null, "chorus_fruit_cream_frosting_ingredient", "berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f), fx(MobEffects.JUMP, 600, 0, 0.20f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CHOCOLATE        = fastFood("chorus_fruit_cream_chocolate", 6, 0.6f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CHOCOLATE_CUPCAKE = fastFood("chorus_fruit_cream_chocolate_cupcake", 5, 1.2f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CHOCOLATE_DONUT  = food("chorus_fruit_cream_chocolate_donut", 6, 1.1f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CHOCOLATE_PASTRY = food("chorus_fruit_cream_chocolate_pastry", 9, 0.9f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CHOCOLATE_SWEET_ROLL = food("chorus_fruit_cream_chocolate_sweet_roll", 8, 0.8f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CHOCOLATE_SWEET_ROLL_CHORUS_FRUIT = food("chorus_fruit_cream_chocolate_sweet_roll_chorus_fruit", 9, 0.8f, tips(null, "chorus_fruit_cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_CUPCAKE          = fastFood("chorus_fruit_cream_cupcake", 5, 1.2f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_DARK_CHOCOLATE   = fastFood("chorus_fruit_cream_dark_chocolate", 6, 0.8f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(STIMULATION, 600, 0, 0.25f), fx(MobEffects.JUMP, 600, 0, 0.20f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_DONUT            = food("chorus_fruit_cream_donut", 5, 0.9f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_FROSTING_BOTTLE  = bottle("chorus_fruit_cream_frosting_bottle", 4, 0.5f);
    public static final ItemEntry CHORUS_FRUIT_CREAM_FROSTING_PIPING_BAG = pipingBag("chorus_fruit_cream_frosting_piping_bag", tips(null, "chorus_fruit_cream_frosting_ingredient"));
    public static final ItemEntry CHORUS_FRUIT_CREAM_MINI_WAFFLE      = fastFood("chorus_fruit_cream_mini_waffle", 5, 1.2f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry CHORUS_FRUIT_CREAM_MINI_WAFFLE_CHORUS_FRUIT = fastFood("chorus_fruit_cream_mini_waffle_chorus_fruit", 6, 1.2f, tips(null, "chorus_fruit_cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry CHORUS_FRUIT_CREAM_PASTRY           = food("chorus_fruit_cream_pastry", 5, 0.9f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_SWEET_ROLL       = food("chorus_fruit_cream_sweet_roll", 7, 0.6f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_SWEET_ROLL_CHORUS_FRUIT = food("chorus_fruit_cream_sweet_roll_chorus_fruit", 8, 0.6f, tips(null, "chorus_fruit_cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_CREAM_WHITE_CHOCOLATE  = fastFood("chorus_fruit_cream_white_chocolate", 6, 0.7f, tips(null, "chorus_fruit_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(SWEETENING, 600, 0, 0.25f), fx(MobEffects.JUMP, 600, 0, 0.20f));
    public static final ItemEntry CHORUS_FRUIT_CUSTARD_BOTTLE         = bottle("chorus_fruit_custard_bottle", 8, 0.9f, fx(NOURISHMENT, 900), fx(MobEffects.SLOW_FALLING, 900), fx(MobEffects.JUMP, 900, 0, 0.50f));
    public static final ItemEntry CHORUS_FRUIT_CUSTARD_TART           = food("chorus_fruit_custard_tart", 9, 1.0f, tips(null, "chorus_fruit_custard_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.SLOW_FALLING, 900), fx(MobEffects.JUMP, 900, 0, 0.50f));
    public static final ItemEntry CHORUS_FRUIT_ICE_CREAM_BOWL         = bowlFoodCr("chorus_fruit_ice_cream_bowl", 5, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_ICE_CREAM_CONE         = fastFood("chorus_fruit_ice_cream_cone", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_ICE_CREAM_SANDWICH     = food("chorus_fruit_ice_cream_sandwich", 7, 1.2f, tips(null, "chorus_fruit_ice_cream_ingredient"), fx(NOURISHMENT, 900), fx(TUNDRA_STRIDER, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f), fx(MobEffects.REGENERATION, 900, 0, 0.25f), fx(SWEET_HEART, 900, 0, 0.20f));
    public static final ItemEntry CHORUS_FRUIT_ICE_CREAM_STICK        = stickFood("chorus_fruit_ice_cream_stick", 3, 1.0f, fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_JAM_BOTTLE             = bottle("chorus_fruit_jam_bottle", 5, 1.1f);
    public static final ItemEntry CHORUS_FRUIT_JAM_CHOCOLATE_DONUT    = food("chorus_fruit_jam_chocolate_donut", 6, 1.1f, tips(null, "chorus_fruit_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_JAM_DONUT              = food("chorus_fruit_jam_donut", 5, 0.7f, tips(null, "chorus_fruit_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_JAM_SANDWICH           = food("chorus_fruit_jam_sandwich", 9, 0.6f, tips(null, "chorus_fruit_jam_ingredient"), fx(NOURISHMENT, 1200), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_JAM_TART               = food("chorus_fruit_jam_tart", 7, 0.8f, tips(null, "chorus_fruit_jam_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_JUICE_BOTTLE           = bottle("chorus_fruit_juice_bottle", 3, 1.2f, fx(MobEffects.SLOW_FALLING, 600, 0, 0.50f), fx(MobEffects.JUMP, 600, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_MILKSHAKE_BOTTLE       = bottle("chorus_fruit_milkshake_bottle", 6, 1.2f, fx(NOURISHMENT, 600), fx(MobEffects.SLOW_FALLING, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_MUFFIN                 = food("chorus_fruit_muffin", 4, 0.8f, tips(null, "chorus_fruit_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.SLOW_FALLING, 600, 0, 0.50f), fx(MobEffects.JUMP, 600, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_PIE_SLICE              = food("chorus_fruit_pie_slice", 5, 0.3f, fx(NOURISHMENT, 600), fx(MobEffects.SLOW_FALLING, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CHORUS_FRUIT_POPSICLE               = stickFood("chorus_fruit_popsicle", 4, 0.5f, fx(NOURISHMENT, 600), fx(MobEffects.SLOW_FALLING, 600, 0, 0.50f), fx(MobEffects.JUMP, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600));
    public static final ItemEntry CHORUS_FRUIT_SHORTCAKE_SCONE        = food("chorus_fruit_shortcake_scone", 7, 0.8f, tips(null, "cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CHORUS_FRUIT_SLICE                  = fastFood("chorus_fruit_slice", 3, 0.4f);
    public static final ItemEntry CHORUS_FRUIT_TRIFLE_BOTTLE          = bottle("chorus_fruit_trifle_bottle", 8, 1.2f, fx(NOURISHMENT, 900), fx(MobEffects.SLOW_FALLING, 900), fx(MobEffects.JUMP, 900, 0, 0.50f), fx(SUGAR_RUSH, 900, 0, 0.35f), fx(RESTED, 900));
    public static final ItemEntry COCOA_POWDER                        = plain("cocoa_powder");
    public static final ItemEntry CONDENSED_MILK_BOTTLE               = ingredientBottle("condensed_milk_bottle");
    public static final ItemEntry COOKED_BEEF_CUTS                    = food("cooked_beef_cuts", 2, 0.8f);
    public static final ItemEntry COOKED_RABBIT_CUTS                  = food("cooked_rabbit_cuts", 2, 0.7f);
    public static final ItemEntry COOKED_TROPICAL_FISH                = food("cooked_tropical_fish", 5, 0.8f);
    public static final ItemEntry COOKED_TROPICAL_FISH_SLICE          = fastFood("cooked_tropical_fish_slice", 3, 0.8f);
    public static final ItemEntry COOKIE_CREAM_PIE_SLICE              = food("cookie_cream_pie_slice", 5, 0.3f, fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(CHARISMA, 600, 0, 0.35f));
    public static final ItemEntry COOKIE_CRUMBS                       = plain("cookie_crumbs");
    public static final ItemEntry COTTON_CANDY_STICK                  = fastFood("cotton_candy_stick", 1, 2.5f, fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_CAKE_SLICE                    = food("cream_cake_slice", 2, 0.2f, tips(null, "cream_frosting_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_CAKE_SLICE_CHORUS_FRUIT       = food("cream_cake_slice_chorus_fruit", 3, 0.3f, tips(null, "cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry CREAM_CAKE_SLICE_GLOW_BERRY         = food("cream_cake_slice_glow_berry", 3, 0.1f, tips(null, "cream_frosting_ingredient", "glow_berry_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry CREAM_CHEESE                        = plain("cream_cheese");
    public static final ItemEntry CREAM_CHOCOLATE                     = fastFood("cream_chocolate", 6, 0.6f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_CHOCOLATE_CAKE_SLICE          = food("cream_chocolate_cake_slice", 2, 0.5f, tips(null, "cream_frosting_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_CHOCOLATE_CUPCAKE             = fastFood("cream_chocolate_cupcake", 5, 1.2f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_CHOCOLATE_DONUT               = food("cream_chocolate_donut", 6, 1.0f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_CHOCOLATE_PASTRY              = food("cream_chocolate_pastry", 9, 1.0f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CREAM_CHOCOLATE_SWEET_ROLL          = food("cream_chocolate_sweet_roll", 7, 0.8f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CREAM_CHOCOLATE_SWEET_ROLL_CHORUS_FRUIT = food("cream_chocolate_sweet_roll_chorus_fruit", 9, 0.8f, tips(null, "cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CREAM_CHOCOLATE_SWEET_ROLL_GLOW_BERRY = food("cream_chocolate_sweet_roll_glow_berry", 7, 0.6f, tips(null, "cream_frosting_ingredient", "glow_berry_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(MobEffects.GLOWING, 900, 0, 0.35f));
    public static final ItemEntry CREAM_CHOCOLATE_SWEET_ROLL_SWEET_BERRY = food("cream_chocolate_sweet_roll_sweet_berry", 7, 0.6f, tips(null, "cream_frosting_ingredient", "berry_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry CREAM_CUPCAKE                       = fastFood("cream_cupcake", 5, 1.1f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_DARK_CHOCOLATE                = fastFood("cream_dark_chocolate", 6, 0.8f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(STIMULATION, 600, 0, 0.35f));
    public static final ItemEntry CREAM_DONUT                         = food("cream_donut", 5, 0.6f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_FROSTING_BOTTLE               = bottle("cream_frosting_bottle", 4, 0.2f);
    public static final ItemEntry CREAM_FROSTING_PIPING_BAG           = pipingBag("cream_frosting_piping_bag", tips(null, "cream_frosting_ingredient"));
    public static final ItemEntry CREAM_MINI_WAFFLE                   = fastFood("cream_mini_waffle", 5, 1.1f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry CREAM_MINI_WAFFLE_CHORUS_FRUIT      = fastFood("cream_mini_waffle_chorus_fruit", 6, 1.2f, tips(null, "cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry CREAM_MINI_WAFFLE_GLOW_BERRY        = fastFood("cream_mini_waffle_glow_berry", 5, 1.2f, tips(null, "cream_frosting_ingredient", "glow_berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry CREAM_MINI_WAFFLE_SWEET_BERRY       = fastFood("cream_mini_waffle_sweet_berry", 5, 1.2f, tips(null, "cream_frosting_ingredient", "berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry CREAM_PASTRY                        = food("cream_pastry", 5, 0.8f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_PIE_CHOCOLATE_GRAHAM_CRACKER_SLICE = food("cream_pie_chocolate_graham_cracker_slice", 4, 0.6f, tips(null, "chocolate_graham_cracker_pie_crust_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry CREAM_PIE_GRAHAM_CRACKER_SLICE      = food("cream_pie_graham_cracker_slice", 3, 0.4f, tips(null, "graham_cracker_pie_crust_ingredient"));
    public static final ItemEntry CREAM_SWEET_ROLL_CHORUS_FRUIT       = food("cream_sweet_roll_chorus_fruit", 7, 0.5f, tips(null, "cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.SLOW_FALLING, 900, 0, 0.50f), fx(MobEffects.JUMP, 900, 0, 0.35f));
    public static final ItemEntry CREAM_SWEET_ROLL_GLOW_BERRY         = food("cream_sweet_roll_glow_berry", 5, 0.5f, tips(null, "cream_frosting_ingredient", "glow_berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry CREAM_SWEET_ROLL_SWEET_BERRY        = food("cream_sweet_roll_sweet_berry", 5, 0.5f, tips(null, "cream_frosting_ingredient", "berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry CREAM_WHITE_CHOCOLATE               = fastFood("cream_white_chocolate", 6, 0.7f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry CREME_BRULEE_BOTTLE                 = bottle("creme_brulee_bottle", 8, 1.2f, fx(NOURISHMENT, 900));
    public static final ItemEntry CROUTONS                            = food("croutons", 5, 0.1f, fx(MINING, 600));
    public static final ItemEntry CUPCAKE_BASE                        = fastFood("cupcake_base", 2, 0.8f);
    public static final ItemEntry CURED_BEEF                          = food("cured_beef", 3, 1.1f, fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f));
    public static final ItemEntry CUSTARD_BOTTLE                      = bottle("custard_bottle", 7, 0.8f, fx(NOURISHMENT, 900));
    public static final ItemEntry CUSTARD_SUGAR_BOTTLE                = bottle("custard_sugar_bottle", 7, 1.0f, tips(null, "sugar_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry CUSTARD_TART                        = food("custard_tart", 8, 0.9f, tips(null, "custard_ingredient"), fx(NOURISHMENT, 900));
    public static final ItemEntry CYAN_GELATIN_DESSERT_SLICE          = fastFood("cyan_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
}

@SuppressWarnings("unused")
class ItemRegistryD extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry DARK_CHOCOLATE_APPLE                = food("dark_chocolate_apple", 8, 1.0f, tips(null, "dark_chocolate_ingredient"), fx(NOURISHMENT, 900), fx(STIMULATION, 900), fx(ANIMAL_CHARM, 900, 0, 0.50f));
    public static final ItemEntry DARK_CHOCOLATE_APPLE_SLICE          = fastFood("dark_chocolate_apple_slice", 5, 0.7f, tips(null, "dark_chocolate_ingredient"), fx(NOURISHMENT, 600), fx(STIMULATION, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry DARK_CHOCOLATE_BERRIES              = food("dark_chocolate_berries", 8, 1.0f, tips(null, "dark_chocolate_ingredient"), fx(NOURISHMENT, 900), fx(STIMULATION, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry DARK_CHOCOLATE_BOTTLE               = bottle("dark_chocolate_bottle", 8, 0.5f, fx(NOURISHMENT, 900), fx(STIMULATION, 900));
    public static final ItemEntry DARK_CHOCOLATE_CHIPS                = plain("dark_chocolate_chips");
    public static final ItemEntry DARK_CHOCOLATE_CHIP_CANNOLI         = food("dark_chocolate_chip_cannoli", 7, 1.1f, tips(null, "ricotta_ingredient", "dark_chocolate_chips_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(STIMULATION, 900, 0, 0.50f));
    public static final ItemEntry DARK_CHOCOLATE_CHIP_CHOCOLATE_CANNOLI = food("dark_chocolate_chip_chocolate_cannoli", 7, 1.1f, tips(null, "ricotta_ingredient", "dark_chocolate_chips_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(STIMULATION, 900, 0, 0.50f));
    public static final ItemEntry DARK_CHOCOLATE_CHIP_CHOCOLATE_COOKIE = food("dark_chocolate_chip_chocolate_cookie", 4, 0.8f, tips(null, "dark_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(STIMULATION, 600, 0, 0.35f));
    public static final ItemEntry DARK_CHOCOLATE_CHIP_CHOCOLATE_MILKSHAKE_BOTTLE = bottle("dark_chocolate_chip_chocolate_milkshake_bottle", 7, 1.2f, tips(null, "dark_chocolate_chips_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(STIMULATION, 900, 0, 0.50f), fx(TUNDRA_STRIDER, 900, 0, 0.35f));
    public static final ItemEntry DARK_CHOCOLATE_CHIP_COOKIE          = food("dark_chocolate_chip_cookie", 3, 0.8f, tips(null, "dark_chocolate_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(STIMULATION, 600, 0, 0.35f));
    public static final ItemEntry DARK_CHOCOLATE_CHIP_ICE_CREAM_CONE  = fastFood("dark_chocolate_chip_ice_cream_cone", 4, 1.2f, tips(null, "dark_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(STIMULATION, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry DARK_CHOCOLATE_CHIP_MILKSHAKE_BOTTLE = bottle("dark_chocolate_chip_milkshake_bottle", 7, 1.2f, tips(null, "dark_chocolate_chips_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(STIMULATION, 900, 0, 0.50f), fx(TUNDRA_STRIDER, 900, 0, 0.35f));
    public static final ItemEntry DARK_CHOCOLATE_CHIP_MINI_WAFFLE     = fastFood("dark_chocolate_chip_mini_waffle", 5, 1.2f, tips(null, "dark_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(STIMULATION, 600, 0, 0.35f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry DARK_CHOCOLATE_CHIP_MUFFIN          = fastFood("dark_chocolate_chip_muffin", 5, 0.9f, tips(null, "dark_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(STIMULATION, 600, 0, 0.35f));
    public static final ItemEntry DARK_CHOCOLATE_CHOCOLATE_PASTRY     = food("dark_chocolate_chocolate_pastry", 10, 1.0f, tips(null, "dark_chocolate_ingredient"), fx(NOURISHMENT, 1800), fx(STIMULATION, 1200), fx(SUGAR_RUSH, 1200));
    public static final ItemEntry DARK_CHOCOLATE_FUDGE                = food("dark_chocolate_fudge", 3, 0.8f, fx(STIMULATION, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry DARK_CHOCOLATE_GANACHE_BOTTLE       = ingredientBottle("dark_chocolate_ganache_bottle");
    public static final ItemEntry DARK_CHOCOLATE_GANACHE_TART         = food("dark_chocolate_ganache_tart", 5, 1.0f, tips(null, "dark_chocolate_ganache_ingredient"), fx(NOURISHMENT, 600), fx(STIMULATION, 600, 0, 0.50f));
    public static final ItemEntry DARK_CHOCOLATE_MARSHMALLOW_STICK    = stickFood("dark_chocolate_marshmallow_stick", 6, 0.5f, tips(null, "dark_chocolate_ingredient"), fx(NOURISHMENT, 600), fx(STIMULATION, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f));
    public static final ItemEntry DARK_CHOCOLATE_PASTRY               = food("dark_chocolate_pastry", 9, 1.0f, tips(null, "dark_chocolate_ingredient"), fx(NOURISHMENT, 900), fx(STIMULATION, 900));
    public static final ItemEntry DARK_CHOCOLATE_PRETZEL_STICK        = fastFood("dark_chocolate_pretzel_stick", 5, 0.8f, tips(null, "dark_chocolate_ingredient"), fx(STIMULATION, 600), fx(MobEffects.MOVEMENT_SPEED, 600));
    public static final ItemEntry DARK_CHOCOLATE_TOAST                = food("dark_chocolate_toast", 6, 1.0f, tips(null, "dark_chocolate_ingredient"), fx(NOURISHMENT, 600), fx(STIMULATION, 600, 0, 0.50f));
    public static final ItemEntry DARK_CHOCOLATE_TRUFFLE              = food("dark_chocolate_truffle", 4, 0.9f, fx(NOURISHMENT, 600), fx(STIMULATION, 600, 0, 0.50f));
    public static final ItemEntry DICED_ONION                         = plain("diced_onion");
    public static final ItemEntry DICED_TOMATO                        = plain("diced_tomato");
    public static final ItemEntry DONUT_BASE                          = food("donut_base", 2, 1.1f);
    public static final ItemEntry DONUT_HOLE                          = food("donut_hole", 1, 0.8f);
    public static final ItemEntry DONUT_HOLE_SUGAR                    = food("donut_hole_sugar", 1, 0.8f, tips(null, "sugar_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry DONUT_SUGAR                         = food("donut_sugar", 2, 1.1f, tips(null, "sugar_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry DRIED_PORK                          = food("dried_pork", 2, 1.2f, fx(MobEffects.HEALTH_BOOST, 600, 0, 0.50f));
    public static final ItemEntry DULCE_DE_LECHE_BOTTLE               = ingredientBottle("dulce_de_leche_bottle");
    public static final ItemEntry DUMPLING_WRAPPERS                   = plain("dumpling_wrappers");
}

@SuppressWarnings("unused")
class ItemRegistryE extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry EGG_BURRITO                         = food("egg_burrito", 11, 0.7f, tips(null, "egg_ingredient"), fx(NOURISHMENT, 2400), fx(BONDING, 1200));
    public static final ItemEntry EGG_BURRITO_BACON                   = food("egg_burrito_bacon", 12, 0.8f, tips(null, "egg_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 2400), fx(BONDING, 1200), fx(RAGING, 1200));
    public static final ItemEntry EGG_BURRITO_CHEESE                  = food("egg_burrito_cheese", 12, 0.8f, tips(null, "egg_ingredient", "cheese_ingredient"), fx(NOURISHMENT, 2400), fx(BONDING, 1200), fx(SATIATED_SHIELD, 1200));
    public static final ItemEntry EGG_BURRITO_CHEESE_BACON            = food("egg_burrito_cheese_bacon", 13, 0.7f, tips(null, "egg_ingredient", "cheese_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(BONDING, 1800), fx(SATIATED_SHIELD, 1800), fx(RAGING, 1800, 0, 0.50f));
    public static final ItemEntry EGG_BURRITO_CHEESE_SAUSAGE          = food("egg_burrito_cheese_sausage", 13, 0.7f, tips(null, "egg_ingredient", "cheese_ingredient", "sausage_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(BONDING, 1800), fx(SATIATED_SHIELD, 1800), fx(COMBUSTION, 1800, 0, 0.50f));
    public static final ItemEntry EGG_BURRITO_CHEESE_SAUSAGE_BACON    = food("egg_burrito_cheese_sausage_bacon", 13, 0.7f, tips(null, "egg_ingredient", "cheese_ingredient", "sausage_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(BONDING, 1800), fx(SATIATED_SHIELD, 1800), fx(COMBUSTION, 1800, 0, 0.50f), fx(RAGING, 1800, 0, 0.35f));
    public static final ItemEntry EGG_BURRITO_SAUSAGE                 = food("egg_burrito_sausage", 12, 0.8f, tips(null, "egg_ingredient", "sausage_ingredient"), fx(NOURISHMENT, 2400), fx(BONDING, 1200), fx(COMBUSTION, 1200));
    public static final ItemEntry EGG_DUMPLINGS                       = food("egg_dumplings", 6, 0.5f, tips(null, "egg_ingredient", "onion_ingredient"), fx(NOURISHMENT, 600), fx(REPULSION, 600, 0, 0.50f), fx(REFRESHING, 600, 0, 0.35f), fx(BONDING, 600, 0, 0.25f));
    public static final ItemEntry EGG_POWDER                          = plain("egg_powder");
    public static final ItemEntry EGG_WHITES_BOTTLE                   = ingredientBottle("egg_whites_bottle");
    public static final ItemEntry EGG_YOLK                            = plain("egg_yolk");
}

@SuppressWarnings("unused")
class ItemRegistryF extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry FISHCAKE                            = fastFood("fishcake", 4, 0.9f, fx(NOURISHMENT, 600), fx(MobEffects.WATER_BREATHING, 600, 0, 0.50f));
    public static final ItemEntry FISH_BACON_PIZZA_SLICE              = food("fish_bacon_pizza_slice", 7, 0.7f, tips(null, "fish_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(MobEffects.WATER_BREATHING, 900), fx(RAGING, 900, 0, 0.50f), fx(WARMTH, 900, 0, 0.35f), fx(RECOVERING, 900, 0, 0.25f), fx(SATIATED_SHIELD, 900, 0, 0.20f), fx(MobEffects.HEALTH_BOOST, 900, 0, 0.20f));
    public static final ItemEntry FISH_BURRITO_RICE                   = food("fish_burrito_rice", 11, 0.6f, tips(null, "fish_ingredient", "rice_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.WATER_BREATHING, 1200), fx(SUSTENANCE, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.50f));
    public static final ItemEntry FISH_CALZONE                        = fastFood("fish_calzone", 6, 0.4f, tips(null, "cheese_ingredient", "fish_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.WATER_BREATHING, 600, 0, 0.50f), fx(SATIATED_SHIELD, 600, 0, 0.35f));
    public static final ItemEntry FISH_CHOWDER_BOWL                   = bowlFoodCr("fish_chowder_bowl", 10, 0.8f, fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MobEffects.WATER_BREATHING, 1200), fx(VIGOR, 1200, 0, 0.50f));
    public static final ItemEntry FISH_CHOWDER_BOWL_BACON             = bowlFood("fish_chowder_bowl_bacon", 12, 0.8f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(RAGING, 1200), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.50f), fx(VIGOR, 1200, 0, 0.35f));
    public static final ItemEntry FISH_CHOWDER_BOWL_CROUTONS          = bowlFood("fish_chowder_bowl_croutons", 11, 0.8f, tips(null, "croutons_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MINING, 1200), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.50f), fx(VIGOR, 1200, 0, 0.35f));
    public static final ItemEntry FISH_ONION_PIZZA_SLICE              = food("fish_onion_pizza_slice", 6, 0.7f, tips(null, "fish_ingredient", "onion_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.WATER_BREATHING, 600, 0, 0.50f), fx(REPULSION, 600, 0, 0.35f), fx(WARMTH, 600, 0, 0.25f), fx(RECOVERING, 600, 0, 0.20f), fx(SATIATED_SHIELD, 600, 0, 0.20f));
    public static final ItemEntry FISH_PIZZA_SLICE                    = food("fish_pizza_slice", 5, 0.8f, tips(null, "fish_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.WATER_BREATHING, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f), fx(RECOVERING, 600, 0, 0.25f), fx(SATIATED_SHIELD, 600, 0, 0.20f));
    public static final ItemEntry FISH_PLATE                          = bowlFood("fish_plate", 5, 0.7f, fx(NOURISHMENT, 600), fx(MobEffects.WATER_BREATHING, 600, 0, 0.50f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.35f));
    public static final ItemEntry FISH_PLATE_MASHED_POTATOES          = bowlFood("fish_plate_mashed_potatoes", 9, 0.8f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 900, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.25f));
    public static final ItemEntry FISH_PLATE_MASHED_POTATOES_CARROT   = bowlFood("fish_plate_mashed_potatoes_carrot", 10, 0.8f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.25f));
    public static final ItemEntry FISH_PLATE_MASHED_POTATOES_FRIED_EGG = bowlFood("fish_plate_mashed_potatoes_fried_egg", 10, 0.7f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(BONDING, 1200, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.25f));
    public static final ItemEntry FISH_PLATE_MASHED_POTATOES_GRAVY    = bowlFood("fish_plate_mashed_potatoes_gravy", 11, 0.6f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.25f));
    public static final ItemEntry FISH_PLATE_MASHED_POTATOES_GRAVY_CARROT = bowlFood("fish_plate_mashed_potatoes_gravy_carrot", 11, 0.7f, tips(null, "gravy_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.20f));
    public static final ItemEntry FISH_PLATE_MASHED_POTATOES_GRAVY_FRIED_EGG = bowlFood("fish_plate_mashed_potatoes_gravy_fried_egg", 11, 0.8f, tips(null, "gravy_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(BONDING, 1200, 0, 0.35f), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.20f));
    public static final ItemEntry FISH_PLATE_MASHED_POTATOES_GRAVY_MUSHROOM = bowlFood("fish_plate_mashed_potatoes_gravy_mushroom", 11, 0.7f, tips(null, "gravy_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(FORTUNE, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.20f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.20f));
    public static final ItemEntry FISH_PLATE_MASHED_POTATOES_MUSHROOM = bowlFood("fish_plate_mashed_potatoes_mushroom", 10, 0.7f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(FORTUNE, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.20f));
    public static final ItemEntry FISH_PLATE_RICE                     = bowlFood("fish_plate_rice", 8, 0.7f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(SUSTENANCE, 900, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.25f));
    public static final ItemEntry FISH_PLATE_RICE_CARROT              = bowlFood("fish_plate_rice_carrot", 9, 0.6f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.20f));
    public static final ItemEntry FISH_PLATE_RICE_FRIED_EGG           = bowlFood("fish_plate_rice_fried_egg", 10, 0.6f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(BONDING, 1200), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.25f));
    public static final ItemEntry FISH_PLATE_RICE_MUSHROOM            = bowlFood("fish_plate_rice_mushroom", 9, 0.6f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(MobEffects.WATER_BREATHING, 900, 0, 0.25f), fx(SUSTENANCE, 900, 0, 0.20f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.20f));
    public static final ItemEntry FISH_RICE_BOWL_KELP                 = bowlFood("fish_rice_bowl_kelp", 8, 0.6f, tips(null, "kelp_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(SUSTENANCE, 900, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.25f));
    public static final ItemEntry FISH_STICKS                         = food("fish_sticks", 6, 0.7f, fx(MobEffects.WATER_BREATHING, 600));
    public static final ItemEntry FISH_TACO                           = food("fish_taco", 9, 0.6f, tips(null, "fish_ingredient"), fx(NOURISHMENT, 1200), fx(MobEffects.WATER_BREATHING, 900), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.50f));
    public static final ItemEntry FISH_TACO_KELP                      = food("fish_taco_kelp", 10, 0.6f, tips(null, "fish_ingredient", "kelp_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200));
    public static final ItemEntry FISH_TACO_KELP_TACO_SAUCE           = food("fish_taco_kelp_taco_sauce", 11, 0.6f, tips(null, "fish_ingredient", "kelp_ingredient", "taco_sauce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200), fx(WARMTH, 1200, 0, 0.50f));
    public static final ItemEntry FISH_WRAP_KELP_ONION                = food("fish_wrap_kelp_onion", 10, 0.7f, tips(null, "fish_ingredient", "kelp_ingredient", "onion_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200), fx(REPULSION, 1200, 0, 0.50f));
    public static final ItemEntry FRENCH_TOAST_SLICE                  = food("french_toast_slice", 4, 0.9f, fx(NOURISHMENT, 600));
    public static final ItemEntry FRENCH_TOAST_SLICE_APPLE_JAM        = food("french_toast_slice_apple_jam", 5, 0.8f, tips(null, "apple_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry FRENCH_TOAST_SLICE_BERRY_JAM        = food("french_toast_slice_berry_jam", 6, 0.7f, tips(null, "berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry FRENCH_TOAST_SLICE_BUTTER           = food("french_toast_slice_butter", 5, 1.0f, tips(null, "butter_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f));
    public static final ItemEntry FRENCH_TOAST_SLICE_CHORUS_FRUIT_JAM = food("french_toast_slice_chorus_fruit_jam", 6, 0.9f, tips(null, "chorus_fruit_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry FRENCH_TOAST_SLICE_GLOW_BERRY_JAM   = food("french_toast_slice_glow_berry_jam", 6, 0.7f, tips(null, "glow_berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry FRENCH_TOAST_SLICE_MELON_JAM        = food("french_toast_slice_melon_jam", 6, 0.7f, tips(null, "melon_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry FRENCH_TOAST_SLICE_SUGAR            = food("french_toast_slice_sugar", 5, 0.9f, tips(null, "sugar_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry FRIED_EGG_HASH_BROWNS_SANDWICH      = food("fried_egg_hash_browns_sandwich", 10, 0.4f, tips(null, "fried_egg_ingredient", "hash_browns_ingredient"), fx(NOURISHMENT, 2400), fx(BONDING, 1200));
    public static final ItemEntry FRIED_EGG_PLATE                     = bowlFood("fried_egg_plate", 6, 0.6f, fx(NOURISHMENT, 600), fx(BONDING, 600, 0, 0.50f));
    public static final ItemEntry FRIED_PITA_BREAD                    = food("fried_pita_bread", 5, 0.5f, fx(NOURISHMENT, 600));
    public static final ItemEntry FRUIT_LEATHER                       = fastFood("fruit_leather", 4, 0.2f);
    public static final ItemEntry FRUIT_POMACE                        = plain("fruit_pomace");
    public static final ItemEntry FRUIT_SMOOTHIE_BOTTLE               = bottle("fruit_smoothie_bottle", 4, 1.2f, fx(NOURISHMENT, 600), fx(ANIMAL_CHARM, 600, 0, 0.50f));
}

@SuppressWarnings("unused")
class ItemRegistryG extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry GELATIN                             = plain("gelatin");
    public static final ItemEntry GELATIN_DESSERT_SLICE               = fastFood("gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry GLOW_BERRY_CHEESECAKE_SLICE         = food("glow_berry_cheesecake_slice", 3, 0.3f, fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f), fx(ASTRINGENT, 600, 0, 0.20f));
    public static final ItemEntry GLOW_BERRY_COOKIE                   = food("glow_berry_cookie", 2, 0.5f, tips(null, "glow_berry_ingredient"), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(MobEffects.GLOWING, 600, 0, 0.35f));
    public static final ItemEntry GLOW_BERRY_CREAM_CAKE_SLICE         = food("glow_berry_cream_cake_slice", 2, 0.4f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_CAKE_SLICE_CHORUS_FRUIT = food("glow_berry_cream_cake_slice_chorus_fruit", 4, 0.3f, tips(null, "glow_berry_cream_frosting_ingredient", "chorus_fruit_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.25f), fx(MobEffects.GLOWING, 600, 0, 0.20f), fx(MobEffects.JUMP, 600, 0, 0.20f));
    public static final ItemEntry GLOW_BERRY_CREAM_CAKE_SLICE_GLOW_BERRY = food("glow_berry_cream_cake_slice_glow_berry", 2, 0.5f, tips(null, "glow_berry_cream_frosting_ingredient", "glow_berry_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_CAKE_SLICE_SWEET_BERRY = food("glow_berry_cream_cake_slice_sweet_berry", 3, 0.3f, tips(null, "glow_berry_cream_frosting_ingredient", "berry_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry GLOW_BERRY_CREAM_CHOCOLATE          = fastFood("glow_berry_cream_chocolate", 6, 0.6f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_CHOCOLATE_CUPCAKE  = fastFood("glow_berry_cream_chocolate_cupcake", 5, 1.2f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_CHOCOLATE_DONUT    = food("glow_berry_cream_chocolate_donut", 6, 1.0f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_CHOCOLATE_PASTRY   = food("glow_berry_cream_chocolate_pastry", 9, 1.1f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(MobEffects.GLOWING, 900, 0, 0.35f));
    public static final ItemEntry GLOW_BERRY_CREAM_CHOCOLATE_SWEET_ROLL = food("glow_berry_cream_chocolate_sweet_roll", 7, 0.8f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(MobEffects.GLOWING, 900, 0, 0.35f));
    public static final ItemEntry GLOW_BERRY_CREAM_CHOCOLATE_SWEET_ROLL_GLOW_BERRY = food("glow_berry_cream_chocolate_sweet_roll_glow_berry", 7, 0.7f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(MobEffects.GLOWING, 900, 0, 0.35f));
    public static final ItemEntry GLOW_BERRY_CREAM_CUPCAKE            = fastFood("glow_berry_cream_cupcake", 5, 1.2f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_DARK_CHOCOLATE     = fastFood("glow_berry_cream_dark_chocolate", 6, 0.8f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(STIMULATION, 600, 0, 0.25f), fx(MobEffects.GLOWING, 600, 0, 0.20f));
    public static final ItemEntry GLOW_BERRY_CREAM_DONUT              = food("glow_berry_cream_donut", 5, 0.8f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_FROSTING_BOTTLE    = bottle("glow_berry_cream_frosting_bottle", 4, 0.4f);
    public static final ItemEntry GLOW_BERRY_CREAM_FROSTING_PIPING_BAG = pipingBag("glow_berry_cream_frosting_piping_bag", tips(null, "glow_berry_cream_frosting_ingredient"));
    public static final ItemEntry GLOW_BERRY_CREAM_MINI_WAFFLE        = fastFood("glow_berry_cream_mini_waffle", 5, 1.2f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry GLOW_BERRY_CREAM_MINI_WAFFLE_GLOW_BERRY = fastFood("glow_berry_cream_mini_waffle_glow_berry", 5, 1.2f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry GLOW_BERRY_CREAM_PASTRY             = food("glow_berry_cream_pastry", 5, 1.1f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_SWEET_ROLL         = food("glow_berry_cream_sweet_roll", 6, 0.6f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_SWEET_ROLL_GLOW_BERRY = food("glow_berry_cream_sweet_roll_glow_berry", 6, 0.6f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_CREAM_WHITE_CHOCOLATE    = fastFood("glow_berry_cream_white_chocolate", 6, 0.7f, tips(null, "glow_berry_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(SWEETENING, 600, 0, 0.25f), fx(MobEffects.GLOWING, 600, 0, 0.20f));
    public static final ItemEntry GLOW_BERRY_CUSTARD_TART             = food("glow_berry_custard_tart", 9, 1.0f, tips(null, "glow_berry_custard_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.NIGHT_VISION, 900), fx(MobEffects.GLOWING, 900, 0, 0.50f));
    public static final ItemEntry GLOW_BERRY_ICE_CREAM_BOWL           = bowlFoodCr("glow_berry_ice_cream_bowl", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_ICE_CREAM_CONE           = fastFood("glow_berry_ice_cream_cone", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_ICE_CREAM_SANDWICH       = food("glow_berry_ice_cream_sandwich", 6, 1.2f, tips(null, "glow_berry_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.REGENERATION, 600, 0, 0.25f), fx(MobEffects.GLOWING, 600, 0, 0.20f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry GLOW_BERRY_ICE_CREAM_STICK          = stickFoodCr("glow_berry_ice_cream_stick", 2, 1.2f, fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_JAM_BOTTLE               = bottle("glow_berry_jam_bottle", 4, 1.2f);
    public static final ItemEntry GLOW_BERRY_JAM_CHOCOLATE_DONUT      = food("glow_berry_jam_chocolate_donut", 6, 1.2f, tips(null, "glow_berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_JAM_DONUT                = food("glow_berry_jam_donut", 5, 0.6f, tips(null, "glow_berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_JAM_SANDWICH             = food("glow_berry_jam_sandwich", 8, 0.6f, tips(null, "glow_berry_jam_ingredient"), fx(NOURISHMENT, 1200), fx(SUGAR_RUSH, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(MobEffects.GLOWING, 900, 0, 0.35f));
    public static final ItemEntry GLOW_BERRY_JAM_TART                 = food("glow_berry_jam_tart", 6, 0.9f, tips(null, "glow_berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_JUICE_BOTTLE             = bottle("glow_berry_juice_bottle", 2, 1.2f, fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(MobEffects.GLOWING, 600, 0, 0.35f));
    public static final ItemEntry GLOW_BERRY_MILKSHAKE_BOTTLE         = bottle("glow_berry_milkshake_bottle", 5, 1.2f, fx(NOURISHMENT, 600), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_MUFFIN                   = food("glow_berry_muffin", 3, 0.8f, tips(null, "glow_berry_ingredient"), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(MobEffects.GLOWING, 600, 0, 0.35f));
    public static final ItemEntry GLOW_BERRY_PIE_SLICE                = food("glow_berry_pie_slice", 3, 0.5f, fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_POPSICLE                 = stickFood("glow_berry_popsicle", 3, 0.6f, fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(MobEffects.GLOWING, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.50f));
    public static final ItemEntry GLOW_BERRY_SHORTCAKE_SCONE          = food("glow_berry_shortcake_scone", 5, 0.9f, tips(null, "cream_frosting_ingredient", "glow_berry_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry GLOW_BERRY_TRIFLE_BOTTLE            = bottle("glow_berry_trifle_bottle", 8, 1.2f, fx(NOURISHMENT, 900), fx(MobEffects.NIGHT_VISION, 900), fx(MobEffects.GLOWING, 900, 0, 0.50f), fx(SUGAR_RUSH, 900, 0, 0.35f), fx(RESTED, 900));
    public static final ItemEntry GRAHAM_CRACKER                      = food("graham_cracker", 3, 0.7f, fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry GRAHAM_CRACKER_CHOCOLATE            = food("graham_cracker_chocolate", 5, 0.9f, tips(null, "chocolate_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f));
    public static final ItemEntry GRAHAM_CRACKER_CHOCOLATE_MARSHMALLOW = food("graham_cracker_chocolate_marshmallow", 6, 1.0f, tips(null, "chocolate_ingredient", "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f), fx(MobEffects.REGENERATION, 600, 0, 0.25f), fx(SWEET_HEART, 600, 0, 0.20f));
    public static final ItemEntry GRAHAM_CRACKER_CRUMBS               = plain("graham_cracker_crumbs");
    public static final ItemEntry GRAHAM_CRACKER_MARSHMALLOW          = food("graham_cracker_marshmallow", 4, 0.7f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f));
    public static final ItemEntry GRAHAM_CRACKER_PIE_CRUST            = food("graham_cracker_pie_crust", 5, 0.7f);
    public static final ItemEntry GRAVY_BOTTLE                        = ingredientBottle("gravy_bottle");
    public static final ItemEntry GRAY_GELATIN_DESSERT_SLICE          = fastFood("gray_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry GREEN_GELATIN_DESSERT_SLICE         = fastFood("green_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry GRILLED_CHEESE_SANDWICH             = food("grilled_cheese_sandwich", 8, 0.8f, fx(NOURISHMENT, 1200), fx(SATIATED_SHIELD, 900));
    public static final ItemEntry GROUND_BEEF                         = plain("ground_beef");
    public static final ItemEntry GROUND_CHICKEN                      = plain("ground_chicken");
    public static final ItemEntry GROUND_MUSHROOM                     = plain("ground_mushroom");
    public static final ItemEntry GROUND_MUTTON                       = plain("ground_mutton");
    public static final ItemEntry GROUND_PORK                         = plain("ground_pork");
    public static final ItemEntry GROUND_RABBIT                       = plain("ground_rabbit");
    public static final ItemEntry GROUND_SAUSAGE                      = plain("ground_sausage");
    public static final ItemEntry GYRO_MEAT_SLICE                     = food("gyro_meat_slice", 5, 0.6f);
}

@SuppressWarnings("unused")
class ItemRegistryH extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry HAMBURGER                           = food("hamburger", 9, 0.7f, fx(NOURISHMENT, 1200), fx(MobEffects.DAMAGE_BOOST, 900));
    public static final ItemEntry HAMBURGER_BACON                     = food("hamburger_bacon", 11, 0.9f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(RAGING, 1200));
    public static final ItemEntry HAMBURGER_BACON_LETTUCE             = food("hamburger_bacon_lettuce", 11, 0.9f, tips(null, "bacon_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(RAGING, 1200), fx(REFRESHING, 1200, 0, 0.50f));
    public static final ItemEntry HAMBURGER_BACON_LETTUCE_TOMATO      = food("hamburger_bacon_lettuce_tomato", 11, 0.9f, tips(null, "bacon_ingredient", "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(RAGING, 1200), fx(REFRESHING, 1200, 0, 0.50f), fx(RECOVERING, 1200, 0, 0.35f));
    public static final ItemEntry HAMBURGER_CRIMSON_FUNGUS            = food("hamburger_crimson_fungus", 10, 0.8f, tips(null, "crimson_fungus_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(MobEffects.FIRE_RESISTANCE, 1200));
    public static final ItemEntry HAMBURGER_LETTUCE                   = food("hamburger_lettuce", 10, 0.7f, tips(null, "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REFRESHING, 1200));
    public static final ItemEntry HAMBURGER_LETTUCE_TOMATO            = food("hamburger_lettuce_tomato", 11, 0.7f, tips(null, "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REFRESHING, 1200), fx(RECOVERING, 1200, 0, 0.50f));
    public static final ItemEntry HAMBURGER_ONION                     = food("hamburger_onion", 10, 0.7f, tips(null, "onion_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REPULSION, 1200));
    public static final ItemEntry HAMBURGER_ONION_BACON               = food("hamburger_onion_bacon", 11, 0.9f, tips(null, "onion_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REPULSION, 1200), fx(RAGING, 1200, 0, 0.50f));
    public static final ItemEntry HAMBURGER_ONION_BACON_LETTUCE       = food("hamburger_onion_bacon_lettuce", 11, 0.9f, tips(null, "onion_ingredient", "bacon_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REPULSION, 1200), fx(RAGING, 1200, 0, 0.50f), fx(REFRESHING, 1200, 0, 0.35f));
    public static final ItemEntry HAMBURGER_ONION_LETTUCE             = food("hamburger_onion_lettuce", 11, 0.7f, tips(null, "onion_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REPULSION, 1200), fx(REFRESHING, 1200, 0, 0.50f));
    public static final ItemEntry HAMBURGER_TOMATO                    = food("hamburger_tomato", 10, 0.7f, tips(null, "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(RECOVERING, 1200));
    public static final ItemEntry HAMBURGER_WARPED_FUNGUS             = food("hamburger_warped_fungus", 10, 0.8f, tips(null, "warped_fungus_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(MobEffects.SLOW_FALLING, 1200));
    public static final ItemEntry HASH_BROWNS                         = food("hash_browns", 4, 0.6f, fx(VIGOR, 600));
    public static final ItemEntry HASH_BROWNS_PLATE                   = bowlFood("hash_browns_plate", 5, 0.6f, fx(NOURISHMENT, 600));
    public static final ItemEntry HASH_BROWNS_PLATE_FRIED_EGG         = bowlFood("hash_browns_plate_fried_egg", 7, 0.6f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f));
    public static final ItemEntry HEAVY_CREAM_BOTTLE                  = ingredientBottle("heavy_cream_bottle");
    public static final ItemEntry HOLLOW_CHOCOLATE                    = fastFood("hollow_chocolate", 3, 0.3f, fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry HOLLOW_DARK_CHOCOLATE               = fastFood("hollow_dark_chocolate", 4, 0.4f, fx(NOURISHMENT, 600), fx(STIMULATION, 600, 0, 0.50f));
    public static final ItemEntry HOLLOW_WHITE_CHOCOLATE              = fastFood("hollow_white_chocolate", 3, 0.4f, fx(SWEETENING, 600, 0, 0.50f));
    public static final ItemEntry HONEYCOMB_CANDY_STICK               = stickFood("honeycomb_candy_stick", 2, 2.5f, fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry HONEYED_APPLE_SLICE                 = fastFood("honeyed_apple_slice", 4, 0.5f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f));
    public static final ItemEntry HONEYED_BERRIES                     = food("honeyed_berries", 7, 0.9f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.REGENERATION, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry HONEYED_BISCUIT                     = food("honeyed_biscuit", 6, 0.7f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry HONEYED_CHOCOLATE_CUPCAKE           = fastFood("honeyed_chocolate_cupcake", 4, 1.2f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f));
    public static final ItemEntry HONEYED_CHOCOLATE_DONUT             = food("honeyed_chocolate_donut", 4, 1.2f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f));
    public static final ItemEntry HONEYED_CHOCOLATE_PASTRY            = food("honeyed_chocolate_pastry", 9, 0.9f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.REGENERATION, 900), fx(SUGAR_RUSH, 900, 0, 0.50f), fx(SWEET_HEART, 900, 0, 0.35f));
    public static final ItemEntry HONEYED_CHOCOLATE_SWEET_ROLL        = food("honeyed_chocolate_sweet_roll", 7, 0.6f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.REGENERATION, 900), fx(SUGAR_RUSH, 900, 0, 0.50f), fx(SWEET_HEART, 900, 0, 0.35f));
    public static final ItemEntry HONEYED_CUPCAKE                     = fastFood("honeyed_cupcake", 4, 1.0f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry HONEYED_DONUT                       = food("honeyed_donut", 3, 0.7f, tips(null, "honey_ingredient"), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry HONEYED_MINI_WAFFLE                 = fastFood("honeyed_mini_waffle", 3, 1.2f, tips(null, "honey_ingredient"), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(MobEffects.LUCK, 600, 0, 0.50f));
    public static final ItemEntry HONEYED_MUFFIN                      = fastFood("honeyed_muffin", 4, 0.8f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry HONEYED_PASTRY                      = food("honeyed_pastry", 3, 0.7f, tips(null, "honey_ingredient"), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry HONEYED_PRETZEL_STICK               = fastFood("honeyed_pretzel_stick", 4, 0.4f, tips(null, "honey_ingredient"), fx(MobEffects.REGENERATION, 600), fx(SWEET_HEART, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600));
    public static final ItemEntry HONEYED_SWEET_ROLL                  = food("honeyed_sweet_roll", 6, 0.5f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry HONEYED_TOAST                       = food("honeyed_toast", 5, 0.9f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry HONEY_SANDWICH                      = fastFood("honey_sandwich", 6, 0.6f, fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry HOT_CHOCOLATE_BOTTLE                = bottle("hot_chocolate_bottle", 8, 1.1f, fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry HOT_DARK_CHOCOLATE_BOTTLE           = bottle("hot_dark_chocolate_bottle", 8, 1.1f, fx(NOURISHMENT, 900), fx(STIMULATION, 900));
    public static final ItemEntry HOT_DOG                             = food("hot_dog", 6, 0.7f, fx(NOURISHMENT, 600), fx(COMBUSTION, 600, 0, 0.50f));
    public static final ItemEntry HOT_DOG_BACON                       = food("hot_dog_bacon", 7, 0.9f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(RAGING, 900, 0, 0.50f));
    public static final ItemEntry HOT_DOG_CHEESE                      = food("hot_dog_cheese", 7, 0.8f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f));
    public static final ItemEntry HOT_DOG_CHEESE_BACON                = food("hot_dog_cheese_bacon", 8, 0.9f, tips(null, "cheese_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(RAGING, 900, 0, 0.35f));
    public static final ItemEntry HOT_DOG_CHEESE_ONION                = food("hot_dog_cheese_onion", 8, 0.8f, tips(null, "cheese_ingredient", "onion_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(REPULSION, 900, 0, 0.35f));
    public static final ItemEntry HOT_DOG_CHEESE_ONION_BACON          = food("hot_dog_cheese_onion_bacon", 9, 0.8f, tips(null, "cheese_ingredient", "onion_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(REPULSION, 900, 0, 0.35f), fx(RAGING, 900, 0, 0.25f));
    public static final ItemEntry HOT_DOG_ONION                       = food("hot_dog_onion", 7, 0.8f, tips(null, "onion_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(REPULSION, 900, 0, 0.50f));
    public static final ItemEntry HOT_DOG_ONION_BACON                 = food("hot_dog_onion_bacon", 8, 0.8f, tips(null, "onion_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(REPULSION, 900, 0, 0.50f), fx(RAGING, 900, 0, 0.35f));
    public static final ItemEntry HOT_WHITE_CHOCOLATE_BOTTLE          = bottle("hot_white_chocolate_bottle", 8, 1.0f, fx(NOURISHMENT, 900), fx(SWEETENING, 900));
}

@SuppressWarnings("unused")
class ItemRegistryI extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry ICE_CREAM_BOWL                      = bowlFoodCr("ice_cream_bowl", 4, 1.1f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f));
    public static final ItemEntry ICE_CREAM_CONE                      = fastFood("ice_cream_cone", 3, 1.2f, fx(TUNDRA_STRIDER, 600, 0, 0.50f));
    public static final ItemEntry ICE_CREAM_SANDWICH                  = food("ice_cream_sandwich", 6, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f));
    public static final ItemEntry ICE_CREAM_SANDWICH_NEAPOLITAN       = food("ice_cream_sandwich_neapolitan", 7, 0.9f, tips(null, "chocolate_ice_cream_ingredient", "ice_cream_ingredient", "berry_ice_cream_ingredient"), fx(NOURISHMENT, 900), fx(TUNDRA_STRIDER, 900), fx(SUGAR_RUSH, 900, 0, 0.50f), fx(SWEET_HEART, 900, 0, 0.35f), fx(MobEffects.REGENERATION, 900, 0, 0.25f));
    public static final ItemEntry ICE_CREAM_STICK                     = stickFoodCr("ice_cream_stick", 2, 1.1f, fx(TUNDRA_STRIDER, 600, 0, 0.50f));
}

@SuppressWarnings("unused")
class ItemRegistryJ extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry JERKY_POWDER                        = plain("jerky_powder");
}

@SuppressWarnings("unused")
class ItemRegistryK extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry KELP_ROLL_BEETROOT                  = food("kelp_roll_beetroot", 12, 0.6f, tips(null, "beetroot_ingredient"), fx(NOURISHMENT, 2400), fx(BALANCED, 1200), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f));
    public static final ItemEntry KELP_ROLL_BROWN_MUSHROOM            = food("kelp_roll_brown_mushroom", 12, 0.5f, tips(null, "brown_mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.50f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.35f), fx(SUSTENANCE, 1200, 0, 0.25f));
    public static final ItemEntry KELP_ROLL_CRIMSON_FUNGUS            = food("kelp_roll_crimson_fungus", 12, 0.6f, tips(null, "crimson_fungus_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.FIRE_RESISTANCE, 1200), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f));
    public static final ItemEntry KELP_ROLL_FISH                      = food("kelp_roll_fish", 12, 0.6f, tips(null, "fish_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200), fx(SUSTENANCE, 1200, 0, 0.50f));
    public static final ItemEntry KELP_ROLL_LETTUCE                   = food("kelp_roll_lettuce", 12, 0.6f, tips(null, "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(REFRESHING, 1200), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f));
    public static final ItemEntry KELP_ROLL_ONION                     = food("kelp_roll_onion", 12, 0.6f, tips(null, "onion_ingredient"), fx(NOURISHMENT, 2400), fx(REPULSION, 1200), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f));
    public static final ItemEntry KELP_ROLL_RED_MUSHROOM              = food("kelp_roll_red_mushroom", 12, 0.5f, tips(null, "red_mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.50f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.35f), fx(SUSTENANCE, 1200, 0, 0.25f));
    public static final ItemEntry KELP_ROLL_RICE                      = food("kelp_roll_rice", 11, 0.7f, tips(null, "rice_ingredient"), fx(NOURISHMENT, 2400), fx(SUSTENANCE, 1200), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.50f));
    public static final ItemEntry KELP_ROLL_SLICE_BEETROOT            = food("kelp_roll_slice_beetroot", 6, 0.6f, tips(null, "beetroot_ingredient"), fx(NOURISHMENT, 600), fx(BALANCED, 600, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.35f), fx(SUSTENANCE, 600, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.20f));
    public static final ItemEntry KELP_ROLL_SLICE_BROWN_MUSHROOM      = food("kelp_roll_slice_brown_mushroom", 6, 0.5f, tips(null, "brown_mushroom_ingredient"), fx(NOURISHMENT, 600), fx(FORTUNE, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.25f), fx(SUSTENANCE, 600, 0, 0.20f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.20f));
    public static final ItemEntry KELP_ROLL_SLICE_CRIMSON_FUNGUS      = food("kelp_roll_slice_crimson_fungus", 6, 0.6f, tips(null, "crimson_fungus_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.FIRE_RESISTANCE, 600, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.35f), fx(SUSTENANCE, 600, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.20f));
    public static final ItemEntry KELP_ROLL_SLICE_FISH                = food("kelp_roll_slice_fish", 6, 0.7f, tips(null, "fish_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.WATER_BREATHING, 600, 0, 0.50f), fx(SUSTENANCE, 600, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.25f));
    public static final ItemEntry KELP_ROLL_SLICE_LETTUCE             = food("kelp_roll_slice_lettuce", 6, 0.6f, tips(null, "lettuce_ingredient"), fx(NOURISHMENT, 600), fx(REFRESHING, 600, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.35f), fx(SUSTENANCE, 600, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.20f));
    public static final ItemEntry KELP_ROLL_SLICE_ONION               = food("kelp_roll_slice_onion", 6, 0.6f, tips(null, "onion_ingredient"), fx(NOURISHMENT, 600), fx(REPULSION, 600, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.35f), fx(SUSTENANCE, 600, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.20f));
    public static final ItemEntry KELP_ROLL_SLICE_RED_MUSHROOM        = food("kelp_roll_slice_red_mushroom", 6, 0.5f, tips(null, "red_mushroom_ingredient"), fx(NOURISHMENT, 600), fx(FORTUNE, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.25f), fx(SUSTENANCE, 600, 0, 0.20f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.20f));
    public static final ItemEntry KELP_ROLL_SLICE_RICE                = food("kelp_roll_slice_rice", 5, 0.6f, tips(null, "rice_ingredient"), fx(NOURISHMENT, 600), fx(SUSTENANCE, 600, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.25f));
    public static final ItemEntry KELP_ROLL_SLICE_TOMATO              = food("kelp_roll_slice_tomato", 6, 0.6f, tips(null, "tomato_ingredient"), fx(NOURISHMENT, 600), fx(RECOVERING, 600, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.35f), fx(SUSTENANCE, 600, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.20f));
    public static final ItemEntry KELP_ROLL_SLICE_WARPED_FUNGUS       = food("kelp_roll_slice_warped_fungus", 6, 0.6f, tips(null, "warped_fungus_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.SLOW_FALLING, 600, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.35f), fx(SUSTENANCE, 600, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 600, 0, 0.20f));
    public static final ItemEntry KELP_ROLL_TOMATO                    = food("kelp_roll_tomato", 12, 0.6f, tips(null, "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(RECOVERING, 1200), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f));
    public static final ItemEntry KELP_ROLL_WARPED_FUNGUS             = food("kelp_roll_warped_fungus", 12, 0.6f, tips(null, "warped_fungus_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.SLOW_FALLING, 1200), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f));
    public static final ItemEntry KELP_SOUP_BOWL                      = bowlFoodCr("kelp_soup_bowl", 9, 0.6f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(REPULSION, 900, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.25f));
    public static final ItemEntry KELP_SOUP_BOWL_FRIED_EGG            = bowlFood("kelp_soup_bowl_fried_egg", 10, 0.7f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(BONDING, 1200), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.50f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.35f), fx(REPULSION, 1200, 0, 0.25f));
}

@SuppressWarnings("unused")
class ItemRegistryL extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry LEATHER_SOUP_BOWL                   = bowlFoodCr("leather_soup_bowl", 3, 0.6f);
    public static final ItemEntry LIGHT_BLUE_GELATIN_DESSERT_SLICE    = fastFood("light_blue_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry LIGHT_GRAY_GELATIN_DESSERT_SLICE    = fastFood("light_gray_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry LIME_GELATIN_DESSERT_SLICE          = fastFood("lime_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
}

@SuppressWarnings("unused")
class ItemRegistryM extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry MACARONI                            = food("macaroni", 4, 0.2f, fx(NOURISHMENT, 600));
    public static final ItemEntry MACARONI_BOWL                       = bowlFood("macaroni_bowl", 4, 0.2f, fx(NOURISHMENT, 600));
    public static final ItemEntry MACARONI_BOWL_BACON                 = bowlFood("macaroni_bowl_bacon", 8, 0.4f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(RAGING, 900, 0, 0.50f));
    public static final ItemEntry MACARONI_BOWL_CHEESE                = bowlFood("macaroni_bowl_cheese", 7, 0.4f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f));
    public static final ItemEntry MACARONI_BOWL_CHEESE_BACON          = bowlFood("macaroni_bowl_cheese_bacon", 9, 0.4f, tips(null, "cheese_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(RAGING, 900, 0, 0.35f));
    public static final ItemEntry MACARONI_BOWL_CHEESE_MUSHROOM       = bowlFood("macaroni_bowl_cheese_mushroom", 8, 0.4f, tips(null, "cheese_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f));
    public static final ItemEntry MACARONI_BOWL_CHEESE_SAUSAGE        = bowlFood("macaroni_bowl_cheese_sausage", 10, 0.4f, tips(null, "cheese_ingredient", "sausage_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(SATIATED_SHIELD, 1200), fx(COMBUSTION, 1200, 0, 0.50f));
    public static final ItemEntry MACARONI_BOWL_CHEESE_TOMATO         = bowlFood("macaroni_bowl_cheese_tomato", 8, 0.4f, tips(null, "cheese_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(RECOVERING, 900, 0, 0.35f));
    public static final ItemEntry MACARONI_BOWL_SAUSAGE               = bowlFood("macaroni_bowl_sausage", 9, 0.4f, tips(null, "sausage_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(COMBUSTION, 900, 0, 0.50f));
    public static final ItemEntry MAGENTA_GELATIN_DESSERT_SLICE       = fastFood("magenta_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry MAGMA_CREAM_MARSHMALLOW             = fastFood("magma_cream_marshmallow", 2, 0.2f, fx(WARMTH, 600, 0, 0.50f), fx(MobEffects.FIRE_RESISTANCE, 600, 0, 0.50f));
    public static final ItemEntry MAGMA_CREAM_MARSHMALLOW_STICK       = stickFood("magma_cream_marshmallow_stick", 2, 0.4f, fx(WARMTH, 600, 0, 0.50f), fx(MobEffects.FIRE_RESISTANCE, 600, 0, 0.50f));
    public static final ItemEntry MARSHMALLOW                         = fastFood("marshmallow", 2, 0.2f, fx(WARMTH, 600, 0, 0.50f));
    public static final ItemEntry MARSHMALLOW_BUTTERSCOTCH_FUDGE      = food("marshmallow_butterscotch_fudge", 4, 0.6f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(CHARISMA, 600, 0, 0.25f));
    public static final ItemEntry MARSHMALLOW_CARAMEL_FUDGE           = food("marshmallow_caramel_fudge", 5, 0.6f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.25f));
    public static final ItemEntry MARSHMALLOW_CHOCOLATE               = fastFood("marshmallow_chocolate", 6, 0.6f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry MARSHMALLOW_CHOCOLATE_FUDGE         = food("marshmallow_chocolate_fudge", 4, 0.6f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry MARSHMALLOW_DARK_CHOCOLATE          = fastFood("marshmallow_dark_chocolate", 6, 0.8f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(STIMULATION, 600, 0, 0.35f));
    public static final ItemEntry MARSHMALLOW_DARK_CHOCOLATE_FUDGE    = food("marshmallow_dark_chocolate_fudge", 4, 0.5f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(STIMULATION, 600, 0, 0.35f), fx(SUGAR_RUSH, 600, 0, 0.25f));
    public static final ItemEntry MARSHMALLOW_HOT_CHOCOLATE_BOTTLE    = bottle("marshmallow_hot_chocolate_bottle", 8, 1.2f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 900), fx(WARMTH, 900), fx(SUGAR_RUSH, 900, 0, 0.50f));
    public static final ItemEntry MARSHMALLOW_HOT_DARK_CHOCOLATE_BOTTLE = bottle("marshmallow_hot_dark_chocolate_bottle", 8, 1.2f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 900), fx(WARMTH, 900), fx(STIMULATION, 900, 0, 0.50f));
    public static final ItemEntry MARSHMALLOW_HOT_WHITE_CHOCOLATE_BOTTLE = bottle("marshmallow_hot_white_chocolate_bottle", 8, 1.2f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 900), fx(WARMTH, 900), fx(SWEETENING, 900, 0, 0.50f));
    public static final ItemEntry MARSHMALLOW_STICK                   = stickFood("marshmallow_stick", 3, 0.2f, fx(WARMTH, 600, 0, 0.50f));
    public static final ItemEntry MARSHMALLOW_TOFFEE_FUDGE            = food("marshmallow_toffee_fudge", 4, 0.7f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.25f));
    public static final ItemEntry MARSHMALLOW_WHITE_CHOCOLATE         = fastFood("marshmallow_white_chocolate", 6, 0.7f, tips(null, "marshmallow_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry MARSHMALLOW_WHITE_CHOCOLATE_FUDGE   = food("marshmallow_white_chocolate_fudge", 3, 0.7f, tips(null, "marshmallow_ingredient"), fx(SWEETENING, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f), fx(WARMTH, 600, 0, 0.25f));
    public static final ItemEntry MASHED_POTATOES_BOWL                = bowlFood("mashed_potatoes_bowl", 7, 0.8f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f));
    public static final ItemEntry MASHED_POTATOES_BOWL_BACON          = bowlFood("mashed_potatoes_bowl_bacon", 9, 1.0f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(RAGING, 900, 0, 0.35f));
    public static final ItemEntry MASHED_POTATOES_BOWL_CHEESE         = bowlFood("mashed_potatoes_bowl_cheese", 9, 1.0f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(SATIATED_SHIELD, 900, 0, 0.35f));
    public static final ItemEntry MASHED_POTATOES_BOWL_GRAVY          = bowlFood("mashed_potatoes_bowl_gravy", 10, 0.7f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f));
    public static final ItemEntry MASHED_POTATOES_BOWL_MUSHROOM       = bowlFood("mashed_potatoes_bowl_mushroom", 8, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f));
    public static final ItemEntry MASHED_POTATOES_BOWL_ONION          = bowlFood("mashed_potatoes_bowl_onion", 8, 0.8f, tips(null, "onion_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(REPULSION, 900, 0, 0.35f));
    public static final ItemEntry MASHED_POTATOES_BOWL_SAUSAGE        = bowlFood("mashed_potatoes_bowl_sausage", 10, 0.9f, tips(null, "sausage_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(COMBUSTION, 1200, 0, 0.50f));
    public static final ItemEntry MASHED_POTATOES_BOWL_SOUR_CREAM     = bowlFood("mashed_potatoes_bowl_sour_cream", 8, 1.1f, tips(null, "sour_cream_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(ASTRINGENT, 900, 0, 0.35f));
    public static final ItemEntry MASHED_POTATOES_PLATE               = bowlFood("mashed_potatoes_plate", 7, 0.8f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f));
    public static final ItemEntry MASHED_POTATOES_PLATE_CARROT        = bowlFood("mashed_potatoes_plate_carrot", 8, 0.9f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f));
    public static final ItemEntry MASHED_POTATOES_PLATE_FRIED_EGG     = bowlFood("mashed_potatoes_plate_fried_egg", 9, 0.7f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(BONDING, 900, 0, 0.35f));
    public static final ItemEntry MASHED_POTATOES_PLATE_GRAVY         = bowlFood("mashed_potatoes_plate_gravy", 9, 0.8f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(STOUT_HEART, 900, 0, 0.35f));
    public static final ItemEntry MASHED_POTATOES_PLATE_GRAVY_CARROT  = bowlFood("mashed_potatoes_plate_gravy_carrot", 10, 0.8f, tips(null, "gravy_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f));
    public static final ItemEntry MASHED_POTATOES_PLATE_GRAVY_FRIED_EGG = bowlFood("mashed_potatoes_plate_gravy_fried_egg", 11, 0.6f, tips(null, "gravy_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(BONDING, 1200, 0, 0.35f));
    public static final ItemEntry MASHED_POTATOES_PLATE_GRAVY_MUSHROOM = bowlFood("mashed_potatoes_plate_gravy_mushroom", 10, 0.7f, tips(null, "gravy_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(FORTUNE, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f));
    public static final ItemEntry MASHED_POTATOES_PLATE_MUSHROOM      = bowlFood("mashed_potatoes_plate_mushroom", 8, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f));
    public static final ItemEntry MEAT_PIE_FILLING                    = plain("meat_pie_filling");
    public static final ItemEntry MEAT_PIE_SLICE                      = food("meat_pie_slice", 5, 0.7f, fx(NOURISHMENT, 600), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(REPULSION, 600, 0, 0.35f), fx(VIGOR, 600, 0, 0.25f), fx(COMBUSTION, 600, 0, 0.20f));
    public static final ItemEntry MELON_CREAM_CAKE_SLICE              = food("melon_cream_cake_slice", 2, 0.5f, tips(null, "melon_cream_frosting_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_CREAM_CHOCOLATE               = fastFood("melon_cream_chocolate", 6, 0.6f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_CREAM_CHOCOLATE_CUPCAKE       = fastFood("melon_cream_chocolate_cupcake", 5, 1.2f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_CREAM_CHOCOLATE_DONUT         = food("melon_cream_chocolate_donut", 6, 1.0f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_CREAM_CHOCOLATE_PASTRY        = food("melon_cream_chocolate_pastry", 9, 0.9f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.REGENERATION, 900, 0, 0.50f));
    public static final ItemEntry MELON_CREAM_CHOCOLATE_SWEET_ROLL    = food("melon_cream_chocolate_sweet_roll", 7, 0.7f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.REGENERATION, 900, 0, 0.50f));
    public static final ItemEntry MELON_CREAM_CUPCAKE                 = fastFood("melon_cream_cupcake", 5, 1.2f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_CREAM_DARK_CHOCOLATE          = fastFood("melon_cream_dark_chocolate", 6, 0.8f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f), fx(STIMULATION, 600, 0, 0.25f));
    public static final ItemEntry MELON_CREAM_DONUT                   = food("melon_cream_donut", 5, 0.7f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_CREAM_FROSTING_BOTTLE         = bottle("melon_cream_frosting_bottle", 4, 0.4f);
    public static final ItemEntry MELON_CREAM_FROSTING_PIPING_BAG     = pipingBag("melon_cream_frosting_piping_bag", tips(null, "melon_cream_frosting_ingredient"));
    public static final ItemEntry MELON_CREAM_MINI_WAFFLE             = fastFood("melon_cream_mini_waffle", 5, 1.2f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry MELON_CREAM_PASTRY                  = food("melon_cream_pastry", 5, 0.9f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_CREAM_SWEET_ROLL              = food("melon_cream_sweet_roll", 6, 0.7f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_CREAM_WHITE_CHOCOLATE         = food("melon_cream_white_chocolate", 7, 0.6f, tips(null, "melon_cream_frosting_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.REGENERATION, 900, 0, 0.50f), fx(SWEETENING, 900, 0, 0.35f));
    public static final ItemEntry MELON_CUSTARD_BOTTLE                = bottle("melon_custard_bottle", 8, 0.8f, fx(NOURISHMENT, 900), fx(MobEffects.REGENERATION, 900));
    public static final ItemEntry MELON_CUSTARD_TART                  = food("melon_custard_tart", 9, 0.9f, tips(null, "melon_custard_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.REGENERATION, 900));
    public static final ItemEntry MELON_ICE_CREAM_BOWL                = bowlFoodCr("melon_ice_cream_bowl", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_ICE_CREAM_CONE                = fastFood("melon_ice_cream_cone", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_ICE_CREAM_SANDWICH            = food("melon_ice_cream_sandwich", 6, 1.2f, tips(null, "melon_ice_cream_ingredient"), fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f), fx(SWEET_HEART, 600, 0, 0.25f));
    public static final ItemEntry MELON_ICE_CREAM_STICK               = stickFoodCr("melon_ice_cream_stick", 2, 1.2f, fx(TUNDRA_STRIDER, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_JAM_BOTTLE                    = bottle("melon_jam_bottle", 4, 1.2f);
    public static final ItemEntry MELON_JAM_CHOCOLATE_DONUT           = food("melon_jam_chocolate_donut", 6, 1.2f, tips(null, "melon_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_JAM_DONUT                     = food("melon_jam_donut", 5, 0.6f, tips(null, "melon_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_JAM_SANDWICH                  = fastFood("melon_jam_sandwich", 6, 0.9f, tips(null, "melon_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_JAM_TART                      = food("melon_jam_tart", 6, 0.9f, tips(null, "melon_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry MELON_MILKSHAKE_BOTTLE              = bottle("melon_milkshake_bottle", 5, 1.2f, fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f));
    public static final ItemEntry MELON_TRIFLE_BOTTLE                 = bottle("melon_trifle_bottle", 8, 1.2f, fx(NOURISHMENT, 900), fx(MobEffects.REGENERATION, 900), fx(SUGAR_RUSH, 900, 0, 0.50f), fx(RESTED, 900));
    public static final ItemEntry MERINGUE_BOWL                       = ingredientBowl("meringue_bowl");
    public static final ItemEntry MERINGUE_COOKIE                     = food("meringue_cookie", 2, 0.4f, fx(BONDING, 600, 0, 0.50f));
    public static final ItemEntry MILKSHAKE_BOTTLE                    = bottle("milkshake_bottle", 4, 1.2f, fx(NOURISHMENT, 600), fx(TUNDRA_STRIDER, 600, 0, 0.50f));
    public static final ItemEntry MILK_POWDER                         = plain("milk_powder");
    public static final ItemEntry MINI_CHOCOLATE_GRAHAM_CRACKER_PIE_CRUST = food("mini_chocolate_graham_cracker_pie_crust", 5, 0.9f);
    public static final ItemEntry MINI_CHOCOLATE_PIE_GRAHAM_CRACKER   = food("mini_chocolate_pie_graham_cracker", 7, 1.0f, tips(null, "graham_cracker_pie_crust_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry MINI_COOKIE_CREAM_PIE               = food("mini_cookie_cream_pie", 8, 0.9f, fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(CHARISMA, 900, 0, 0.50f));
    public static final ItemEntry MINI_CREAM_PIE_CHOCOLATE_GRAHAM_CRACKER = food("mini_cream_pie_chocolate_graham_cracker", 8, 0.9f, tips(null, "chocolate_graham_cracker_pie_crust_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900));
    public static final ItemEntry MINI_CREAM_PIE_GRAHAM_CRACKER       = food("mini_cream_pie_graham_cracker", 7, 0.7f, tips(null, "graham_cracker_pie_crust_ingredient"), fx(NOURISHMENT, 900));
    public static final ItemEntry MINI_GRAHAM_CRACKER_PIE_CRUST       = food("mini_graham_cracker_pie_crust", 5, 0.8f);
    public static final ItemEntry MINI_SMORES_PIE                     = food("mini_smores_pie", 8, 1.1f, fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(WARMTH, 900, 0, 0.50f));
    public static final ItemEntry MINI_WAFFLE                         = fastFood("mini_waffle", 1, 1.2f, fx(MobEffects.LUCK, 600, 0, 0.50f));
    public static final ItemEntry MIXED_SALAD_BEETROOT_CARROT         = food("mixed_salad_beetroot_carrot", 6, 0.7f, tips(null, "beetroot_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 600), fx(BALANCED, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(FARMERS_BLESSING, 600));
    public static final ItemEntry MIXED_SALAD_PLATE                   = bowlFood("mixed_salad_plate", 6, 0.7f, fx(NOURISHMENT, 600), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(BALANCED, 600, 0, 0.35f), fx(FARMERS_BLESSING, 600));
    public static final ItemEntry MIXED_SALAD_PLATE_MASHED_POTATOES   = bowlFood("mixed_salad_plate_mashed_potatoes", 11, 0.8f, fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f), fx(BALANCED, 1200, 0, 0.35f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry MIXED_SALAD_PLATE_MASHED_POTATOES_CARROT = bowlFood("mixed_salad_plate_mashed_potatoes_carrot", 12, 0.8f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f), fx(BALANCED, 1200, 0, 0.35f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry MIXED_SALAD_PLATE_MASHED_POTATOES_FRIED_EGG = bowlFood("mixed_salad_plate_mashed_potatoes_fried_egg", 12, 0.8f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(BONDING, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(BALANCED, 1200, 0, 0.25f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry MIXED_SALAD_PLATE_MASHED_POTATOES_GRAVY = bowlFood("mixed_salad_plate_mashed_potatoes_gravy", 12, 0.8f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(BALANCED, 1200, 0, 0.25f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry MIXED_SALAD_PLATE_MASHED_POTATOES_GRAVY_CARROT = bowlFood("mixed_salad_plate_mashed_potatoes_gravy_carrot", 16, 0.6f, tips(null, "gravy_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATION, 1800), fx(VIGOR, 1800), fx(STOUT_HEART, 1800, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1800, 0, 0.35f), fx(BALANCED, 1800, 0, 0.25f), fx(FARMERS_BLESSING, 1800));
    public static final ItemEntry MIXED_SALAD_PLATE_MASHED_POTATOES_GRAVY_FRIED_EGG = bowlFood("mixed_salad_plate_mashed_potatoes_gravy_fried_egg", 16, 0.6f, tips(null, "gravy_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATION, 1800), fx(VIGOR, 1800), fx(STOUT_HEART, 1800, 0, 0.50f), fx(BONDING, 1800, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1800, 0, 0.25f), fx(BALANCED, 1800, 0, 0.20f), fx(FARMERS_BLESSING, 1800));
    public static final ItemEntry MIXED_SALAD_PLATE_MASHED_POTATOES_GRAVY_MUSHROOM = bowlFood("mixed_salad_plate_mashed_potatoes_gravy_mushroom", 16, 0.6f, tips(null, "gravy_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATION, 1800), fx(VIGOR, 1800), fx(STOUT_HEART, 1800, 0, 0.50f), fx(FORTUNE, 1800, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1800, 0, 0.25f), fx(BALANCED, 1800, 0, 0.20f), fx(FARMERS_BLESSING, 1800));
    public static final ItemEntry MIXED_SALAD_PLATE_MASHED_POTATOES_MUSHROOM = bowlFood("mixed_salad_plate_mashed_potatoes_mushroom", 12, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(FORTUNE, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(BALANCED, 1200, 0, 0.25f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry MIXED_SALAD_PLATE_RICE              = bowlFood("mixed_salad_plate_rice", 9, 0.6f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SUSTENANCE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(BALANCED, 900, 0, 0.25f), fx(FARMERS_BLESSING, 900));
    public static final ItemEntry MIXED_SALAD_PLATE_RICE_CARROT       = bowlFood("mixed_salad_plate_rice_carrot", 10, 0.7f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MobEffects.NIGHT_VISION, 1200), fx(SUSTENANCE, 1200, 0, 0.50f), fx(BALANCED, 1200, 0, 0.35f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry MIXED_SALAD_PLATE_RICE_FRIED_EGG    = bowlFood("mixed_salad_plate_rice_fried_egg", 10, 0.7f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(BONDING, 1200), fx(SUSTENANCE, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(BALANCED, 1200, 0, 0.25f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry MIXED_SALAD_PLATE_RICE_MUSHROOM     = bowlFood("mixed_salad_plate_rice_mushroom", 10, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f), fx(BALANCED, 1200, 0, 0.25f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry MOLASSES_BOTTLE                     = ingredientBottle("molasses_bottle");
    public static final ItemEntry MOZZARELLA_STICKS                   = food("mozzarella_sticks", 5, 0.7f, fx(SATIATED_SHIELD, 600));
    public static final ItemEntry MUFFIN_BASE                         = fastFood("muffin_base", 3, 0.7f);
    public static final ItemEntry MUSHROOM_BACON_PIZZA_SLICE          = food("mushroom_bacon_pizza_slice", 7, 0.7f, tips(null, "mushroom_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(FORTUNE, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(RAGING, 900, 0, 0.35f), fx(WARMTH, 900, 0, 0.25f), fx(RECOVERING, 900, 0, 0.20f), fx(SATIATED_SHIELD, 900, 0, 0.20f), fx(MobEffects.HEALTH_BOOST, 900, 0, 0.20f));
    public static final ItemEntry MUSHROOM_BURRITO_RICE               = food("mushroom_burrito_rice", 10, 0.8f, tips(null, "mushroom_ingredient", "rice_ingredient"), fx(NOURISHMENT, 2400), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200), fx(SUSTENANCE, 1200, 0, 0.50f));
    public static final ItemEntry MUSHROOM_CALZONE                    = fastFood("mushroom_calzone", 6, 0.4f, tips(null, "cheese_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 600), fx(FORTUNE, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(SATIATED_SHIELD, 600, 0, 0.25f));
    public static final ItemEntry MUSHROOM_CREAM_SOUP_BOWL            = bowlFoodCr("mushroom_cream_soup_bowl", 7, 0.7f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f));
    public static final ItemEntry MUSHROOM_CREAM_SOUP_BOWL_BACON      = bowlFood("mushroom_cream_soup_bowl_bacon", 9, 1.0f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(RAGING, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f));
    public static final ItemEntry MUSHROOM_CREAM_SOUP_BOWL_CHEESE     = bowlFood("mushroom_cream_soup_bowl_cheese", 9, 0.9f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f));
    public static final ItemEntry MUSHROOM_CREAM_SOUP_BOWL_CROUTONS   = bowlFood("mushroom_cream_soup_bowl_croutons", 8, 0.7f, tips(null, "croutons_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MINING, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f));
    public static final ItemEntry MUSHROOM_CREAM_SOUP_BOWL_SOUR_CREAM = bowlFood("mushroom_cream_soup_bowl_sour_cream", 9, 0.8f, tips(null, "sour_cream_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(ASTRINGENT, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f));
    public static final ItemEntry MUSHROOM_FISH_PIZZA_SLICE           = food("mushroom_fish_pizza_slice", 6, 0.7f, tips(null, "mushroom_ingredient", "fish_ingredient"), fx(NOURISHMENT, 600), fx(FORTUNE, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.WATER_BREATHING, 600, 0, 0.25f), fx(WARMTH, 600, 0, 0.20f), fx(RECOVERING, 600, 0, 0.20f), fx(SATIATED_SHIELD, 600, 0, 0.20f));
    public static final ItemEntry MUSHROOM_ONION_PIZZA_SLICE          = food("mushroom_onion_pizza_slice", 6, 0.7f, tips(null, "mushroom_ingredient", "onion_ingredient"), fx(NOURISHMENT, 600), fx(FORTUNE, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(REPULSION, 600, 0, 0.25f), fx(WARMTH, 600, 0, 0.20f), fx(RECOVERING, 600, 0, 0.20f), fx(SATIATED_SHIELD, 600, 0, 0.20f));
    public static final ItemEntry MUSHROOM_PIZZA_SLICE                = food("mushroom_pizza_slice", 5, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 600), fx(FORTUNE, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(WARMTH, 600, 0, 0.25f), fx(RECOVERING, 600, 0, 0.20f), fx(SATIATED_SHIELD, 600, 0, 0.20f));
    public static final ItemEntry MUSHROOM_RICE_BOWL_KELP             = bowlFood("mushroom_rice_bowl_kelp", 7, 0.8f, tips(null, "kelp_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f), fx(SUSTENANCE, 900, 0, 0.20f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.20f));
    public static final ItemEntry MUSHROOM_TACO                       = food("mushroom_taco", 8, 0.6f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(FORTUNE, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f));
    public static final ItemEntry MUSHROOM_TACO_LETTUCE               = food("mushroom_taco_lettuce", 9, 0.6f, tips(null, "mushroom_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 1200), fx(FORTUNE, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(REFRESHING, 900, 0, 0.35f));
    public static final ItemEntry MUSHROOM_TACO_LETTUCE_TACO_SAUCE    = food("mushroom_taco_lettuce_taco_sauce", 10, 0.7f, tips(null, "mushroom_ingredient", "lettuce_ingredient", "taco_sauce_ingredient"), fx(NOURISHMENT, 2400), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200), fx(REFRESHING, 1200, 0, 0.50f), fx(WARMTH, 1200, 0, 0.35f));
    public static final ItemEntry MUSHROOM_WRAP_LETTUCE_POTATO        = food("mushroom_wrap_lettuce_potato", 9, 0.7f, tips(null, "mushroom_ingredient", "lettuce_ingredient", "potato_ingredient"), fx(NOURISHMENT, 1200), fx(FORTUNE, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(REFRESHING, 900, 0, 0.35f), fx(VIGOR, 900, 0, 0.25f));
    public static final ItemEntry MUTTON_BURRITO_RICE                 = food("mutton_burrito_rice", 12, 0.6f, tips(null, "mutton_ingredient", "rice_ingredient"), fx(NOURISHMENT, 2400), fx(TOUGH, 1200), fx(SUSTENANCE, 1200));
    public static final ItemEntry MUTTON_CALZONE                      = fastFood("mutton_calzone", 6, 0.5f, tips(null, "cheese_ingredient", "mutton_ingredient"), fx(NOURISHMENT, 600), fx(SATIATED_SHIELD, 600, 0, 0.50f), fx(TOUGH, 600, 0, 0.35f));
    public static final ItemEntry MUTTON_PLATE                        = bowlFood("mutton_plate", 5, 0.6f, fx(NOURISHMENT, 600), fx(TOUGH, 600, 0, 0.50f));
    public static final ItemEntry MUTTON_PLATE_MASHED_POTATOES        = bowlFood("mutton_plate_mashed_potatoes", 8, 0.7f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(TOUGH, 900, 0, 0.35f));
    public static final ItemEntry MUTTON_PLATE_MASHED_POTATOES_CARROT = bowlFood("mutton_plate_mashed_potatoes_carrot", 9, 0.7f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(TOUGH, 900, 0, 0.25f));
    public static final ItemEntry MUTTON_PLATE_MASHED_POTATOES_FRIED_EGG = bowlFood("mutton_plate_mashed_potatoes_fried_egg", 10, 0.6f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(BONDING, 1200, 0, 0.50f), fx(TOUGH, 1200, 0, 0.35f));
    public static final ItemEntry MUTTON_PLATE_MASHED_POTATOES_GRAVY  = bowlFood("mutton_plate_mashed_potatoes_gravy", 10, 0.8f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(TOUGH, 1200, 0, 0.35f));
    public static final ItemEntry MUTTON_PLATE_MASHED_POTATOES_GRAVY_CARROT = bowlFood("mutton_plate_mashed_potatoes_gravy_carrot", 11, 0.6f, tips(null, "gravy_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(TOUGH, 1200, 0, 0.25f));
    public static final ItemEntry MUTTON_PLATE_MASHED_POTATOES_GRAVY_FRIED_EGG = bowlFood("mutton_plate_mashed_potatoes_gravy_fried_egg", 11, 0.7f, tips(null, "gravy_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(BONDING, 1200, 0, 0.35f), fx(TOUGH, 1200, 0, 0.25f));
    public static final ItemEntry MUTTON_PLATE_MASHED_POTATOES_GRAVY_MUSHROOM = bowlFood("mutton_plate_mashed_potatoes_gravy_mushroom", 11, 0.6f, tips(null, "gravy_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(FORTUNE, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f), fx(TOUGH, 1200, 0, 0.20f));
    public static final ItemEntry MUTTON_PLATE_MASHED_POTATOES_MUSHROOM = bowlFood("mutton_plate_mashed_potatoes_mushroom", 9, 0.7f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f), fx(TOUGH, 900, 0, 0.20f));
    public static final ItemEntry MUTTON_PLATE_RICE                   = bowlFood("mutton_plate_rice", 8, 0.7f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(TOUGH, 900, 0, 0.50f), fx(SUSTENANCE, 900, 0, 0.35f));
    public static final ItemEntry MUTTON_PLATE_RICE_CARROT            = bowlFood("mutton_plate_rice_carrot", 9, 0.6f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(TOUGH, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f));
    public static final ItemEntry MUTTON_PLATE_RICE_FRIED_EGG         = bowlFood("mutton_plate_rice_fried_egg", 9, 0.8f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(TOUGH, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f));
    public static final ItemEntry MUTTON_PLATE_RICE_MUSHROOM          = bowlFood("mutton_plate_rice_mushroom", 8, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(TOUGH, 900, 0, 0.25f), fx(SUSTENANCE, 900, 0, 0.20f));
    public static final ItemEntry MUTTON_RICE_BOWL_KELP               = bowlFood("mutton_rice_bowl_kelp", 8, 0.7f, tips(null, "kelp_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(TOUGH, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.20f));
    public static final ItemEntry MUTTON_SANDWICH                     = food("mutton_sandwich", 8, 0.5f, tips(null, "mutton_ingredient"), fx(NOURISHMENT, 1200), fx(TOUGH, 900));
    public static final ItemEntry MUTTON_SANDWICH_BEETROOT            = food("mutton_sandwich_beetroot", 9, 0.5f, tips(null, "mutton_ingredient", "beetroot_ingredient"), fx(NOURISHMENT, 1200), fx(TOUGH, 900), fx(BALANCED, 900, 0, 0.50f));
    public static final ItemEntry MUTTON_STEW_BOWL                    = bowlFoodCr("mutton_stew_bowl", 11, 0.8f, fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(TOUGH, 1200), fx(REPULSION, 1200, 0, 0.50f), fx(VIGOR, 1200, 0, 0.35f));
    public static final ItemEntry MUTTON_STEW_BOWL_CROUTONS           = bowlFood("mutton_stew_bowl_croutons", 12, 0.8f, tips(null, "croutons_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MINING, 1200), fx(TOUGH, 1200, 0, 0.50f), fx(REPULSION, 1200, 0, 0.35f), fx(VIGOR, 1200, 0, 0.25f));
    public static final ItemEntry MUTTON_STEW_BOWL_SOUR_CREAM         = bowlFood("mutton_stew_bowl_sour_cream", 12, 0.8f, tips(null, "sour_cream_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(ASTRINGENT, 1200), fx(TOUGH, 1200, 0, 0.50f), fx(REPULSION, 1200, 0, 0.35f), fx(VIGOR, 1200, 0, 0.25f));
    public static final ItemEntry MUTTON_TACO                         = food("mutton_taco", 9, 0.6f, tips(null, "mutton_ingredient"), fx(NOURISHMENT, 1200), fx(TOUGH, 900));
    public static final ItemEntry MUTTON_TACO_LETTUCE                 = food("mutton_taco_lettuce", 10, 0.6f, tips(null, "mutton_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(TOUGH, 1200), fx(REFRESHING, 1200));
    public static final ItemEntry MUTTON_TACO_LETTUCE_TACO_SAUCE      = food("mutton_taco_lettuce_taco_sauce", 11, 0.7f, tips(null, "mutton_ingredient", "lettuce_ingredient", "taco_sauce_ingredient"), fx(NOURISHMENT, 2400), fx(TOUGH, 1200), fx(REFRESHING, 1200), fx(WARMTH, 1200, 0, 0.50f));
    public static final ItemEntry MUTTON_WRAP_LETTUCE_TOMATO          = food("mutton_wrap_lettuce_tomato", 11, 0.6f, tips(null, "mutton_ingredient", "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(TOUGH, 1200), fx(REFRESHING, 1200), fx(RECOVERING, 1200, 0, 0.50f));
}

@SuppressWarnings("unused")
class ItemRegistryN extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry NACHO_BOWL                          = bowlFood("nacho_bowl", 5, 0.9f, fx(NOURISHMENT, 600));
    public static final ItemEntry NACHO_BOWL_BEEF                     = bowlFood("nacho_bowl_beef", 8, 0.8f, tips(null, "beef_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.50f));
    public static final ItemEntry NACHO_BOWL_BEEF_SOUR_CREAM          = bowlFood("nacho_bowl_beef_sour_cream", 10, 1.0f, tips(null, "beef_ingredient", "sour_cream_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(ASTRINGENT, 1200, 0, 0.50f), fx(SATIATED_SHIELD, 1200, 0, 0.35f));
    public static final ItemEntry NACHO_BOWL_BEEF_TACO_SAUCE          = bowlFood("nacho_bowl_beef_taco_sauce", 10, 0.8f, tips(null, "beef_ingredient", "taco_sauce_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(WARMTH, 1200, 0, 0.50f));
    public static final ItemEntry NACHO_BOWL_SOUR_CREAM               = bowlFood("nacho_bowl_sour_cream", 7, 1.1f, tips(null, "sour_cream_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(ASTRINGENT, 900, 0, 0.50f));
    public static final ItemEntry NACHO_BOWL_TACO_SAUCE               = bowlFood("nacho_bowl_taco_sauce", 9, 0.7f, tips(null, "taco_sauce_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(WARMTH, 900, 0, 0.50f));
}

@SuppressWarnings("unused")
class ItemRegistryO extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry ONION_BACON_PIZZA_SLICE             = food("onion_bacon_pizza_slice", 7, 0.7f, tips(null, "onion_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(REPULSION, 900), fx(RAGING, 900, 0, 0.50f), fx(WARMTH, 900, 0, 0.35f), fx(RECOVERING, 900, 0, 0.25f), fx(SATIATED_SHIELD, 900, 0, 0.20f), fx(MobEffects.HEALTH_BOOST, 900, 0, 0.20f));
    public static final ItemEntry ONION_CALZONE                       = fastFood("onion_calzone", 6, 0.4f, tips(null, "cheese_ingredient", "onion_ingredient"), fx(NOURISHMENT, 600), fx(REPULSION, 600, 0, 0.50f), fx(SATIATED_SHIELD, 600, 0, 0.35f));
    public static final ItemEntry ONION_PIZZA_SLICE                   = food("onion_pizza_slice", 5, 0.8f, tips(null, "onion_ingredient"), fx(NOURISHMENT, 600), fx(REPULSION, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f), fx(RECOVERING, 600, 0, 0.25f), fx(SATIATED_SHIELD, 600, 0, 0.20f));
    public static final ItemEntry ONION_RINGS                         = food("onion_rings", 5, 0.6f, fx(REPULSION, 600));
    public static final ItemEntry ORANGE_GELATIN_DESSERT_SLICE        = fastFood("orange_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
}

@SuppressWarnings("unused")
class ItemRegistryP extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry PANNA_COTTA_BOWL                    = bowlFoodCr("panna_cotta_bowl", 6, 1.2f, fx(NOURISHMENT, 600), fx(RESTED, 600));
    public static final ItemEntry PANNA_COTTA_BOWL_CARAMEL            = bowlFood("panna_cotta_bowl_caramel", 7, 1.1f, tips(null, "caramel_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.DAMAGE_BOOST, 900), fx(RESTED, 900));
    public static final ItemEntry PANNA_COTTA_BOWL_CHOCOLATE          = bowlFood("panna_cotta_bowl_chocolate", 10, 1.0f, tips(null, "chocolate_ingredient"), fx(NOURISHMENT, 1800), fx(SUGAR_RUSH, 1200), fx(RESTED, 1200));
    public static final ItemEntry PANNA_COTTA_BOWL_FRUIT              = bowlFood("panna_cotta_bowl_fruit", 7, 1.2f, tips(null, "fruit_ingredient"), fx(NOURISHMENT, 900), fx(ANIMAL_CHARM, 900), fx(RESTED, 900));
    public static final ItemEntry PAPRIKA                             = plain("paprika");
    public static final ItemEntry PASTA                               = food("pasta", 2, 0.8f);
    public static final ItemEntry PASTA_PLATE                         = bowlFood("pasta_plate", 5, 0.7f, fx(NOURISHMENT, 600));
    public static final ItemEntry PASTA_PLATE_ALFREDO_SAUCE           = bowlFood("pasta_plate_alfredo_sauce", 9, 0.6f, tips(null, "alfredo_sauce_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900));
    public static final ItemEntry PASTA_PLATE_BACON                   = bowlFood("pasta_plate_bacon", 7, 1.0f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(RAGING, 900, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_BACON_ALFREDO_SAUCE     = bowlFood("pasta_plate_bacon_alfredo_sauce", 10, 0.9f, tips(null, "alfredo_sauce_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(RAGING, 1200));
    public static final ItemEntry PASTA_PLATE_BACON_TOMATO_SAUCE      = bowlFood("pasta_plate_bacon_tomato_sauce", 10, 0.9f, tips(null, "bacon_ingredient", "tomato_sauce_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(RAGING, 1200), fx(WARMTH, 1200, 0, 0.50f), fx(RECOVERING, 1200, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_BEEF_MEATBALLS          = bowlFood("pasta_plate_beef_meatballs", 8, 0.6f, tips(null, "beef_meatballs_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 900, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_BUTTER                  = bowlFood("pasta_plate_butter", 7, 0.8f, tips(null, "butter_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(LOZENGE, 900, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_BUTTER_CHEESE           = bowlFood("pasta_plate_butter_cheese", 8, 1.0f, tips(null, "butter_ingredient", "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(LOZENGE, 900, 0, 0.50f), fx(SATIATED_SHIELD, 900, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_CHEESE                  = bowlFood("pasta_plate_cheese", 7, 1.0f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_CHEESE_ALFREDO_SAUCE    = bowlFood("pasta_plate_cheese_alfredo_sauce", 10, 0.9f, tips(null, "alfredo_sauce_ingredient", "cheese_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(SATIATED_SHIELD, 1200));
    public static final ItemEntry PASTA_PLATE_CHEESE_TOMATO_SAUCE     = bowlFood("pasta_plate_cheese_tomato_sauce", 10, 0.9f, tips(null, "tomato_sauce_ingredient", "cheese_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(WARMTH, 1200), fx(RECOVERING, 1200, 0, 0.50f), fx(SATIATED_SHIELD, 1200, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_CHICKEN_CUT             = bowlFood("pasta_plate_chicken_cut", 8, 0.8f, tips(null, "chicken_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_CHICKEN_CUT_ALFREDO_SAUCE = bowlFood("pasta_plate_chicken_cut_alfredo_sauce", 11, 0.6f, tips(null, "alfredo_sauce_ingredient", "chicken_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200));
    public static final ItemEntry PASTA_PLATE_CHICKEN_CUT_TOMATO_SAUCE = bowlFood("pasta_plate_chicken_cut_tomato_sauce", 10, 0.8f, tips(null, "tomato_sauce_ingredient", "chicken_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(WARMTH, 1200), fx(RECOVERING, 1200, 0, 0.50f), fx(VIGOR, 1200, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_FISH                    = bowlFood("pasta_plate_fish", 8, 0.6f, tips(null, "fish_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_FISH_ALFREDO_SAUCE      = bowlFood("pasta_plate_fish_alfredo_sauce", 10, 0.8f, tips(null, "alfredo_sauce_ingredient", "fish_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MobEffects.WATER_BREATHING, 1200), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_FISH_TOMATO_SAUCE       = bowlFood("pasta_plate_fish_tomato_sauce", 10, 0.7f, tips(null, "tomato_sauce_ingredient", "fish_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(WARMTH, 1200), fx(RECOVERING, 1200, 0, 0.50f), fx(MobEffects.WATER_BREATHING, 1200, 0, 0.35f), fx(MobEffects.DOLPHINS_GRACE, 1200, 0, 0.25f));
    public static final ItemEntry PASTA_PLATE_MUSHROOM                = bowlFood("pasta_plate_mushroom", 6, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 600), fx(FORTUNE, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_MUSHROOM_ALFREDO_SAUCE  = bowlFood("pasta_plate_mushroom_alfredo_sauce", 10, 0.6f, tips(null, "alfredo_sauce_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_MUSHROOM_TOMATO_SAUCE   = bowlFood("pasta_plate_mushroom_tomato_sauce", 9, 0.8f, tips(null, "mushroom_ingredient", "tomato_sauce_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(WARMTH, 900, 0, 0.25f), fx(RECOVERING, 900, 0, 0.20f));
    public static final ItemEntry PASTA_PLATE_MUTTON_CHOP             = bowlFood("pasta_plate_mutton_chop", 7, 0.7f, tips(null, "mutton_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(TOUGH, 900, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_PORK_MEATBALLS          = bowlFood("pasta_plate_pork_meatballs", 7, 0.8f, tips(null, "pork_meatballs_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(MobEffects.HEALTH_BOOST, 900, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_PORK_MEATBALLS_TOMATO_SAUCE = bowlFood("pasta_plate_pork_meatballs_tomato_sauce", 10, 0.7f, tips(null, "tomato_sauce_ingredient", "pork_meatballs_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(WARMTH, 1200), fx(RECOVERING, 1200, 0, 0.50f), fx(SATIATED_SHIELD, 1200, 0, 0.35f), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.25f));
    public static final ItemEntry PASTA_PLATE_RABBIT_MEATBALLS        = bowlFood("pasta_plate_rabbit_meatballs", 7, 0.7f, tips(null, "rabbit_meatballs_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_RABBIT_MEATBALLS_TOMATO_SAUCE = bowlFood("pasta_plate_rabbit_meatballs_tomato_sauce", 10, 0.6f, tips(null, "tomato_sauce_ingredient", "rabbit_meatballs_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(WARMTH, 1200), fx(RECOVERING, 1200, 0, 0.50f), fx(SATIATED_SHIELD, 1200, 0, 0.35f), fx(MobEffects.MOVEMENT_SPEED, 1200, 1, 0.25f));
    public static final ItemEntry PASTA_PLATE_SAUSAGE                 = bowlFood("pasta_plate_sausage", 8, 0.9f, tips(null, "sausage_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(COMBUSTION, 900, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_SLIME                   = bowlFood("pasta_plate_slime", 5, 0.8f, tips(null, "slime_ingredient"), fx(NOURISHMENT, 600), fx(SLIDING, 600, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_SLIMEBALLS              = bowlFood("pasta_plate_slimeballs", 6, 0.7f, tips(null, "slimeballs_ingredient"), fx(NOURISHMENT, 600), fx(SLIDING, 600, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_SQUID_INK               = bowlFood("pasta_plate_squid_ink", 5, 0.8f, tips(null, "squid_ink_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.INVISIBILITY, 600, 0, 0.50f));
    public static final ItemEntry PASTA_PLATE_TOMATO_SAUCE            = bowlFood("pasta_plate_tomato_sauce", 8, 0.8f, tips(null, "tomato_sauce_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(WARMTH, 900, 0, 0.50f), fx(RECOVERING, 900, 0, 0.35f));
    public static final ItemEntry PASTA_PLATE_VEGETABLE_MEATBALLS     = bowlFood("pasta_plate_vegetable_meatballs", 8, 0.7f, tips(null, "vegetable_meatballs_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(FARMERS_BLESSING, 900));
    public static final ItemEntry PASTA_PLATE_VEGETABLE_MEATBALLS_TOMATO_SAUCE = bowlFood("pasta_plate_vegetable_meatballs_tomato_sauce", 10, 0.7f, tips(null, "tomato_sauce_ingredient", "vegetable_meatballs_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(WARMTH, 1200), fx(RECOVERING, 1200, 0, 0.50f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry PASTRY_BASE                         = food("pastry_base", 2, 0.8f);
    public static final ItemEntry PEMMICAN                            = food("pemmican", 5, 1.2f, fx(NOURISHMENT, 600), fx(SWEET_HEART, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f));
    public static final ItemEntry PEMMICAN_SOUP_BOWL                  = bowlFoodCr("pemmican_soup_bowl", 10, 0.8f, fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(SWEET_HEART, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f));
    public static final ItemEntry PINK_GELATIN_DESSERT_SLICE          = food("pink_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry PITA_BREAD                          = food("pita_bread", 5, 0.5f, fx(NOURISHMENT, 600));
    public static final ItemEntry PITA_CHIPS                          = fastFood("pita_chips", 5, 0.5f);
    public static final ItemEntry PITA_CHIP_BOWL                      = bowlFood("pita_chip_bowl", 5, 0.5f, fx(NOURISHMENT, 600));
    public static final ItemEntry PITA_DOUGH                          = plain("pita_dough");
    public static final ItemEntry PORK_BURRITO_RICE                   = food("pork_burrito_rice", 12, 0.8f, tips(null, "pork_ingredient", "rice_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.HEALTH_BOOST, 1200, 1), fx(SUSTENANCE, 1200), fx(RAGING, 1200, 0, 0.50f));
    public static final ItemEntry PORK_MEATBALL                       = food("pork_meatball", 3, 0.6f);
    public static final ItemEntry PORK_MEATBALL_SANDWICH              = food("pork_meatball_sandwich", 9, 0.6f, tips(null, "pork_meatballs_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATED_SHIELD, 900), fx(MobEffects.HEALTH_BOOST, 900, 0, 0.50f));
    public static final ItemEntry PORK_MEATBALL_STICK_1               = stickFood("pork_meatball_stick_1", 5, 0.6f, fx(MobEffects.HEALTH_BOOST, 600));
    public static final ItemEntry PORK_MEATBALL_STICK_2               = stickFood("pork_meatball_stick_2", 5, 0.7f, fx(MobEffects.HEALTH_BOOST, 1200));
    public static final ItemEntry PORK_MEATBALL_STICK_3               = stickFood("pork_meatball_stick_3", 5, 0.8f, fx(MobEffects.HEALTH_BOOST, 1800));
    public static final ItemEntry PORK_PLATE                          = bowlFood("pork_plate", 7, 0.8f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.HEALTH_BOOST, 900, 0, 0.50f), fx(RAGING, 900, 0, 0.35f));
    public static final ItemEntry PORK_PLATE_MASHED_POTATOES          = bowlFood("pork_plate_mashed_potatoes", 10, 0.8f, fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.50f), fx(RAGING, 1200, 0, 0.35f));
    public static final ItemEntry PORK_PLATE_MASHED_POTATOES_CARROT   = bowlFood("pork_plate_mashed_potatoes_carrot", 10, 0.9f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.35f), fx(RAGING, 1200, 0, 0.25f));
    public static final ItemEntry PORK_PLATE_MASHED_POTATOES_FRIED_EGG = bowlFood("pork_plate_mashed_potatoes_fried_egg", 11, 0.8f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(BONDING, 1200, 0, 0.50f), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.35f), fx(RAGING, 1200, 0, 0.25f));
    public static final ItemEntry PORK_PLATE_MASHED_POTATOES_GRAVY    = bowlFood("pork_plate_mashed_potatoes_gravy", 11, 0.9f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.35f), fx(RAGING, 1200, 0, 0.25f));
    public static final ItemEntry PORK_PLATE_MASHED_POTATOES_GRAVY_CARROT = bowlFood("pork_plate_mashed_potatoes_gravy_carrot", 11, 0.9f, tips(null, "gravy_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.25f), fx(RAGING, 1200, 0, 0.20f));
    public static final ItemEntry PORK_PLATE_MASHED_POTATOES_GRAVY_FRIED_EGG = bowlFood("pork_plate_mashed_potatoes_gravy_fried_egg", 12, 0.8f, tips(null, "gravy_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(BONDING, 1200, 0, 0.35f), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.25f), fx(RAGING, 1200, 0, 0.20f));
    public static final ItemEntry PORK_PLATE_MASHED_POTATOES_GRAVY_MUSHROOM = bowlFood("pork_plate_mashed_potatoes_gravy_mushroom", 11, 0.9f, tips(null, "gravy_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(FORTUNE, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.20f), fx(RAGING, 1200, 0, 0.20f));
    public static final ItemEntry PORK_PLATE_MASHED_POTATOES_MUSHROOM = bowlFood("pork_plate_mashed_potatoes_mushroom", 10, 0.9f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(FORTUNE, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.25f), fx(RAGING, 1200, 0, 0.20f));
    public static final ItemEntry PORK_PLATE_RICE                     = bowlFood("pork_plate_rice", 9, 0.9f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.HEALTH_BOOST, 900, 0, 0.50f), fx(SUSTENANCE, 900, 0, 0.35f), fx(RAGING, 900, 0, 0.25f));
    public static final ItemEntry PORK_PLATE_RICE_CARROT              = bowlFood("pork_plate_rice_carrot", 10, 0.8f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MobEffects.NIGHT_VISION, 1200), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f), fx(RAGING, 1200, 0, 0.25f));
    public static final ItemEntry PORK_PLATE_RICE_FRIED_EGG           = bowlFood("pork_plate_rice_fried_egg", 10, 0.9f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(BONDING, 1200), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.50f), fx(SUSTENANCE, 1200, 0, 0.35f), fx(RAGING, 1200, 0, 0.25f));
    public static final ItemEntry PORK_PLATE_RICE_MUSHROOM            = bowlFood("pork_plate_rice_mushroom", 10, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.35f), fx(SUSTENANCE, 1200, 0, 0.25f), fx(RAGING, 1200, 0, 0.20f));
    public static final ItemEntry PORK_RICE_BOWL_KELP                 = bowlFood("pork_rice_bowl_kelp", 8, 0.7f, tips(null, "kelp_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(MobEffects.HEALTH_BOOST, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.20f));
    public static final ItemEntry PORK_STEW_BOWL                      = bowlFoodCr("pork_stew_bowl", 11, 0.9f, fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MobEffects.HEALTH_BOOST, 1200, 1), fx(REPULSION, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(RECOVERING, 1200, 0, 0.25f));
    public static final ItemEntry PORK_STEW_BOWL_CROUTONS             = bowlFood("pork_stew_bowl_croutons", 12, 0.8f, tips(null, "croutons_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(MINING, 1200), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.50f), fx(REPULSION, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f), fx(RECOVERING, 1200, 0, 0.20f));
    public static final ItemEntry PORK_STEW_BOWL_SOUR_CREAM           = bowlFood("pork_stew_bowl_sour_cream", 12, 0.8f, tips(null, "sour_cream_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(ASTRINGENT, 1200), fx(MobEffects.HEALTH_BOOST, 1200, 1, 0.50f), fx(REPULSION, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f), fx(RECOVERING, 1200, 0, 0.20f));
    public static final ItemEntry PORK_TACO                           = food("pork_taco", 10, 0.8f, tips(null, "pork_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.HEALTH_BOOST, 1200, 1), fx(RAGING, 1200));
    public static final ItemEntry PORK_TACO_LETTUCE                   = food("pork_taco_lettuce", 10, 0.9f, tips(null, "pork_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.HEALTH_BOOST, 1200, 1), fx(REFRESHING, 1200), fx(RAGING, 1200, 0, 0.50f));
    public static final ItemEntry PORK_TACO_LETTUCE_TACO_SAUCE        = food("pork_taco_lettuce_taco_sauce", 11, 0.8f, tips(null, "pork_ingredient", "lettuce_ingredient", "taco_sauce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.HEALTH_BOOST, 1200, 1), fx(REFRESHING, 1200), fx(WARMTH, 1200, 0, 0.50f), fx(RAGING, 1200, 0, 0.35f));
    public static final ItemEntry PORK_WRAP_ONION_LETTUCE             = food("pork_wrap_onion_lettuce", 10, 1.0f, tips(null, "pork_ingredient", "onion_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.HEALTH_BOOST, 1200, 1), fx(REPULSION, 1200), fx(REFRESHING, 1200, 0, 0.50f), fx(RAGING, 1200, 0, 0.35f));
    public static final ItemEntry POTATO_CHIPS                        = fastFood("potato_chips", 5, 0.2f, fx(VIGOR, 600));
    public static final ItemEntry POTATO_CHIP_BOWL                    = bowlFood("potato_chip_bowl", 5, 0.5f, fx(NOURISHMENT, 600), fx(VIGOR, 600, 0, 0.50f));
    public static final ItemEntry POTATO_CREAM_SOUP_BOWL              = bowlFoodCr("potato_cream_soup_bowl", 8, 0.6f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(REPULSION, 900, 0, 0.35f));
    public static final ItemEntry POTATO_CREAM_SOUP_BOWL_BACON        = bowlFood("potato_cream_soup_bowl_bacon", 10, 0.8f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(RAGING, 1200), fx(VIGOR, 1200, 0, 0.50f), fx(REPULSION, 1200, 0, 0.35f));
    public static final ItemEntry POTATO_CREAM_SOUP_BOWL_CHEESE       = bowlFood("potato_cream_soup_bowl_cheese", 9, 1.0f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(VIGOR, 900, 0, 0.35f), fx(REPULSION, 900, 0, 0.25f));
    public static final ItemEntry POTATO_CREAM_SOUP_BOWL_CROUTONS     = bowlFood("potato_cream_soup_bowl_croutons", 9, 0.6f, tips(null, "croutons_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MINING, 900, 0, 0.50f), fx(VIGOR, 900, 0, 0.35f), fx(REPULSION, 900, 0, 0.25f));
    public static final ItemEntry POTATO_CREAM_SOUP_BOWL_SOUR_CREAM   = bowlFood("potato_cream_soup_bowl_sour_cream", 9, 0.9f, tips(null, "sour_cream_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(ASTRINGENT, 900, 0, 0.50f), fx(VIGOR, 900, 0, 0.35f), fx(REPULSION, 900, 0, 0.25f));
    public static final ItemEntry POWDERED_SUGAR                      = plain("powdered_sugar");
    public static final ItemEntry PRESSED_COCOA                       = plain("pressed_cocoa");
    public static final ItemEntry PRETZEL_STICK                       = fastFood("pretzel_stick", 2, 0.5f, fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f));
    public static final ItemEntry PROTEIN_BAR                         = food("protein_bar", 5, 1.2f, fx(NOURISHMENT, 600), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f));
    public static final ItemEntry PUMPERNICKEL_BREAD                  = food("pumpernickel_bread", 5, 0.6f, fx(NOURISHMENT, 600), fx(VITALITY, 600));
    public static final ItemEntry PUMPERNICKEL_BREAD_SLICE            = fastFood("pumpernickel_bread_slice", 5, 0.5f);
    public static final ItemEntry PUMPERNICKEL_DOUGH                  = plain("pumpernickel_dough");
    public static final ItemEntry PUMPERNICKEL_TOAST_CREAM_CHEESE     = food("pumpernickel_toast_cream_cheese", 6, 1.1f, tips(null, "cream_cheese_ingredient"), fx(NOURISHMENT, 600), fx(SWEET_HEART, 600, 0, 0.50f), fx(VITALITY, 600));
    public static final ItemEntry PUMPERNICKEL_TOAST_CREAM_CHEESE_BEETROOT = food("pumpernickel_toast_cream_cheese_beetroot", 7, 1.0f, tips(null, "cream_cheese_ingredient", "beetroot_ingredient"), fx(NOURISHMENT, 1200), fx(SWEET_HEART, 900), fx(BALANCED, 900, 0, 0.50f), fx(VITALITY, 900));
    public static final ItemEntry PUMPERNICKEL_TOAST_CREAM_CHEESE_BEETROOT_HONEY = food("pumpernickel_toast_cream_cheese_beetroot_honey", 8, 0.9f, tips(null, "cream_cheese_ingredient", "beetroot_ingredient", "honey_ingredient"), fx(NOURISHMENT, 1200), fx(SWEET_HEART, 900), fx(BALANCED, 900, 0, 0.50f), fx(MobEffects.REGENERATION, 900, 0, 0.35f), fx(VITALITY, 900));
    public static final ItemEntry PUMPERNICKEL_TOAST_CREAM_CHEESE_MUSHROOM = food("pumpernickel_toast_cream_cheese_mushroom", 7, 1.0f, tips(null, "cream_cheese_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SWEET_HEART, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(VITALITY, 900));
    public static final ItemEntry PUMPERNICKEL_TOAST_CREAM_CHEESE_MUSHROOM_BACON = food("pumpernickel_toast_cream_cheese_mushroom_bacon", 9, 0.9f, tips(null, "cream_cheese_ingredient", "mushroom_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(SWEET_HEART, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(RAGING, 900, 0, 0.25f), fx(VITALITY, 900));
    public static final ItemEntry PUMPERNICKEL_TOAST_CREAM_CHEESE_SALMON = food("pumpernickel_toast_cream_cheese_salmon", 7, 1.0f, tips(null, "cream_cheese_ingredient", "salmon_ingredient"), fx(NOURISHMENT, 1200), fx(SWEET_HEART, 900), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.50f), fx(VITALITY, 900));
    public static final ItemEntry PUMPERNICKEL_TOAST_CREAM_CHEESE_SALMON_ONION = food("pumpernickel_toast_cream_cheese_salmon_onion", 8, 0.9f, tips(null, "cream_cheese_ingredient", "salmon_ingredient", "onion_ingredient"), fx(NOURISHMENT, 1200), fx(SWEET_HEART, 900), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.50f), fx(REPULSION, 900, 0, 0.35f), fx(VITALITY, 900));
    public static final ItemEntry PUMPERNICKEL_TOAST_SLICE            = fastFood("pumpernickel_toast_slice", 5, 0.8f, fx(NOURISHMENT, 600), fx(VITALITY, 600));
    public static final ItemEntry PUMPKIN_CUSTARD_BOTTLE              = bottle("pumpkin_custard_bottle", 8, 1.0f, fx(NOURISHMENT, 900), fx(MobEffects.LUCK, 900));
    public static final ItemEntry PUMPKIN_CUSTARD_TART                = food("pumpkin_custard_tart", 9, 1.0f, tips(null, "pumpkin_custard_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.LUCK, 900));
    public static final ItemEntry PUMPKIN_PUREE_BOTTLE                = ingredientBottle("pumpkin_puree_bottle");
    public static final ItemEntry PURPLE_GELATIN_DESSERT_SLICE        = fastFood("purple_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
}

@SuppressWarnings("unused")
class ItemRegistryR extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry RABBIT_BURRITO_RICE                 = food("rabbit_burrito_rice", 11, 0.6f, tips(null, "rabbit_ingredient", "rice_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.MOVEMENT_SPEED, 1200, 1), fx(SUSTENANCE, 1200));
    public static final ItemEntry RABBIT_CALZONE                      = fastFood("rabbit_calzone", 6, 0.5f, tips(null, "cheese_ingredient", "rabbit_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f), fx(SATIATED_SHIELD, 600, 0, 0.35f));
    public static final ItemEntry RABBIT_CUTS                         = plain("rabbit_cuts");
    public static final ItemEntry RABBIT_JERKY                        = food("rabbit_jerky", 2, 1.2f, fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f), fx(VIGOR, 600, 0, 0.50f));
    public static final ItemEntry RABBIT_MEATBALL                     = food("rabbit_meatball", 3, 0.6f);
    public static final ItemEntry RABBIT_MEATBALL_SANDWICH            = food("rabbit_meatball_sandwich", 9, 0.5f, tips(null, "rabbit_meatballs_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATED_SHIELD, 900), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.50f));
    public static final ItemEntry RABBIT_MEATBALL_STICK_1             = stickFood("rabbit_meatball_stick_1", 5, 0.6f, fx(MobEffects.MOVEMENT_SPEED, 600));
    public static final ItemEntry RABBIT_MEATBALL_STICK_2             = stickFood("rabbit_meatball_stick_2", 5, 0.7f, fx(MobEffects.MOVEMENT_SPEED, 1200));
    public static final ItemEntry RABBIT_MEATBALL_STICK_3             = stickFood("rabbit_meatball_stick_3", 6, 0.6f, fx(MobEffects.MOVEMENT_SPEED, 1800));
    public static final ItemEntry RABBIT_PLATE                        = bowlFood("rabbit_plate", 5, 0.6f, fx(NOURISHMENT, 600), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f));
    public static final ItemEntry RABBIT_PLATE_MASHED_POTATOES        = bowlFood("rabbit_plate_mashed_potatoes", 8, 0.9f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.35f));
    public static final ItemEntry RABBIT_PLATE_MASHED_POTATOES_CARROT = bowlFood("rabbit_plate_mashed_potatoes_carrot", 9, 0.9f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.25f));
    public static final ItemEntry RABBIT_PLATE_MASHED_POTATOES_FRIED_EGG = bowlFood("rabbit_plate_mashed_potatoes_fried_egg", 10, 0.6f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(BONDING, 1200, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 1200, 1, 0.35f));
    public static final ItemEntry RABBIT_PLATE_MASHED_POTATOES_GRAVY  = bowlFood("rabbit_plate_mashed_potatoes_gravy", 10, 0.8f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 1200, 1, 0.35f));
    public static final ItemEntry RABBIT_PLATE_MASHED_POTATOES_GRAVY_CARROT = bowlFood("rabbit_plate_mashed_potatoes_gravy_carrot", 11, 0.7f, tips(null, "gravy_ingredient", "carrot_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(MobEffects.MOVEMENT_SPEED, 1200, 1, 0.25f));
    public static final ItemEntry RABBIT_PLATE_MASHED_POTATOES_GRAVY_FRIED_EGG = bowlFood("rabbit_plate_mashed_potatoes_gravy_fried_egg", 11, 0.7f, tips(null, "gravy_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(BONDING, 1200, 0, 0.35f), fx(MobEffects.MOVEMENT_SPEED, 1200, 1, 0.25f));
    public static final ItemEntry RABBIT_PLATE_MASHED_POTATOES_GRAVY_MUSHROOM = bowlFood("rabbit_plate_mashed_potatoes_gravy_mushroom", 11, 0.6f, tips(null, "gravy_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATION, 1200), fx(VIGOR, 1200), fx(STOUT_HEART, 1200, 0, 0.50f), fx(FORTUNE, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f), fx(MobEffects.MOVEMENT_SPEED, 1200, 1, 0.20f));
    public static final ItemEntry RABBIT_PLATE_MASHED_POTATOES_MUSHROOM = bowlFood("rabbit_plate_mashed_potatoes_mushroom", 9, 0.8f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(VIGOR, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.20f));
    public static final ItemEntry RABBIT_PLATE_RICE                   = bowlFood("rabbit_plate_rice", 8, 0.7f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.50f), fx(SUSTENANCE, 900, 0, 0.35f));
    public static final ItemEntry RABBIT_PLATE_RICE_CARROT            = bowlFood("rabbit_plate_rice_carrot", 9, 0.6f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f));
    public static final ItemEntry RABBIT_PLATE_RICE_FRIED_EGG         = bowlFood("rabbit_plate_rice_fried_egg", 9, 0.8f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f));
    public static final ItemEntry RABBIT_PLATE_RICE_MUSHROOM          = bowlFood("rabbit_plate_rice_mushroom", 9, 0.6f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.25f), fx(SUSTENANCE, 900, 0, 0.20f));
    public static final ItemEntry RABBIT_RICE_BOWL_KELP               = bowlFood("rabbit_rice_bowl_kelp", 8, 0.6f, tips(null, "kelp_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f), fx(MobEffects.DOLPHINS_GRACE, 900, 0, 0.20f));
    public static final ItemEntry RABBIT_TACO                         = food("rabbit_taco", 9, 0.5f, tips(null, "rabbit_ingredient"), fx(NOURISHMENT, 1200), fx(MobEffects.MOVEMENT_SPEED, 900));
    public static final ItemEntry RABBIT_TACO_LETTUCE                 = food("rabbit_taco_lettuce", 9, 0.7f, tips(null, "rabbit_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 1200), fx(MobEffects.MOVEMENT_SPEED, 900), fx(REFRESHING, 900, 0, 0.50f));
    public static final ItemEntry RABBIT_TACO_LETTUCE_TACO_SAUCE      = food("rabbit_taco_lettuce_taco_sauce", 11, 0.5f, tips(null, "rabbit_ingredient", "lettuce_ingredient", "taco_sauce_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.MOVEMENT_SPEED, 1200, 1), fx(REFRESHING, 1200), fx(WARMTH, 1200, 0, 0.50f));
    public static final ItemEntry RABBIT_WRAP_ONION_POTATO            = food("rabbit_wrap_onion_potato", 10, 0.6f, tips(null, "rabbit_ingredient", "onion_ingredient", "potato_ingredient"), fx(NOURISHMENT, 2400), fx(MobEffects.MOVEMENT_SPEED, 1200, 1), fx(REPULSION, 1200), fx(VIGOR, 1200, 0, 0.50f));
    public static final ItemEntry RAW_BACON_CALZONE                   = plain("raw_bacon_calzone", tips(null, "cheese_ingredient", "bacon_ingredient"));
    public static final ItemEntry RAW_BEEF_CALZONE                    = plain("raw_beef_calzone", tips(null, "cheese_ingredient", "beef_ingredient"));
    public static final ItemEntry RAW_BEEF_MEATBALL                   = plain("raw_beef_meatball");
    public static final ItemEntry RAW_BERRY_COOKIE                    = plain("raw_berry_cookie", tips(null, "berry_ingredient"));
    public static final ItemEntry RAW_BUTTERSCOTCH_CHIP_CHOCOLATE_COOKIE = plain("raw_butterscotch_chip_chocolate_cookie", tips(null, "butterscotch_chips_ingredient"));
    public static final ItemEntry RAW_BUTTERSCOTCH_CHIP_COOKIE        = plain("raw_butterscotch_chip_cookie", tips(null, "butterscotch_chips_ingredient"));
    public static final ItemEntry RAW_CALZONE                         = plain("raw_calzone");
    public static final ItemEntry RAW_CARAMEL_CHIP_CHOCOLATE_COOKIE   = plain("raw_caramel_chip_chocolate_cookie", tips(null, "caramel_chips_ingredient"));
    public static final ItemEntry RAW_CARAMEL_CHIP_COOKIE             = plain("raw_caramel_chip_cookie", tips(null, "caramel_chips_ingredient"));
    public static final ItemEntry RAW_CHEESE_CALZONE                  = plain("raw_cheese_calzone", tips(null, "cheese_ingredient"));
    public static final ItemEntry RAW_CHICKEN_CALZONE                 = plain("raw_chicken_calzone", tips(null, "cheese_ingredient", "chicken_ingredient"));
    public static final ItemEntry RAW_CHICKEN_PATTY                   = plain("raw_chicken_patty");
    public static final ItemEntry RAW_CHOCOLATE_CHIP_CHOCOLATE_COOKIE = plain("raw_chocolate_chip_chocolate_cookie", tips(null, "chocolate_chips_ingredient"));
    public static final ItemEntry RAW_CHOCOLATE_CHIP_COOKIE           = plain("raw_chocolate_chip_cookie", tips(null, "chocolate_chips_ingredient"));
    public static final ItemEntry RAW_CHOCOLATE_PASTRY_BASE           = plain("raw_chocolate_pastry_base");
    public static final ItemEntry RAW_CHOCOLATE_SWEET_ROLL_BASE       = plain("raw_chocolate_sweet_roll_base");
    public static final ItemEntry RAW_CHORUS_FRUIT_COOKIE             = plain("raw_chorus_fruit_cookie", tips(null, "chorus_fruit_ingredient"));
    public static final ItemEntry RAW_DARK_CHOCOLATE_CHIP_CHOCOLATE_COOKIE = plain("raw_dark_chocolate_chip_chocolate_cookie", tips(null, "dark_chocolate_chips_ingredient"));
    public static final ItemEntry RAW_DARK_CHOCOLATE_CHIP_COOKIE      = plain("raw_dark_chocolate_chip_cookie", tips(null, "dark_chocolate_chips_ingredient"));
    public static final ItemEntry RAW_FISHCAKE                        = plain("raw_fishcake");
    public static final ItemEntry RAW_FISH_CALZONE                    = plain("raw_fish_calzone", tips(null, "cheese_ingredient", "fish_ingredient"));
    public static final ItemEntry RAW_FISH_STICKS                     = plain("raw_fish_sticks");
    public static final ItemEntry RAW_GLOW_BERRY_COOKIE               = plain("raw_glow_berry_cookie", tips(null, "glow_berry_ingredient"));
    public static final ItemEntry RAW_GYRO_MEAT_BLOCK                 = plain("raw_gyro_meat_block");
    public static final ItemEntry RAW_HONEY_COOKIE                    = plain("raw_honey_cookie");
    public static final ItemEntry RAW_MACARONI                        = plain("raw_macaroni");
    public static final ItemEntry RAW_MINI_CHOCOLATE_GRAHAM_CRACKER_PIE_CRUST = plain("raw_mini_chocolate_graham_cracker_pie_crust");
    public static final ItemEntry RAW_MINI_CHOCOLATE_PIE_GRAHAM_CRACKER = plain("raw_mini_chocolate_pie_graham_cracker", tips(null, "graham_cracker_pie_crust_ingredient"));
    public static final ItemEntry RAW_MINI_CREAM_PIE_CHOCOLATE_GRAHAM_CRACKER = plain("raw_mini_cream_pie_chocolate_graham_cracker", tips(null, "chocolate_graham_cracker_pie_crust_ingredient"));
    public static final ItemEntry RAW_MINI_CREAM_PIE_GRAHAM_CRACKER   = plain("raw_mini_cream_pie_graham_cracker", tips(null, "graham_cracker_pie_crust_ingredient"));
    public static final ItemEntry RAW_MINI_GRAHAM_CRACKER_PIE_CRUST   = plain("raw_mini_graham_cracker_pie_crust");
    public static final ItemEntry RAW_MOZZARELLA_STICKS               = plain("raw_mozzarella_sticks");
    public static final ItemEntry RAW_MUSHROOM_CALZONE                = plain("raw_mushroom_calzone", tips(null, "cheese_ingredient", "mushroom_ingredient"));
    public static final ItemEntry RAW_MUTTON_CALZONE                  = plain("raw_mutton_calzone", tips(null, "cheese_ingredient", "mutton_ingredient"));
    public static final ItemEntry RAW_ONION_CALZONE                   = plain("raw_onion_calzone", tips(null, "cheese_ingredient", "onion_ingredient"));
    public static final ItemEntry RAW_ONION_RINGS                     = plain("raw_onion_rings");
    public static final ItemEntry RAW_PASTRY_BASE                     = plain("raw_pastry_base");
    public static final ItemEntry RAW_PORK_MEATBALL                   = plain("raw_pork_meatball");
    public static final ItemEntry RAW_PRETZEL_STICK                   = plain("raw_pretzel_stick");
    public static final ItemEntry RAW_RABBIT_CALZONE                  = plain("raw_rabbit_calzone", tips(null, "cheese_ingredient", "rabbit_ingredient"));
    public static final ItemEntry RAW_RABBIT_MEATBALL                 = plain("raw_rabbit_meatball");
    public static final ItemEntry RAW_SAUSAGES                        = plain("raw_sausages");
    public static final ItemEntry RAW_SAUSAGE_CALZONE                 = plain("raw_sausage_calzone", tips(null, "cheese_ingredient", "sausage_ingredient"));
    public static final ItemEntry RAW_SAUSAGE_PATTY                   = plain("raw_sausage_patty");
    public static final ItemEntry RAW_SAUSAGE_ROLL                    = plain("raw_sausage_roll");
    public static final ItemEntry RAW_SAUSAGE_ROLL_CHEESE             = plain("raw_sausage_roll_cheese", tips(null, "cheese_ingredient"));
    public static final ItemEntry RAW_SCONE                           = plain("raw_scone");
    public static final ItemEntry RAW_SCOTCH_EGG                      = plain("raw_scotch_egg");
    public static final ItemEntry RAW_SHORTBREAD_COOKIE               = plain("raw_shortbread_cookie");
    public static final ItemEntry RAW_SNICKERDOODLE                   = plain("raw_snickerdoodle", tips("raw_snickerdoodle"));
    public static final ItemEntry RAW_SPICY_SAUSAGES                  = plain("raw_spicy_sausages");
    public static final ItemEntry RAW_SPICY_SAUSAGE_ROLL              = plain("raw_spicy_sausage_roll");
    public static final ItemEntry RAW_SPICY_SAUSAGE_ROLL_CHEESE       = plain("raw_spicy_sausage_roll_cheese", tips(null, "cheese_ingredient"));
    public static final ItemEntry RAW_SWEET_ROLL_BASE                 = plain("raw_sweet_roll_base");
    public static final ItemEntry RAW_TART_SHELL                      = plain("raw_tart_shell");
    public static final ItemEntry RAW_TATER_TOTS                      = plain("raw_tater_tots");
    public static final ItemEntry RAW_TOFFEE_CHIP_CHOCOLATE_COOKIE    = plain("raw_toffee_chip_chocolate_cookie", tips(null, "toffee_chips_ingredient"));
    public static final ItemEntry RAW_TOFFEE_CHIP_COOKIE              = plain("raw_toffee_chip_cookie", tips(null, "toffee_chips_ingredient"));
    public static final ItemEntry RAW_VEGETABLE_MEATBALL              = plain("raw_vegetable_meatball");
    public static final ItemEntry RAW_VEGETABLE_PATTY                 = plain("raw_vegetable_patty");
    public static final ItemEntry RAW_WHITE_CHOCOLATE_CHIP_CHOCOLATE_COOKIE = plain("raw_white_chocolate_chip_chocolate_cookie", tips(null, "white_chocolate_chips_ingredient"));
    public static final ItemEntry RAW_WHITE_CHOCOLATE_CHIP_COOKIE     = plain("raw_white_chocolate_chip_cookie", tips(null, "white_chocolate_chips_ingredient"));
    public static final ItemEntry RED_GELATIN_DESSERT_SLICE           = fastFood("red_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry RICE_PLATE                          = bowlFood("rice_plate", 6, 0.8f, fx(NOURISHMENT, 600), fx(SUSTENANCE, 600, 0, 0.50f));
    public static final ItemEntry RICE_PLATE_CARROT                   = bowlFood("rice_plate_carrot", 8, 0.7f, tips(null, "carrot_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(SUSTENANCE, 900, 0, 0.35f));
    public static final ItemEntry RICE_PLATE_FRIED_EGG                = bowlFood("rice_plate_fried_egg", 9, 0.6f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(SUSTENANCE, 900, 0, 0.35f));
    public static final ItemEntry RICE_PLATE_MUSHROOM                 = bowlFood("rice_plate_mushroom", 8, 0.6f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(SUSTENANCE, 900, 0, 0.25f));
    public static final ItemEntry RICE_PUDDING_BOWL                   = bowlFoodCr("rice_pudding_bowl", 7, 0.8f, fx(NOURISHMENT, 900), fx(SUSTENANCE, 900));
    public static final ItemEntry RICE_PUDDING_BOWL_HONEY             = bowlFood("rice_pudding_bowl_honey", 8, 0.8f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.REGENERATION, 900), fx(SUSTENANCE, 900, 0, 0.50f), fx(SWEET_HEART, 900, 0, 0.35f));
    public static final ItemEntry RICOTTA                             = plain("ricotta");
    public static final ItemEntry ROLLING_PIN                         = tool("rolling_pin", Tiers.WOOD.getUses());
}

@SuppressWarnings("unused")
class ItemRegistryS extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry SALT                                = plain("salt");
    public static final ItemEntry SALT_DOUGH                          = plain("salt_dough");
    public static final ItemEntry SALT_DOUGH_SMALL                    = plain("salt_dough_small");
    public static final ItemEntry SAUSAGES                            = food("sausages", 6, 0.4f, fx(COMBUSTION, 600));
    public static final ItemEntry SAUSAGE_BACON_PIZZA_SLICE           = food("sausage_bacon_pizza_slice", 7, 0.8f, tips(null, "sausage_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(RAGING, 900, 0, 0.50f), fx(WARMTH, 900, 0, 0.35f), fx(RECOVERING, 900, 0, 0.25f), fx(SATIATED_SHIELD, 900, 0, 0.20f), fx(MobEffects.HEALTH_BOOST, 900, 0, 0.20f));
    public static final ItemEntry SAUSAGE_BISCUIT                     = food("sausage_biscuit", 12, 0.7f);
    public static final ItemEntry SAUSAGE_BISCUIT_BACON               = food("sausage_biscuit_bacon", 13, 0.7f, tips(null, "bacon_ingredient"));
    public static final ItemEntry SAUSAGE_BISCUIT_CHEESE              = food("sausage_biscuit_cheese", 13, 0.7f, tips(null, "cheese_ingredient"));
    public static final ItemEntry SAUSAGE_BISCUIT_CHEESE_BACON        = food("sausage_biscuit_cheese_bacon", 13, 0.7f, tips(null, "cheese_ingredient", "bacon_ingredient"));
    public static final ItemEntry SAUSAGE_BISCUIT_CHEESE_FRIED_EGG    = food("sausage_biscuit_cheese_fried_egg", 14, 0.6f, tips(null, "cheese_ingredient", "fried_egg_ingredient"));
    public static final ItemEntry SAUSAGE_BISCUIT_CHEESE_FRIED_EGG_BACON = food("sausage_biscuit_cheese_fried_egg_bacon", 14, 0.7f, tips(null, "cheese_ingredient", "fried_egg_ingredient", "bacon_ingredient"));
    public static final ItemEntry SAUSAGE_BISCUIT_FRIED_EGG           = food("sausage_biscuit_fried_egg", 13, 0.7f, tips(null, "fried_egg_ingredient"));
    public static final ItemEntry SAUSAGE_BISCUIT_FRIED_EGG_BACON     = food("sausage_biscuit_fried_egg_bacon", 14, 0.6f, tips(null, "fried_egg_ingredient", "bacon_ingredient"));
    public static final ItemEntry SAUSAGE_BISCUIT_SANDWICH            = food("sausage_biscuit_sandwich", 17, 0.5f, fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(COMBUSTION, 1800));
    public static final ItemEntry SAUSAGE_BISCUIT_SANDWICH_BACON      = food("sausage_biscuit_sandwich_bacon", 18, 0.5f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(RAGING, 1800), fx(COMBUSTION, 1800));
    public static final ItemEntry SAUSAGE_BISCUIT_SANDWICH_CHEESE     = food("sausage_biscuit_sandwich_cheese", 18, 0.5f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATED_SHIELD, 1800), fx(COMBUSTION, 1800));
    public static final ItemEntry SAUSAGE_BISCUIT_SANDWICH_CHEESE_BACON = food("sausage_biscuit_sandwich_cheese_bacon", 18, 0.5f, tips(null, "cheese_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATED_SHIELD, 1800), fx(RAGING, 1800), fx(COMBUSTION, 1800, 0, 0.50f));
    public static final ItemEntry SAUSAGE_BISCUIT_SANDWICH_CHEESE_FRIED_EGG = food("sausage_biscuit_sandwich_cheese_fried_egg", 18, 0.5f, tips(null, "cheese_ingredient", "fried_egg_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATED_SHIELD, 1800), fx(BONDING, 1800), fx(COMBUSTION, 1800, 0, 0.50f));
    public static final ItemEntry SAUSAGE_BISCUIT_SANDWICH_CHEESE_FRIED_EGG_BACON = food("sausage_biscuit_sandwich_cheese_fried_egg_bacon", 19, 0.5f, tips(null, "cheese_ingredient", "fried_egg_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(SATIATED_SHIELD, 1800), fx(BONDING, 1800), fx(RAGING, 1800, 0, 0.50f), fx(COMBUSTION, 1800, 0, 0.35f));
    public static final ItemEntry SAUSAGE_BISCUIT_SANDWICH_FRIED_EGG  = food("sausage_biscuit_sandwich_fried_egg", 18, 0.5f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(BONDING, 1800), fx(COMBUSTION, 1800));
    public static final ItemEntry SAUSAGE_BISCUIT_SANDWICH_FRIED_EGG_BACON = food("sausage_biscuit_sandwich_fried_egg_bacon", 19, 0.4f, tips(null, "fried_egg_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 4800), fx(FEAST, 4800), fx(BONDING, 1800), fx(RAGING, 1800), fx(COMBUSTION, 1800, 0, 0.50f));
    public static final ItemEntry SAUSAGE_BITS                        = food("sausage_bits", 3, 0.4f);
    public static final ItemEntry SAUSAGE_CALZONE                     = fastFood("sausage_calzone", 6, 0.6f, tips(null, "cheese_ingredient", "sausage_ingredient"), fx(NOURISHMENT, 600), fx(SATIATED_SHIELD, 600, 0, 0.50f), fx(COMBUSTION, 600, 0, 0.35f));
    public static final ItemEntry SAUSAGE_FISH_PIZZA_SLICE            = food("sausage_fish_pizza_slice", 7, 0.6f, tips(null, "sausage_ingredient", "fish_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(MobEffects.WATER_BREATHING, 900, 0, 0.50f), fx(WARMTH, 900, 0, 0.35f), fx(RECOVERING, 900, 0, 0.25f), fx(SATIATED_SHIELD, 900, 0, 0.20f));
    public static final ItemEntry SAUSAGE_MUSHROOM_PIZZA_SLICE        = food("sausage_mushroom_pizza_slice", 7, 0.6f, tips(null, "sausage_ingredient", "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(FORTUNE, 900, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.35f), fx(WARMTH, 900, 0, 0.25f), fx(RECOVERING, 900, 0, 0.20f), fx(SATIATED_SHIELD, 900, 0, 0.20f));
    public static final ItemEntry SAUSAGE_ONION_PIZZA_SLICE           = food("sausage_onion_pizza_slice", 7, 0.6f, tips(null, "sausage_ingredient", "onion_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900), fx(REPULSION, 900, 0, 0.50f), fx(WARMTH, 900, 0, 0.35f), fx(RECOVERING, 900, 0, 0.25f), fx(SATIATED_SHIELD, 900, 0, 0.20f));
    public static final ItemEntry SAUSAGE_PATTY                       = food("sausage_patty", 5, 0.6f);
    public static final ItemEntry SAUSAGE_PIZZA_SLICE                 = food("sausage_pizza_slice", 6, 0.7f, tips(null, "sausage_ingredient"), fx(NOURISHMENT, 600), fx(WARMTH, 600, 0, 0.50f), fx(RECOVERING, 600, 0, 0.35f), fx(COMBUSTION, 600, 0, 0.25f), fx(SATIATED_SHIELD, 600, 0, 0.20f));
    public static final ItemEntry SAUSAGE_ROLL                        = fastFood("sausage_roll", 3, 0.6f, fx(COMBUSTION, 600, 0, 0.50f));
    public static final ItemEntry SAUSAGE_ROLL_CHEESE                 = fastFood("sausage_roll_cheese", 5, 0.6f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 600), fx(SATIATED_SHIELD, 600, 0, 0.50f), fx(COMBUSTION, 600, 0, 0.35f));
    public static final ItemEntry SCONE                               = food("scone", 2, 0.8f);
    public static final ItemEntry SCONE_APPLE_JAM                     = food("scone_apple_jam", 5, 0.7f, tips(null, "apple_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry SCONE_BERRY_JAM                     = food("scone_berry_jam", 5, 0.8f, tips(null, "berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f));
    public static final ItemEntry SCONE_BUTTER                        = food("scone_butter", 5, 0.9f, tips(null, "butter_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f));
    public static final ItemEntry SCONE_CHORUS_FRUIT_JAM              = food("scone_chorus_fruit_jam", 6, 0.8f, tips(null, "chorus_fruit_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.SLOW_FALLING, 600, 0, 0.35f), fx(MobEffects.JUMP, 600, 0, 0.25f));
    public static final ItemEntry SCONE_GLOW_BERRY_JAM                = food("scone_glow_berry_jam", 5, 0.8f, tips(null, "glow_berry_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 600, 0, 0.35f), fx(MobEffects.GLOWING, 600, 0, 0.25f));
    public static final ItemEntry SCONE_MELON_JAM                     = food("scone_melon_jam", 5, 0.8f, tips(null, "melon_jam_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.REGENERATION, 600, 0, 0.35f));
    public static final ItemEntry SCOTCH_EGG                          = food("scotch_egg", 7, 0.8f, fx(NOURISHMENT, 1200), fx(BONDING, 900), fx(COMBUSTION, 900, 0, 0.50f));
    public static final ItemEntry SCOTCH_EGG_SLICE                    = food("scotch_egg_slice", 7, 0.8f, fx(NOURISHMENT, 1200), fx(BONDING, 900), fx(COMBUSTION, 900, 0, 0.50f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE                = bowlFood("scrambled_eggs_plate", 6, 0.6f, fx(NOURISHMENT, 600), fx(BONDING, 600, 0, 0.50f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE_BACON          = bowlFood("scrambled_eggs_plate_bacon", 8, 0.8f, tips(null, "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(RAGING, 900, 0, 0.35f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE_CHEESE         = bowlFood("scrambled_eggs_plate_cheese", 7, 1.0f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(SATIATED_SHIELD, 900, 0, 0.35f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE_CHEESE_BACON   = bowlFood("scrambled_eggs_plate_cheese_bacon", 9, 0.9f, tips(null, "cheese_ingredient", "bacon_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(SATIATED_SHIELD, 900, 0, 0.35f), fx(RAGING, 900, 0, 0.25f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE_CHEESE_SAUSAGE = bowlFood("scrambled_eggs_plate_cheese_sausage", 9, 1.0f, tips(null, "cheese_ingredient", "sausage_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(SATIATED_SHIELD, 900, 0, 0.35f), fx(COMBUSTION, 900, 0, 0.25f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE_CHEESE_TOMATO  = bowlFood("scrambled_eggs_plate_cheese_tomato", 8, 0.9f, tips(null, "cheese_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(SATIATED_SHIELD, 900, 0, 0.35f), fx(RECOVERING, 900, 0, 0.25f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE_MUSHROOM       = bowlFood("scrambled_eggs_plate_mushroom", 7, 0.6f, tips(null, "mushroom_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(FORTUNE, 900, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 900, 0, 0.25f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE_ONION          = bowlFood("scrambled_eggs_plate_onion", 7, 0.7f, tips(null, "onion_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(REPULSION, 900, 0, 0.35f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE_SAUSAGE        = bowlFood("scrambled_eggs_plate_sausage", 8, 1.0f, tips(null, "sausage_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(COMBUSTION, 900, 0, 0.35f));
    public static final ItemEntry SCRAMBLED_EGGS_PLATE_TOMATO         = bowlFood("scrambled_eggs_plate_tomato", 7, 0.7f, tips(null, "tomato_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(RECOVERING, 900, 0, 0.35f));
    public static final ItemEntry SCRAMBLED_EGG_SANDWICH              = food("scrambled_egg_sandwich", 8, 0.7f, tips(null, "scrambled_egg_ingredient"), fx(NOURISHMENT, 1200), fx(BONDING, 900));
    public static final ItemEntry SHAKSHUKA_BOWL                      = bowlFoodCr("shakshuka_bowl", 9, 0.7f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f), fx(WARMTH, 900, 0, 0.35f), fx(RECOVERING, 900, 0, 0.25f), fx(REPULSION, 900, 0, 0.20f));
    public static final ItemEntry SHORTBREAD_COOKIE                   = food("shortbread_cookie", 1, 0.6f, fx(LOZENGE, 600, 0, 0.50f));
    public static final ItemEntry SHORTBREAD_COOKIE_CARAMEL           = food("shortbread_cookie_caramel", 2, 0.6f, tips(null, "caramel_ingredient"), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f), fx(LOZENGE, 600, 0, 0.50f));
    public static final ItemEntry SHORTBREAD_COOKIE_CARAMEL_CHOCOLATE_GANACHE = food("shortbread_cookie_caramel_chocolate_ganache", 3, 0.6f, tips(null, "caramel_ingredient", "chocolate_ganache_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.35f), fx(LOZENGE, 600, 0, 0.50f));
    public static final ItemEntry SHORTBREAD_COOKIE_SANDWICH_CARAMEL  = food("shortbread_cookie_sandwich_caramel", 3, 0.6f, tips(null, "caramel_ingredient"), fx(MobEffects.DAMAGE_BOOST, 600, 0, 0.50f), fx(LOZENGE, 600, 0, 0.50f));
    public static final ItemEntry SHORTCAKE_SCONE                     = food("shortcake_scone", 5, 0.7f, tips(null, "cream_frosting_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry SHREDDED_BEETROOT                   = plain("shredded_beetroot");
    public static final ItemEntry SHREDDED_CARROT                     = plain("shredded_carrot");
    public static final ItemEntry SHREDDED_POTATO                     = plain("shredded_potato");
    public static final ItemEntry SKIM_MILK_BOTTLE                    = bottle("skim_milk_bottle", 4, 0.5f, fx(NOURISHMENT, 300));
    public static final ItemEntry SLICED_BEETROOT                     = fastFood("sliced_beetroot", 2, 0.3f);
    public static final ItemEntry SLICED_BROWN_MUSHROOM               = fastFood("sliced_brown_mushroom", 1, 0.6f);
    public static final ItemEntry SLICED_BROWN_MUSHROOM_SALT          = fastFood("sliced_brown_mushroom_salt", 1, 0.9f, tips(null, "salt_ingredient"));
    public static final ItemEntry SLICED_CARROT                       = fastFood("sliced_carrot", 2, 0.9f);
    public static final ItemEntry SLICED_CRIMSON_FUNGUS               = fastFood("sliced_crimson_fungus", 2, 0.9f);
    public static final ItemEntry SLICED_CRIMSON_FUNGUS_SALT          = fastFood("sliced_crimson_fungus_salt", 2, 0.9f, tips(null, "salt_ingredient"));
    public static final ItemEntry SLICED_ONION                        = food("sliced_onion", 2, 0.8f);
    public static final ItemEntry SLICED_POTATO                       = fastFood("sliced_potato", 1, 0.3f);
    public static final ItemEntry SLICED_RED_MUSHROOM                 = fastFood("sliced_red_mushroom", 1, 0.6f);
    public static final ItemEntry SLICED_RED_MUSHROOM_SALT            = fastFood("sliced_red_mushroom_salt", 1, 0.9f, tips(null, "salt_ingredient"));
    public static final ItemEntry SLICED_TOMATO                       = fastFood("sliced_tomato", 2, 0.8f);
    public static final ItemEntry SLICED_WARPED_FUNGUS                = fastFood("sliced_warped_fungus", 2, 0.9f);
    public static final ItemEntry SLICED_WARPED_FUNGUS_SALT           = fastFood("sliced_warped_fungus_salt", 2, 0.9f, tips(null, "salt_ingredient"));
    public static final ItemEntry SMALL_BEEF_MEATBALLS                = food("small_beef_meatballs", 4, 0.7f);
    public static final ItemEntry SMALL_PORK_MEATBALLS                = food("small_pork_meatballs", 3, 0.7f);
    public static final ItemEntry SMALL_RABBIT_MEATBALLS              = food("small_rabbit_meatballs", 3, 0.7f);
    public static final ItemEntry SMALL_SLIMEBALLS                    = food("small_slimeballs", 3, 0.7f, fx(SLIDING, 600, 0, 0.50f));
    public static final ItemEntry SMALL_VEGETABLE_MEATBALLS           = food("small_vegetable_meatballs", 3, 0.7f);
    public static final ItemEntry SMORE                               = food("smore", 7, 0.5f, fx(NOURISHMENT, 900), fx(MobEffects.REGENERATION, 900), fx(SUGAR_RUSH, 900, 0, 0.50f), fx(WARMTH, 900, 0, 0.35f), fx(SWEET_HEART, 900, 0, 0.25f));
    public static final ItemEntry SMORES_PIE_SLICE                    = food("smores_pie_slice", 4, 0.5f, fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f));
    public static final ItemEntry SOUR_CREAM_BOTTLE                   = ingredientBottle("sour_cream_bottle");
    public static final ItemEntry SPICY_CHICKEN_NUGGETS               = food("spicy_chicken_nuggets", 7, 0.9f, fx(VIGOR, 900), fx(MobEffects.FIRE_RESISTANCE, 900));
    public static final ItemEntry SPICY_SAUSAGES                      = food("spicy_sausages", 6, 0.4f, fx(COMBUSTION, 600), fx(MobEffects.FIRE_RESISTANCE, 600));
    public static final ItemEntry SPICY_SAUSAGE_ROLL                  = fastFood("spicy_sausage_roll", 4, 0.4f, fx(NOURISHMENT, 600), fx(COMBUSTION, 600, 0, 0.50f), fx(MobEffects.FIRE_RESISTANCE, 600));
    public static final ItemEntry SPICY_SAUSAGE_ROLL_CHEESE           = fastFood("spicy_sausage_roll_cheese", 6, 0.4f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 600), fx(SATIATED_SHIELD, 600, 0, 0.50f), fx(COMBUSTION, 600, 0, 0.35f), fx(MobEffects.FIRE_RESISTANCE, 600));
    public static final ItemEntry SUGAR_CANE_JUICE_BOTTLE             = bottle("sugar_cane_juice_bottle", 2, 1.2f, fx(SUGAR_RUSH, 600, 0, 0.50f));
    public static final ItemEntry SUGAR_DOUGH                         = plain("sugar_dough");
    public static final ItemEntry SUGAR_DOUGH_SMALL                   = plain("sugar_dough_small");
    public static final ItemEntry SWEET_ROLL_BASE                     = food("sweet_roll_base", 4, 0.4f);
}

@SuppressWarnings("unused")
class ItemRegistryT extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry TACO_SAUCE_BOTTLE                   = ingredientBottle("taco_sauce_bottle");
    public static final ItemEntry TACO_SHELL                          = plain("taco_shell");
    public static final ItemEntry TALLOW                              = plain("tallow");
    public static final ItemEntry TART_SHELL                          = food("tart_shell", 2, 0.7f);
    public static final ItemEntry TATER_TOTS                          = food("tater_tots", 4, 0.4f, fx(VIGOR, 600));
    public static final ItemEntry TOAST_BUTTER                        = food("toast_butter", 5, 1.0f, tips(null, "butter_ingredient"), fx(NOURISHMENT, 600), fx(LOZENGE, 600, 0, 0.50f));
    public static final ItemEntry TOAST_PLATE                         = bowlFood("toast_plate", 4, 0.8f, fx(NOURISHMENT, 600));
    public static final ItemEntry TOAST_PLATE_FRIED_EGG               = bowlFood("toast_plate_fried_egg", 7, 0.6f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f));
    public static final ItemEntry TOAST_PLATE_HASH_BROWNS             = bowlFood("toast_plate_hash_browns", 6, 0.9f, fx(NOURISHMENT, 600));
    public static final ItemEntry TOAST_PLATE_HASH_BROWNS_FRIED_EGG   = bowlFood("toast_plate_hash_browns_fried_egg", 8, 0.5f, tips(null, "fried_egg_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(BONDING, 900, 0, 0.50f));
    public static final ItemEntry TOAST_SLICE                         = fastFood("toast_slice", 4, 0.8f, fx(NOURISHMENT, 600));
    public static final ItemEntry TOFFEE                              = fastFood("toffee", 1, 1.0f, fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f));
    public static final ItemEntry TOFFEE_APPLE                        = food("toffee_apple", 7, 0.8f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.MOVEMENT_SPEED, 900), fx(ANIMAL_CHARM, 900, 0, 0.50f));
    public static final ItemEntry TOFFEE_APPLE_SLICE                  = fastFood("toffee_apple_slice", 4, 0.5f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry TOFFEE_BERRIES                      = food("toffee_berries", 7, 0.8f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.MOVEMENT_SPEED, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry TOFFEE_CHIPS                        = plain("toffee_chips");
    public static final ItemEntry TOFFEE_CHIP_CANNOLI                 = food("toffee_chip_cannoli", 6, 0.8f, tips(null, "ricotta_ingredient", "toffee_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f));
    public static final ItemEntry TOFFEE_CHIP_CHOCOLATE_CANNOLI       = food("toffee_chip_chocolate_cannoli", 7, 0.9f, tips(null, "ricotta_ingredient", "toffee_chips_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(MobEffects.MOVEMENT_SPEED, 900, 0, 0.50f));
    public static final ItemEntry TOFFEE_CHIP_CHOCOLATE_COOKIE        = food("toffee_chip_chocolate_cookie", 3, 0.7f, tips(null, "toffee_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f));
    public static final ItemEntry TOFFEE_CHIP_CHOCOLATE_MILKSHAKE_BOTTLE = bottle("toffee_chip_chocolate_milkshake_bottle", 6, 1.2f, tips(null, "toffee_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry TOFFEE_CHIP_COOKIE                  = food("toffee_chip_cookie", 2, 0.6f, tips(null, "toffee_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f));
    public static final ItemEntry TOFFEE_CHIP_ICE_CREAM_CONE          = fastFood("toffee_chip_ice_cream_cone", 3, 1.2f, tips(null, "toffee_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(TUNDRA_STRIDER, 600, 0, 0.35f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.25f));
    public static final ItemEntry TOFFEE_CHIP_MILKSHAKE_BOTTLE        = bottle("toffee_chip_milkshake_bottle", 5, 1.2f, tips(null, "toffee_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry TOFFEE_CHIP_MINI_WAFFLE             = fastFood("toffee_chip_mini_waffle", 3, 1.2f, tips(null, "toffee_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f), fx(MobEffects.LUCK, 600, 0, 0.50f));
    public static final ItemEntry TOFFEE_CHIP_MUFFIN                  = fastFood("toffee_chip_muffin", 4, 0.7f, tips(null, "toffee_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f));
    public static final ItemEntry TOFFEE_CHOCOLATE                    = food("toffee_chocolate", 6, 0.6f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry TOFFEE_CHOCOLATE_PASTRY             = food("toffee_chocolate_pastry", 9, 1.0f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.MOVEMENT_SPEED, 900), fx(SUGAR_RUSH, 900, 0, 0.50f));
    public static final ItemEntry TOFFEE_CHOCOLATE_SWEET_ROLL         = food("toffee_chocolate_sweet_roll", 6, 0.7f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry TOFFEE_DARK_CHOCOLATE               = food("toffee_dark_chocolate", 7, 0.6f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 900), fx(MobEffects.MOVEMENT_SPEED, 900), fx(STIMULATION, 900, 0, 0.50f));
    public static final ItemEntry TOFFEE_FUDGE                        = food("toffee_fudge", 4, 0.5f, fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f));
    public static final ItemEntry TOFFEE_FUDGE_ICE_CREAM_BOWL         = bowlFood("toffee_fudge_ice_cream_bowl", 6, 1.2f, tips(null, "toffee_fudge_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry TOFFEE_MARSHMALLOW_STICK            = stickFood("toffee_marshmallow_stick", 4, 0.2f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f));
    public static final ItemEntry TOFFEE_PASTRY                       = food("toffee_pastry", 2, 0.8f, tips(null, "toffee_ingredient"), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f));
    public static final ItemEntry TOFFEE_PRETZEL_STICK                = fastFood("toffee_pretzel_stick", 3, 0.5f, tips(null, "toffee_ingredient"), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f));
    public static final ItemEntry TOFFEE_SWEET_ROLL                   = food("toffee_sweet_roll", 5, 0.6f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f));
    public static final ItemEntry TOFFEE_TOAST                        = food("toffee_toast", 5, 0.8f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f));
    public static final ItemEntry TOFFEE_WHITE_CHOCOLATE              = food("toffee_white_chocolate", 6, 0.7f, tips(null, "toffee_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.MOVEMENT_SPEED, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry TOMATO_CREAM_SOUP_BOWL              = bowlFoodCr("tomato_cream_soup_bowl", 7, 0.7f, fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(RECOVERING, 900, 0, 0.50f));
    public static final ItemEntry TOMATO_CREAM_SOUP_BOWL_CHEESE       = bowlFood("tomato_cream_soup_bowl_cheese", 9, 0.9f, tips(null, "cheese_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(SATIATED_SHIELD, 900, 0, 0.50f), fx(RECOVERING, 900, 0, 0.35f));
    public static final ItemEntry TOMATO_CREAM_SOUP_BOWL_CROUTONS     = bowlFood("tomato_cream_soup_bowl_croutons", 8, 0.8f, tips(null, "croutons_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(MINING, 900, 0, 0.50f), fx(RECOVERING, 900, 0, 0.35f));
    public static final ItemEntry TOMATO_CREAM_SOUP_BOWL_SOUR_CREAM   = bowlFood("tomato_cream_soup_bowl_sour_cream", 9, 0.8f, tips(null, "sour_cream_ingredient"), fx(NOURISHMENT, 1200), fx(SATIATION, 900), fx(ASTRINGENT, 900, 0, 0.50f), fx(RECOVERING, 900, 0, 0.35f));
    public static final ItemEntry TRAIL_MIX                           = fastFood("trail_mix", 3, 0.6f, fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(CHARISMA, 600, 0, 0.25f));
    public static final ItemEntry TROPICAL_FISH_SLICE                 = fastFood("tropical_fish_slice", 3, 0.8f);
}

@SuppressWarnings("unused")
class ItemRegistryU extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry UNBREADED_CHICKEN_PATTY             = plain("unbreaded_chicken_patty");
}

@SuppressWarnings("unused")
class ItemRegistryV extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry VEGETABLE_BUN                       = food("vegetable_bun", 7, 0.6f);
    public static final ItemEntry VEGETABLE_BUN_CHEESE                = food("vegetable_bun_cheese", 8, 0.8f, tips(null, "cheese_ingredient"));
    public static final ItemEntry VEGETABLE_BUN_CHEESE_LETTUCE        = food("vegetable_bun_cheese_lettuce", 9, 0.8f, tips(null, "cheese_ingredient", "lettuce_ingredient"));
    public static final ItemEntry VEGETABLE_BUN_CHEESE_LETTUCE_TOMATO = food("vegetable_bun_cheese_lettuce_tomato", 9, 0.8f, tips(null, "cheese_ingredient", "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry VEGETABLE_BUN_CHEESE_TOMATO         = food("vegetable_bun_cheese_tomato", 9, 0.7f, tips(null, "cheese_ingredient", "tomato_ingredient"));
    public static final ItemEntry VEGETABLE_BUN_LETTUCE               = food("vegetable_bun_lettuce", 8, 0.5f, tips(null, "lettuce_ingredient"));
    public static final ItemEntry VEGETABLE_BUN_LETTUCE_TOMATO        = food("vegetable_bun_lettuce_tomato", 8, 0.6f, tips(null, "lettuce_ingredient", "tomato_ingredient"));
    public static final ItemEntry VEGETABLE_BUN_TOMATO                = food("vegetable_bun_tomato", 8, 0.5f, tips(null, "tomato_ingredient"));
    public static final ItemEntry VEGETABLE_BURGER                    = food("vegetable_burger", 9, 0.7f, fx(NOURISHMENT, 1200), fx(FORTUNE, 900), fx(MobEffects.NIGHT_VISION, 900, 0, 0.50f), fx(REPULSION, 900, 0, 0.35f), fx(FARMERS_BLESSING, 900));
    public static final ItemEntry VEGETABLE_BURGER_LETTUCE            = food("vegetable_burger_lettuce", 10, 0.7f, tips(null, "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(REFRESHING, 1200), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f), fx(REPULSION, 1200, 0, 0.35f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry VEGETABLE_BURGER_LETTUCE_TOMATO     = food("vegetable_burger_lettuce_tomato", 10, 0.8f, tips(null, "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(REFRESHING, 1200), fx(RECOVERING, 1200), fx(FORTUNE, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(REPULSION, 1200, 0, 0.25f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry VEGETABLE_BURGER_TOMATO             = food("vegetable_burger_tomato", 10, 0.7f, tips(null, "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(RECOVERING, 1200), fx(FORTUNE, 1200), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.50f), fx(REPULSION, 1200, 0, 0.35f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry VEGETABLE_CHEESEBURGER              = food("vegetable_cheeseburger", 11, 0.9f, fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(FORTUNE, 1200, 0, 0.50f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.35f), fx(REPULSION, 1200, 0, 0.25f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry VEGETABLE_CHEESEBURGER_LETTUCE      = food("vegetable_cheeseburger_lettuce", 11, 0.9f, tips(null, "lettuce_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REFRESHING, 1200, 0, 0.50f), fx(FORTUNE, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f), fx(REPULSION, 1200, 0, 0.20f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry VEGETABLE_CHEESEBURGER_LETTUCE_TOMATO = food("vegetable_cheeseburger_lettuce_tomato", 12, 0.8f, tips(null, "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(REFRESHING, 1200, 0, 0.50f), fx(RECOVERING, 1200, 0, 0.35f), fx(FORTUNE, 1200, 0, 0.25f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.20f), fx(REPULSION, 1200, 0, 0.20f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry VEGETABLE_CHEESEBURGER_TOMATO       = food("vegetable_cheeseburger_tomato", 11, 0.9f, tips(null, "tomato_ingredient"), fx(NOURISHMENT, 2400), fx(SATIATED_SHIELD, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1), fx(RECOVERING, 1200, 0, 0.50f), fx(FORTUNE, 1200, 0, 0.35f), fx(MobEffects.NIGHT_VISION, 1200, 0, 0.25f), fx(REPULSION, 1200, 0, 0.20f), fx(FARMERS_BLESSING, 1200));
    public static final ItemEntry VEGETABLE_MEATBALL                  = food("vegetable_meatball", 3, 0.7f);
    public static final ItemEntry VEGETABLE_MEATBALL_SANDWICH         = food("vegetable_meatball_sandwich", 9, 0.4f, tips(null, "vegetable_meatballs_ingredient"), fx(NOURISHMENT, 1200), fx(FARMERS_BLESSING, 900));
    public static final ItemEntry VEGETABLE_MEATBALL_STICK_1          = stickFood("vegetable_meatball_stick_1", 5, 0.6f, fx(FORTUNE, 600), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(REPULSION, 600, 0, 0.35f), fx(FARMERS_BLESSING, 600));
    public static final ItemEntry VEGETABLE_MEATBALL_STICK_2          = stickFood("vegetable_meatball_stick_2", 6, 0.8f, fx(FORTUNE, 600), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(REPULSION, 600, 0, 0.35f), fx(FARMERS_BLESSING, 600));
    public static final ItemEntry VEGETABLE_MEATBALL_STICK_3          = stickFood("vegetable_meatball_stick_3", 6, 1.2f, fx(FORTUNE, 600), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(REPULSION, 600, 0, 0.35f), fx(FARMERS_BLESSING, 600));
    public static final ItemEntry VEGETABLE_OIL_BOTTLE                = ingredientBottle("vegetable_oil_bottle");
    public static final ItemEntry VEGETABLE_PATTY                     = food("vegetable_patty", 4, 0.4f);
    public static final ItemEntry VEGETABLE_SANDWICH_BEETROOT_LETTUCE = food("vegetable_sandwich_beetroot_lettuce", 9, 0.4f, tips(null, "beetroot_ingredient", "lettuce_ingredient"), fx(NOURISHMENT, 1200), fx(BALANCED, 900), fx(REFRESHING, 900, 0, 0.50f), fx(FARMERS_BLESSING, 900));
    public static final ItemEntry VEGETABLE_SANDWICH_LETTUCE_TOMATO   = food("vegetable_sandwich_lettuce_tomato", 8, 0.6f, tips(null, "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 1200), fx(REFRESHING, 900), fx(RECOVERING, 900, 0, 0.50f), fx(FARMERS_BLESSING, 900));
    public static final ItemEntry VEGETABLE_WRAP_ONION_LETTUCE_TOMATO = food("vegetable_wrap_onion_lettuce_tomato", 9, 0.8f, tips(null, "onion_ingredient", "lettuce_ingredient", "tomato_ingredient"), fx(NOURISHMENT, 1200), fx(REPULSION, 900), fx(REFRESHING, 900, 0, 0.50f), fx(RECOVERING, 900, 0, 0.35f), fx(FARMERS_BLESSING, 900));
    public static final ItemEntry VINEGAR_BOTTLE                      = ingredientBottle("vinegar_bottle");
}

@SuppressWarnings("unused")
class ItemRegistryW extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry WAFFLE_CONE                         = fastFood("waffle_cone", 2, 1.0f);
    public static final ItemEntry WHEAT_BRAN                          = plain("wheat_bran");
    public static final ItemEntry WHEAT_DOUGH_SMALL                   = plain("wheat_dough_small");
    public static final ItemEntry WHEY_BOTTLE                         = bottle("whey_bottle", 4, 0.5f, fx(NOURISHMENT, 600));
    public static final ItemEntry WHEY_CHEESE_SLICE                   = fastFood("whey_cheese_slice", 2, 0.3f);
    public static final ItemEntry WHEY_POWDER                         = plain("whey_powder");
    public static final ItemEntry WHITE_CHOCOLATE_APPLE               = food("white_chocolate_apple", 7, 1.1f, tips(null, "white_chocolate_ingredient"), fx(NOURISHMENT, 900), fx(SWEETENING, 900), fx(ANIMAL_CHARM, 900, 0, 0.50f));
    public static final ItemEntry WHITE_CHOCOLATE_APPLE_SLICE         = fastFood("white_chocolate_apple_slice", 5, 0.8f, tips(null, "white_chocolate_ingredient"), fx(NOURISHMENT, 600), fx(SWEETENING, 600, 0, 0.50f), fx(ANIMAL_CHARM, 600, 0, 0.35f));
    public static final ItemEntry WHITE_CHOCOLATE_BERRIES             = food("white_chocolate_berries", 7, 0.9f, tips(null, "white_chocolate_ingredient"), fx(NOURISHMENT, 900), fx(SWEETENING, 900), fx(SWEET_HEART, 900, 0, 0.50f));
    public static final ItemEntry WHITE_CHOCOLATE_BOTTLE              = bottle("white_chocolate_bottle", 7, 0.5f, fx(NOURISHMENT, 900), fx(SWEETENING, 900));
    public static final ItemEntry WHITE_CHOCOLATE_CHIPS               = plain("white_chocolate_chips");
    public static final ItemEntry WHITE_CHOCOLATE_CHIP_CANNOLI        = food("white_chocolate_chip_cannoli", 6, 1.2f, tips(null, "ricotta_ingredient", "white_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry WHITE_CHOCOLATE_CHIP_CHOCOLATE_CANNOLI = food("white_chocolate_chip_chocolate_cannoli", 7, 1.0f, tips(null, "ricotta_ingredient", "white_chocolate_chips_ingredient"), fx(NOURISHMENT, 900), fx(SUGAR_RUSH, 900), fx(SWEETENING, 900, 0, 0.50f));
    public static final ItemEntry WHITE_CHOCOLATE_CHIP_CHOCOLATE_COOKIE = food("white_chocolate_chip_chocolate_cookie", 3, 0.7f, tips(null, "white_chocolate_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry WHITE_CHOCOLATE_CHIP_CHOCOLATE_MILKSHAKE_BOTTLE = bottle("white_chocolate_chip_chocolate_milkshake_bottle", 6, 1.2f, tips(null, "white_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry WHITE_CHOCOLATE_CHIP_COOKIE         = food("white_chocolate_chip_cookie", 2, 0.8f, tips(null, "white_chocolate_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry WHITE_CHOCOLATE_CHIP_ICE_CREAM_CONE = fastFood("white_chocolate_chip_ice_cream_cone", 3, 1.2f, tips(null, "white_chocolate_chips_ingredient"), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry WHITE_CHOCOLATE_CHIP_MILKSHAKE_BOTTLE = bottle("white_chocolate_chip_milkshake_bottle", 6, 1.2f, tips(null, "white_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f), fx(TUNDRA_STRIDER, 600, 0, 0.25f));
    public static final ItemEntry WHITE_CHOCOLATE_CHIP_MINI_WAFFLE    = fastFood("white_chocolate_chip_mini_waffle", 4, 1.2f, tips(null, "white_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f), fx(MobEffects.LUCK, 600));
    public static final ItemEntry WHITE_CHOCOLATE_CHIP_MUFFIN         = fastFood("white_chocolate_chip_muffin", 4, 1.0f, tips(null, "white_chocolate_chips_ingredient"), fx(NOURISHMENT, 600), fx(SUGAR_RUSH, 600, 0, 0.50f), fx(SWEETENING, 600, 0, 0.35f));
    public static final ItemEntry WHITE_CHOCOLATE_CHOCOLATE_PASTRY    = food("white_chocolate_chocolate_pastry", 9, 0.9f, tips(null, "white_chocolate_ingredient"), fx(NOURISHMENT, 900), fx(SWEETENING, 900), fx(SUGAR_RUSH, 900, 0, 0.50f));
    public static final ItemEntry WHITE_CHOCOLATE_FUDGE               = food("white_chocolate_fudge", 3, 0.7f, fx(SWEETENING, 600, 0, 0.50f), fx(SUGAR_RUSH, 600, 0, 0.35f));
    public static final ItemEntry WHITE_CHOCOLATE_GANACHE_BOTTLE      = ingredientBottle("white_chocolate_ganache_bottle");
    public static final ItemEntry WHITE_CHOCOLATE_GANACHE_TART        = food("white_chocolate_ganache_tart", 5, 0.9f, tips(null, "white_chocolate_ganache_ingredient"), fx(NOURISHMENT, 600), fx(SWEETENING, 600, 0, 0.50f));
    public static final ItemEntry WHITE_CHOCOLATE_MARSHMALLOW_STICK   = stickFood("white_chocolate_marshmallow_stick", 5, 0.6f, tips(null, "white_chocolate_ingredient"), fx(NOURISHMENT, 600), fx(SWEETENING, 600, 0, 0.50f), fx(WARMTH, 600, 0, 0.35f));
    public static final ItemEntry WHITE_CHOCOLATE_PASTRY              = food("white_chocolate_pastry", 8, 1.1f, tips(null, "white_chocolate_ingredient"), fx(NOURISHMENT, 900), fx(SWEETENING, 900));
    public static final ItemEntry WHITE_CHOCOLATE_PRETZEL_STICK       = fastFood("white_chocolate_pretzel_stick", 5, 0.8f, tips(null, "white_chocolate_ingredient"), fx(SWEETENING, 600), fx(MobEffects.MOVEMENT_SPEED, 600));
    public static final ItemEntry WHITE_CHOCOLATE_TOAST               = food("white_chocolate_toast", 6, 1.1f, tips(null, "white_chocolate_ingredient"), fx(NOURISHMENT, 600), fx(SWEETENING, 600, 0, 0.50f));
    public static final ItemEntry WHITE_CHOCOLATE_TRUFFLE             = food("white_chocolate_truffle", 3, 1.0f, fx(SWEETENING, 600, 0, 0.50f));
}

@SuppressWarnings("unused")
class ItemRegistryY extends ItemRegistryBase {
    static void init() {}

    public static final ItemEntry YELLOW_GELATIN_DESSERT_SLICE        = fastFood("yellow_gelatin_dessert_slice", 5, 0.3f, fx(NOURISHMENT, 600));
    public static final ItemEntry YOGURT_BOTTLE                       = bottle("yogurt_bottle", 4, 0.5f, fx(NOURISHMENT, 600), fx(PRESERVATION, 600));
    public static final ItemEntry YOGURT_BOWL                         = bowlFood("yogurt_bowl", 4, 0.5f, fx(NOURISHMENT, 600), fx(PRESERVATION, 600));
    public static final ItemEntry YOGURT_BOWL_BERRY                   = bowlFood("yogurt_bowl_berry", 5, 0.5f, tips(null, "berry_ingredient"), fx(NOURISHMENT, 600), fx(SWEET_HEART, 600, 0, 0.50f), fx(PRESERVATION, 600));
    public static final ItemEntry YOGURT_BOWL_CHORUS_FRUIT            = bowlFood("yogurt_bowl_chorus_fruit", 6, 0.5f, tips(null, "chorus_fruit_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.SLOW_FALLING, 600, 0, 0.50f), fx(MobEffects.JUMP, 600, 0, 0.35f), fx(PRESERVATION, 600));
    public static final ItemEntry YOGURT_BOWL_GLOW_BERRY              = bowlFood("yogurt_bowl_glow_berry", 5, 0.5f, tips(null, "glow_berry_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.NIGHT_VISION, 600, 0, 0.50f), fx(MobEffects.GLOWING, 600, 0, 0.35f), fx(PRESERVATION, 600));
    public static final ItemEntry YOGURT_BOWL_HONEY                   = bowlFood("yogurt_bowl_honey", 6, 0.5f, tips(null, "honey_ingredient"), fx(NOURISHMENT, 600), fx(MobEffects.REGENERATION, 600, 0, 0.50f), fx(SWEET_HEART, 600, 0, 0.35f), fx(PRESERVATION, 600));
    public static final ItemEntry YORKSHIRE_PUDDING                   = food("yorkshire_pudding", 4, 0.6f, fx(NOURISHMENT, 600));
    public static final ItemEntry YORKSHIRE_PUDDING_GRAVY             = food("yorkshire_pudding_gravy", 8, 0.5f, tips(null, "gravy_ingredient"), fx(NOURISHMENT, 1200), fx(STOUT_HEART, 900));
    public static final ItemEntry YORKSHIRE_PUDDING_SAUSAGE           = food("yorkshire_pudding_sausage", 8, 0.6f, tips(null, "sausage_ingredient"), fx(NOURISHMENT, 1200), fx(COMBUSTION, 900));
    public static final ItemEntry YORKSHIRE_PUDDING_SAUSAGE_GRAVY     = food("yorkshire_pudding_sausage_gravy", 11, 0.7f, tips(null, "sausage_ingredient", "gravy_ingredient"), fx(NOURISHMENT, 2400), fx(COMBUSTION, 1200), fx(STOUT_HEART, 1200), fx(MobEffects.DAMAGE_BOOST, 1200, 1, 0.50f));
}