package dev.averageanime.fabric.block.type.plate;

import dev.averageanime.block.type.plate.PlateSliceInteraction;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;

public class PlateSliceEvents {
    public static void register() {
        UseBlockCallback.EVENT.register((player, level, hand, hitResult) ->
                PlateSliceInteraction.tryInteract(player, level, hand,
                        hitResult.getBlockPos(), level.getBlockState(hitResult.getBlockPos())));
    }
}
