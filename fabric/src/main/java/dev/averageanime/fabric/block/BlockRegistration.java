package dev.averageanime.fabric.block;

import dev.averageanime.config.ConfigBootstrap;
import dev.averageanime.config.AddonDefaults;
import dev.averageanime.CreateFoodCommon;
import dev.averageanime.block.BlockFactory;
import dev.averageanime.block.type.cake.CakeFoodBlock;
import dev.averageanime.block.type.storage.ClothSackBlock;
import dev.averageanime.block.type.storage.RationBoxBlock;
import dev.averageanime.fabric.item.storage.FabricClothSackItem;
import dev.averageanime.fabric.item.storage.FabricRationBoxItem;
import dev.averageanime.util.Tooltips;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;
import java.util.function.Supplier;

public class BlockRegistration {

    public static Block CLOTH_SACK;
    public static Block RATION_BOX;

    private static final BlockFactory.Hooks HOOKS = new BlockFactory.Hooks() {
        @Override
        public Supplier<Block> registerBlock(String name, Supplier<Block> blockSupplier, int stackLimit, @Nullable Tooltips.TooltipSpec tip) {
            Block block = blockSupplier.get();
            Registry.register(BuiltInRegistries.ITEM, id(name), BlockFactory.blockItem(block, stackLimit, tip));
            Registry.register(BuiltInRegistries.BLOCK, id(name), block);
            return () -> block;
        }

        @Override
        public void registerCandleCake(String name, Supplier<Block> candleCakeSupplier, Supplier<Block> baseCake, net.minecraft.world.item.Item candleItem) {
            Block candleCake = Registry.register(BuiltInRegistries.BLOCK, id(name), candleCakeSupplier.get());
            CakeFoodBlock.registerCandleVariant(baseCake.get(), candleItem, candleCake);
        }
    };

    public static void init() {
        BlockFactory.registerAll(HOOKS);

        RATION_BOX = registerBlockWithCustomItem("ration_box",
                () -> new RationBoxBlock(BlockBehaviour.Properties.of()
                        .strength(1.5f, 6.0f).sound(SoundType.WOOD).noOcclusion()),
                block -> new FabricRationBoxItem(block, new net.minecraft.world.item.Item.Properties()));

        CLOTH_SACK = registerBlockWithCustomItem("cloth_sack",
                () -> new ClothSackBlock(BlockBehaviour.Properties.of()
                        .strength(1.0f, 2.0f).sound(SoundType.WOOL).noOcclusion()),
                block -> new FabricClothSackItem(block, new net.minecraft.world.item.Item.Properties()));

        // Config blocks first: registerCandleCakes walks the accumulated cake list.
        registerConfigBlocks();
        BlockFactory.registerCandleCakes(HOOKS);
    }

    private static void registerConfigBlocks() {
        BlockFactory.registerConfigBlocks(HOOKS,
                ConfigBootstrap.read(ConfigBootstrap.BLOCKS, AddonDefaults.customBlocks()));
    }

    private static Block registerBlockWithCustomItem(String name, Supplier<Block> blockSupplier,
                                                     Function<Block, net.minecraft.world.item.Item> itemFactory) {
        Block block = Registry.register(BuiltInRegistries.BLOCK, id(name), blockSupplier.get());
        Registry.register(BuiltInRegistries.ITEM, id(name), itemFactory.apply(block));
        return block;
    }

    private static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(CreateFoodCommon.MOD_ID, name);
    }
}
