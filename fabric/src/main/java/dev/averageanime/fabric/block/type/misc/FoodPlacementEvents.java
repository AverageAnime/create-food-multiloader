package dev.averageanime.fabric.block.type.misc;

import dev.averageanime.block.type.display.FoodBlock;
import dev.averageanime.block.type.misc.FoodEatInteraction;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.InteractionResult;

public class FoodPlacementEvents {
    public static void register() {
        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
            InteractionResult result = FoodBlock.Registry.tryPlace(
                    player, level, hand,
                    hitResult.getBlockPos(),
                    level.getBlockState(hitResult.getBlockPos()),
                    hitResult.getDirection()
            );
            return result != null ? result : InteractionResult.PASS;
        });

        AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) ->
                FoodEatInteraction.tryEat(player, level, pos, level.getBlockState(pos))
                        ? InteractionResult.SUCCESS : InteractionResult.PASS);
    }
}
