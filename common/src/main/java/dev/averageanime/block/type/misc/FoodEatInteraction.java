package dev.averageanime.block.type.misc;

import dev.averageanime.block.type.bowl.GenericDisplayBowlBlock;
import dev.averageanime.block.type.display.FoodBlock;
import dev.averageanime.block.type.plate.GenericDisplayPlateBlock;
import dev.averageanime.createfood.lib.block.GenericDisplayBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Shift-left-click eats from a placed food. On the client this only checks that there is something edible
 * to claim the click for; the server does the eating. Returns whether the click was taken.
 */
public final class FoodEatInteraction {

    private FoodEatInteraction() {}

    public static boolean tryEat(Player player, Level level, BlockPos pos, BlockState state) {
        if (!player.isShiftKeyDown()) return false;
        Block block = state.getBlock();

        if (block instanceof GenericDisplayPlateBlock plate) {
            return level.isClientSide() ? displaysFood(level, pos) : plate.tryEat(player, level, pos);
        }
        if (block instanceof GenericDisplayBowlBlock bowl) {
            return level.isClientSide() ? displaysFood(level, pos) : bowl.tryEat(player, level, pos);
        }
        if (block instanceof FoodBlock food) {
            return level.isClientSide()
                    ? new ItemStack(food.displayItem.get()).has(DataComponents.FOOD)
                    : food.tryEat(player, level, pos, state);
        }
        return false;
    }

    private static boolean displaysFood(Level level, BlockPos pos) {
        return level.getBlockEntity(pos) instanceof GenericDisplayBlockEntity be
                && !be.isEmpty() && be.getDisplayedItem().has(DataComponents.FOOD);
    }
}
