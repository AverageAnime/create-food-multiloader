package dev.averageanime.neoforge.item.storage;

import dev.averageanime.neoforge.menu.type.item.NeoForgeRationBoxItemMenu;
import dev.averageanime.item.storage.RationBoxItem;
import net.minecraft.world.inventory.MenuConstructor;
import net.minecraft.world.level.block.Block;

public class NeoForgeRationBoxItem extends RationBoxItem {

    public NeoForgeRationBoxItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    protected MenuConstructor menuConstructor(int slotIndex) {
        return (id, inv, p) -> new NeoForgeRationBoxItemMenu(id, inv, slotIndex);
    }
}
