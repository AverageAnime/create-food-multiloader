package dev.averageanime.neoforge.block.type.plate;

import dev.averageanime.CreateFoodCommon;
import dev.averageanime.block.type.plate.PlateSliceInteraction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.item.context.UseOnContext;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;

@EventBusSubscriber(modid = CreateFoodCommon.MOD_ID)
public class PlateSliceEvents {

    @SubscribeEvent
    public static void onUseItemOnBlock(UseItemOnBlockEvent event) {
        UseOnContext ctx = event.getUseOnContext();
        InteractionResult result = PlateSliceInteraction.tryInteract(ctx.getPlayer(), ctx.getLevel(),
                ctx.getHand(), ctx.getClickedPos(), ctx.getLevel().getBlockState(ctx.getClickedPos()));
        if (result == InteractionResult.SUCCESS) {
            event.cancelWithResult(ItemInteractionResult.SUCCESS);
        } else if (result == InteractionResult.CONSUME) {
            event.cancelWithResult(ItemInteractionResult.CONSUME);
        }
    }
}
