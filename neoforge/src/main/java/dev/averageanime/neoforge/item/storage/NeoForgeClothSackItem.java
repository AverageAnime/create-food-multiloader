package dev.averageanime.neoforge.item.storage;

import dev.averageanime.neoforge.menu.type.item.NeoForgeClothSackItemMenu;
import dev.averageanime.item.storage.ClothSackItem;
import net.minecraft.world.inventory.MenuConstructor;
import net.minecraft.world.level.block.Block;

public class NeoForgeClothSackItem extends ClothSackItem {

    public NeoForgeClothSackItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    protected MenuConstructor menuConstructor(int slotIndex) {
        return (id, inv, p) -> new NeoForgeClothSackItemMenu(id, inv, slotIndex);
    }
}
