package dev.averageanime.neoforge.menu.type.block;

import dev.averageanime.neoforge.block.type.blockentity.NeoForgeRationBoxBlockEntity;
import dev.averageanime.neoforge.item.storage.StorageInventory;
import dev.averageanime.neoforge.menu.MenuRegistration;
import dev.averageanime.menu.type.block.RationBoxBlockMenu;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.items.SlotItemHandler;

public class NeoForgeRationBoxBlockMenu extends RationBoxBlockMenu {

    public NeoForgeRationBoxBlockMenu(int containerId, Inventory playerInventory, NeoForgeRationBoxBlockEntity blockEntity) {
        super(MenuRegistration.RATION_BOX.get(), containerId, playerInventory, blockEntity);
    }

    @Override
    protected void addInventorySlots() {
        StorageInventory inv = ((NeoForgeRationBoxBlockEntity) blockEntity).storageInventory();
        for (int i = 0; i < 5; i++) {
            addSlot(new SlotItemHandler(inv, i, 44 + i * 18, 35));
        }
    }
}
