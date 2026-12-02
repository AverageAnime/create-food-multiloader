package dev.averageanime.neoforge.block.type.misc;

import dev.averageanime.CreateFoodCommon;
import dev.averageanime.block.type.display.FoodBlock;
import dev.averageanime.block.type.misc.FoodEatInteraction;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.item.context.UseOnContext;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;

@EventBusSubscriber(modid = CreateFoodCommon.MOD_ID)
public class FoodPlacementEvents {

    @SubscribeEvent
    public static void onUseItemOnBlock(UseItemOnBlockEvent event) {
        UseOnContext ctx = event.getUseOnContext();
        boolean handled = FoodBlock.Registry.tryPlace(
                ctx.getPlayer(),
                ctx.getLevel(),
                ctx.getHand(),
                ctx.getClickedPos(),
                ctx.getLevel().getBlockState(ctx.getClickedPos()),
                ctx.getClickedFace()
        ) != null;
        if (handled) {
            event.cancelWithResult(ItemInteractionResult.sidedSuccess(ctx.getLevel().isClientSide()));
        }
    }

    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (FoodEatInteraction.tryEat(event.getEntity(), event.getLevel(), event.getPos(),
                event.getLevel().getBlockState(event.getPos()))) {
            event.setCanceled(true);
        }
    }
}
