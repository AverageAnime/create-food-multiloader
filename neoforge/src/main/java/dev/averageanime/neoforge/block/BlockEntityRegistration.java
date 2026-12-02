package dev.averageanime.neoforge.block;

import dev.averageanime.CreateFoodCommon;
import dev.averageanime.neoforge.block.type.blockentity.NeoForgeClothSackBlockEntity;
import dev.averageanime.createfood.lib.block.GenericDisplayBlockEntity;
import dev.averageanime.neoforge.block.type.blockentity.NeoForgeRationBoxBlockEntity;
import dev.averageanime.block.type.blockentity.LargeBowlBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockEntityRegistration {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, CreateFoodCommon.MOD_ID);

    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NeoForgeRationBoxBlockEntity>>
        RATION_BOX = BLOCK_ENTITIES.register("ration_box",
            () -> BlockEntityType.Builder
                .of(NeoForgeRationBoxBlockEntity::new, BlockRegistration.RATION_BOX.get())
                .build(null));

    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NeoForgeClothSackBlockEntity>>
        CLOTH_SACK = BLOCK_ENTITIES.register("cloth_sack",
            () -> BlockEntityType.Builder
                .of(NeoForgeClothSackBlockEntity::new, BlockRegistration.CLOTH_SACK.get())
                .build(null));

    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GenericDisplayBlockEntity>>
        GENERIC_DISPLAY_PLATE = BLOCK_ENTITIES.register("generic_display_plate",
            () -> BlockEntityType.Builder
                .of((pos, state) -> new GenericDisplayBlockEntity(BlockEntityRegistration.GENERIC_DISPLAY_PLATE.get(), pos, state),
                    DisplayBlockRegistration.GENERIC_DISPLAY_PLATE_BLOCK.get(),
                    DisplayBlockRegistration.GENERIC_DISPLAY_BOWL_BLOCK.get())
                .build(null));

    @SuppressWarnings("DataFlowIssue")
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LargeBowlBlockEntity>>
        LARGE_BOWL = BLOCK_ENTITIES.register("large_bowl",
            () -> BlockEntityType.Builder
                .of((pos, state) -> new LargeBowlBlockEntity(BlockEntityRegistration.LARGE_BOWL.get(), pos, state),
                    DisplayBlockRegistration.LARGE_BOWL_BLOCK.get())
                .build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
