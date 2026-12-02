package dev.averageanime.neoforge.item.type;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Set;
import dev.averageanime.item.type.EffectFood;

public class NeoForgeEffectFood extends EffectFood {

    public NeoForgeEffectFood(Properties properties) {
        super(properties);
    }

    public NeoForgeEffectFood(Properties properties, Set<String> existingEffectIds) {
        super(properties, existingEffectIds);
    }

    public NeoForgeEffectFood(Properties properties, Set<String> existingEffectIds, List<DeferredFx> deferredEffects) {
        super(properties, existingEffectIds, deferredEffects);
    }

    public NeoForgeEffectFood(Properties properties, Set<String> existingEffectIds, List<DeferredFx> deferredEffects,
                      dev.averageanime.util.Tooltips.TooltipSpec tip) {
        super(properties, existingEffectIds, deferredEffects, tip);
    }

    // Overrides NeoForge's IItemExtension.getFoodProperties so external mods reading nutrition off
    // this item (AppleSkin, tooltip renderers) see the config-overridden value. Fabric has no
    // equivalent hook, hence no Fabric-side override of this method.
    @Nullable
    @Override
    public FoodProperties getFoodProperties(@NotNull ItemStack stack, @Nullable LivingEntity entity) {
        FoodProperties base = super.getFoodProperties(stack, entity);
        if (base == null) return null;
        return applyNutritionOverride(base, BuiltInRegistries.ITEM.getKey(this).getPath());
    }
}
