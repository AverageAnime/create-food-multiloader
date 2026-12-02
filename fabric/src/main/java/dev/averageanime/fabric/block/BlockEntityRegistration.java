package dev.averageanime.fabric.block;

import dev.averageanime.CreateFoodCommon;
import dev.averageanime.createfood.lib.block.GenericDisplayBlockEntity;
import dev.averageanime.block.type.blockentity.LargeBowlBlockEntity;
import dev.averageanime.fabric.block.type.blockentity.FabricClothSackBlockEntity;
import dev.averageanime.fabric.block.type.blockentity.FabricRationBoxBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;


public class BlockEntityRegistration {

    public static BlockEntityType<FabricRationBoxBlockEntity> RATION_BOX;
    public static BlockEntityType<FabricClothSackBlockEntity> CLOTH_SACK;
    public static BlockEntityType<GenericDisplayBlockEntity> GENERIC_DISPLAY_PLATE;
    public static BlockEntityType<LargeBowlBlockEntity> LARGE_BOWL;

    @SuppressWarnings("DataFlowIssue")
    public static void init() {
        RATION_BOX = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, "ration_box"),
                BlockEntityType.Builder.of(FabricRationBoxBlockEntity::new, BlockRegistration.RATION_BOX).build(null));

        CLOTH_SACK = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, "cloth_sack"),
                BlockEntityType.Builder.of(FabricClothSackBlockEntity::new, BlockRegistration.CLOTH_SACK).build(null));

        GENERIC_DISPLAY_PLATE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, "generic_display_plate"),
                BlockEntityType.Builder.<GenericDisplayBlockEntity>of(
                        (pos, state) -> new GenericDisplayBlockEntity(GENERIC_DISPLAY_PLATE, pos, state),
                        DisplayBlockRegistration.GENERIC_DISPLAY_PLATE_BLOCK,
                        DisplayBlockRegistration.GENERIC_DISPLAY_BOWL_BLOCK).build(null));

        LARGE_BOWL = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, "large_bowl"),
                BlockEntityType.Builder.<LargeBowlBlockEntity>of(
                        (pos, state) -> new LargeBowlBlockEntity(LARGE_BOWL, pos, state),
                        DisplayBlockRegistration.LARGE_BOWL_BLOCK).build(null));
    }
}
