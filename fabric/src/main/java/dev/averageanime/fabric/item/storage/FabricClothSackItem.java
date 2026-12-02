package dev.averageanime.fabric.item.storage;

import dev.averageanime.fabric.menu.type.item.FabricClothSackItemMenu;
import dev.averageanime.item.storage.ClothSackItem;
import net.minecraft.world.inventory.MenuConstructor;
import net.minecraft.world.level.block.Block;

public class FabricClothSackItem extends ClothSackItem {

    public FabricClothSackItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    protected MenuConstructor menuConstructor(int slotIndex) {
        return (id, inv, p) -> new FabricClothSackItemMenu(id, inv, slotIndex);
    }
}
