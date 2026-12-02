package dev.averageanime.block.type.display;

import dev.averageanime.block.type.bowl.EmptyBowlBlock;
import dev.averageanime.block.type.bowl.EmptyLargeBowlBlock;
import dev.averageanime.block.type.bowl.GenericDisplayBowlBlock;
import dev.averageanime.block.type.plate.EmptyPlateBlock;
import dev.averageanime.block.type.plate.EmptySmallPlateBlock;
import dev.averageanime.block.type.plate.GenericDisplayPlateBlock;
import dev.averageanime.CreateFoodCommon;
import dev.averageanime.config.ConfigValues;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public final class BlockFoodConversion {

    /** Lets a block from another mod convert even when nothing marks it as food. */
    private static final TagKey<Block> DISPLAY_INTERACTION_BLOCKS = TagKey.create(Registries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, "display_interaction_blocks"));
    private static final TagKey<Item> C_FOODS =
            TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "foods"));

    private BlockFoodConversion() {}

    public static boolean tryTransform(Player player, Level level, InteractionHand hand, BlockPos pos) {
        if (!ConfigValues.isDisplayInteractionsEnabled()) return false;

        ItemStack heldStack = player.getItemInHand(hand);
        if (heldStack.isEmpty()) return false;

        BlockState state = level.getBlockState(pos);
        Block block = state.getBlock();

        // Display blocks run their own serving-aware version.
        if (block instanceof FoodBlock) return false;
        // These surfaces have their own useItemOn, and this event runs first.
        if (block instanceof EmptyBottleBlock
                || block instanceof EmptyBowlBlock
                || block instanceof EmptyLargeBowlBlock
                || block instanceof EmptyPlateBlock
                || block instanceof EmptySmallPlateBlock
                || block instanceof GenericDisplayBowlBlock
                || block instanceof GenericDisplayPlateBlock) {
            return false;
        }

        // ConsumableBlock, vanilla CakeBlock and Farmer's Delight's pies and feasts each declare their own
        // "bites"/"servings" property, so match by name.
        boolean sliceable = false;
        for (Property<?> property : state.getProperties()) {
            if (!(property instanceof IntegerProperty count)) continue;
            String name = property.getName();
            if (name.equals("bites")) {
                if (state.getValue(count) != 0) return false;
                sliceable = true;
            } else if (name.equals("servings")) {
                sliceable = true;
            }
        }

        ItemStack placedStack = new ItemStack(block.asItem());
        if (placedStack.isEmpty() || placedStack.getItem() == Items.AIR) return false;
        if (ConfigValues.isDisplayInteractionExcluded(placedStack)) return false;

        FoodConversion.Outcome outcome = FoodConversion.resolve(level, placedStack, heldStack, 1);
        if (outcome == null || !outcome.convertsBlock()) return false;
        if (!isEligible(state, placedStack, sliceable)) return false;

        Block target = Block.byItem(outcome.result().getItem());
        if (target == null || target == net.minecraft.world.level.block.Blocks.AIR) return false;

        if (level.isClientSide) return true;

        ItemStack heldBefore = heldStack.copy();
        if (!player.isCreative()) heldStack.shrink(1);
        if (!player.isCreative()) {
            for (ItemStack container : FoodConversion.containersFor(outcome, heldBefore)) {
                FoodConversion.giveCopies(player, hand, container, 1, true);
            }
        }

        level.setBlock(pos, copyShared(state, target.defaultBlockState()), 3);
        level.playSound(null, pos, FoodConversion.soundFor(level, heldBefore, outcome, SoundEvents.ITEM_FRAME_ADD_ITEM),
                SoundSource.BLOCKS, 0.9F, 1.0F);
        return true;
    }

    // Any block with a two-item recipe would otherwise convert, overriding vanilla placement and tool use
    // (#65: plank on plank became a pressure plate, an axe on copper was consumed). Create: Food's own raw
    // pies, cake bases and gelatin pass by namespace, as none of the food tests below recognise them.
    private static boolean isEligible(BlockState state, ItemStack placedStack, boolean sliceable) {
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        if (key.getNamespace().equals(CreateFoodCommon.MOD_ID)) return true;
        if (state.is(DISPLAY_INTERACTION_BLOCKS)) return true;
        return sliceable || isFood(placedStack);
    }

    private static boolean isFood(ItemStack stack) {
        return stack.has(DataComponents.FOOD) || stack.is(C_FOODS);
    }

    private static BlockState copyShared(BlockState from, BlockState to) {
        if (from.hasProperty(BlockStateProperties.HORIZONTAL_FACING)
                && to.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
            to = to.setValue(BlockStateProperties.HORIZONTAL_FACING,
                    from.getValue(BlockStateProperties.HORIZONTAL_FACING));
        }
        return to;
    }
}
