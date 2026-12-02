package dev.averageanime.fabric.item.storage;

import dev.averageanime.fabric.menu.type.item.FabricRationBoxItemMenu;
import dev.averageanime.item.storage.RationBoxItem;
import net.minecraft.world.inventory.MenuConstructor;
import net.minecraft.world.level.block.Block;

public class FabricRationBoxItem extends RationBoxItem {

    public FabricRationBoxItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    protected MenuConstructor menuConstructor(int slotIndex) {
        return (id, inv, p) -> new FabricRationBoxItemMenu(id, inv, slotIndex);
    }
}
