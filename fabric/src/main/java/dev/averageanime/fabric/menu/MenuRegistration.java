package dev.averageanime.fabric.menu;

import dev.averageanime.CreateFoodCommon;
import dev.averageanime.fabric.block.type.blockentity.FabricClothSackBlockEntity;
import dev.averageanime.fabric.block.type.blockentity.FabricRationBoxBlockEntity;
import dev.averageanime.fabric.menu.type.item.FabricClothSackItemMenu;
import dev.averageanime.fabric.menu.type.block.FabricClothSackBlockMenu;
import dev.averageanime.fabric.menu.type.item.FabricRationBoxItemMenu;
import dev.averageanime.fabric.menu.type.block.FabricRationBoxBlockMenu;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;


public class MenuRegistration {

    public static MenuType<FabricRationBoxBlockMenu> RATION_BOX;
    public static MenuType<FabricClothSackBlockMenu> CLOTH_SACK;
    public static MenuType<FabricRationBoxItemMenu> RATION_BOX_ITEM;
    public static MenuType<FabricClothSackItemMenu> CLOTH_SACK_ITEM;

    public static void init() {
        RATION_BOX = Registry.register(BuiltInRegistries.MENU,
                ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, "ration_box"),
                new ExtendedScreenHandlerType<>((syncId, inv, pos) -> {
                    FabricRationBoxBlockEntity be = null;
                    if (inv.player.level().getBlockEntity(pos) instanceof FabricRationBoxBlockEntity rb) be = rb;
                    return new FabricRationBoxBlockMenu(syncId, inv, be);
                }, BlockPos.STREAM_CODEC));

        CLOTH_SACK = Registry.register(BuiltInRegistries.MENU,
                ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, "cloth_sack"),
                new ExtendedScreenHandlerType<>((syncId, inv, pos) -> {
                    FabricClothSackBlockEntity be = null;
                    if (inv.player.level().getBlockEntity(pos) instanceof FabricClothSackBlockEntity cs) be = cs;
                    return new FabricClothSackBlockMenu(syncId, inv, be);
                }, BlockPos.STREAM_CODEC));

        RATION_BOX_ITEM = Registry.register(BuiltInRegistries.MENU,
                ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, "ration_box_item"),
                new ExtendedScreenHandlerType<>(FabricRationBoxItemMenu::new,
                        ByteBufCodecs.VAR_INT));

        CLOTH_SACK_ITEM = Registry.register(BuiltInRegistries.MENU,
                ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, "cloth_sack_item"),
                new ExtendedScreenHandlerType<>(FabricClothSackItemMenu::new,
                        ByteBufCodecs.VAR_INT));
    }
}
