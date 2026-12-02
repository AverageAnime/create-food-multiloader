package dev.averageanime.neoforge.menu;

import dev.averageanime.CreateFoodCommon;
import dev.averageanime.neoforge.block.type.blockentity.NeoForgeClothSackBlockEntity;
import dev.averageanime.neoforge.block.type.blockentity.NeoForgeRationBoxBlockEntity;
import dev.averageanime.neoforge.menu.type.item.NeoForgeClothSackItemMenu;
import dev.averageanime.neoforge.menu.type.block.NeoForgeClothSackBlockMenu;
import dev.averageanime.neoforge.menu.type.item.NeoForgeRationBoxItemMenu;
import dev.averageanime.neoforge.menu.type.block.NeoForgeRationBoxBlockMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MenuRegistration {

    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, CreateFoodCommon.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<NeoForgeRationBoxBlockMenu>>
        RATION_BOX = MENUS.register("ration_box",
            () -> IMenuTypeExtension.create((windowId, inv, data) -> {
                // The block can be gone by the time the packet arrives; the menu then shows only the player inventory.
                NeoForgeRationBoxBlockEntity be = inv.player.level().getBlockEntity(data.readBlockPos())
                        instanceof NeoForgeRationBoxBlockEntity rb ? rb : null;
                return new NeoForgeRationBoxBlockMenu(windowId, inv, be);
            }));

    public static final DeferredHolder<MenuType<?>, MenuType<NeoForgeClothSackBlockMenu>>
        CLOTH_SACK = MENUS.register("cloth_sack",
            () -> IMenuTypeExtension.create((windowId, inv, data) -> {
                NeoForgeClothSackBlockEntity be = inv.player.level().getBlockEntity(data.readBlockPos())
                        instanceof NeoForgeClothSackBlockEntity cs ? cs : null;
                return new NeoForgeClothSackBlockMenu(windowId, inv, be);
            }));

    public static final DeferredHolder<MenuType<?>, MenuType<NeoForgeClothSackItemMenu>>
        CLOTH_SACK_ITEM = MENUS.register("cloth_sack_item",
            () -> IMenuTypeExtension.create((windowId, inv, data) ->
                new NeoForgeClothSackItemMenu(windowId, inv, data.readInt())));

    public static final DeferredHolder<MenuType<?>, MenuType<NeoForgeRationBoxItemMenu>>
        RATION_BOX_ITEM = MENUS.register("ration_box_item",
            () -> IMenuTypeExtension.create((windowId, inv, data) ->
                new NeoForgeRationBoxItemMenu(windowId, inv, data.readInt())));

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
