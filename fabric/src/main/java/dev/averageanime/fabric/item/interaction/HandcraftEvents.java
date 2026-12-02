package dev.averageanime.fabric.item.interaction;

import dev.averageanime.item.interaction.HandcraftInteraction;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.ItemStack;

public class HandcraftEvents {

    public static void register() {
        // On a block face the off-hand's placement comes through this callback, not UseItemCallback.
        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
            if (hand != InteractionHand.OFF_HAND) return InteractionResult.PASS;
            if (level.isClientSide()) return InteractionResult.PASS;
            if (!(player instanceof ServerPlayer serverPlayer)) return InteractionResult.PASS;

            return HandcraftInteraction.consumeRecentTwoHandCraft(serverPlayer, level)
                    ? InteractionResult.SUCCESS : InteractionResult.PASS;
        });

        UseItemCallback.EVENT.register((player, level, hand) -> {
            if (level.isClientSide()) return InteractionResultHolder.pass(player.getItemInHand(hand));
            if (!(player instanceof ServerPlayer serverPlayer)) {
                return InteractionResultHolder.pass(player.getItemInHand(hand));
            }

            boolean used = HandcraftInteraction.tryUse(serverPlayer, level, hand);
            ItemStack held = serverPlayer.getItemInHand(hand);
            return used ? InteractionResultHolder.success(held) : InteractionResultHolder.pass(held);
        });
    }
}
