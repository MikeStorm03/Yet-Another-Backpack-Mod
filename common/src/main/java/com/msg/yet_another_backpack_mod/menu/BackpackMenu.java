package com.msg.yet_another_backpack_mod.menu;

import com.msg.yet_another_backpack_mod.items.YABM_Items;

import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.ShulkerBoxSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

public class BackpackMenu extends AbstractContainerMenu {

    private final Container container;
    private final int containerRows;
    private final int containerColumns;
    private final ItemStack backpackStack;

    public static BackpackMenu threeColumns(int containerId, Inventory playerInventory){
        return new BackpackMenu(YABM_MenuType.GENERIC_3x6, containerId, playerInventory, new SimpleContainer(3 * 3), 3, 3, new ItemStack(YABM_Items.IRON_BACKPACK));
    }

    public static BackpackMenu sixColumns(int containerId, Inventory playerInventory) {
        return new BackpackMenu(YABM_MenuType.GENERIC_3x6, containerId, playerInventory, new SimpleContainer(3 * 6), 3, 6, new ItemStack(YABM_Items.GOLD_BACKPACK));
    }

    public static BackpackMenu nineColumns(int containerId, Inventory playerInventory) {
        return new BackpackMenu(YABM_MenuType.GENERIC_3x6, containerId, playerInventory, new SimpleContainer(3 * 9), 3, 9, new ItemStack(YABM_Items.DIAMOND_BACKPACK));
    }

    public BackpackMenu(MenuType<?> type, int containerId, Inventory playerInventory, Container container, int rows, int columns, ItemStack itemStack) {
        super(type, containerId);
        this.backpackStack = itemStack;
        checkContainerSize(container, rows * columns);
        this.container = container;
        this.containerRows = rows;
        this.containerColumns = columns;
        container.startOpen(playerInventory.player);
        int i = (this.containerRows - 4) * 18;

        for(int j = 0; j < this.containerRows; ++j) {
            for(int k = 0; k < this.containerColumns; ++k) {
                this.addSlot(new ShulkerBoxSlot(container, k + j * this.containerColumns, 8 + (9 - this.containerColumns) * 9 + k * 18, 17 + j * 18));
            }
        }

        for(int j = 0; j < 3; ++j) {
            for(int k = 0; k < 9; ++k) {
                this.addSlot(new Slot(playerInventory, k + j * 9 + 9, 8 + k * 18, 103 + j * 18 + i));
            }
        }

        for(int j = 0; j < 9; ++j) {
            this.addSlot(new Slot(playerInventory, j, 8 + j * 18, 161 + i));
        }
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.container.stopOpen(player);

        if (!player.level().isClientSide) {
            backpackStack.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(this.getBackpackItems()));
        }
    }

    private NonNullList<ItemStack> getBackpackItems() {
        NonNullList<ItemStack> nonNullList = NonNullList.create();

        for (int i = 0; i < this.getRowCount()*this.getColumnCount(); i++) {
            nonNullList.add(this.getSlot(i).getItem());
        }

        return nonNullList;
    }
    public boolean stillValid(Player player) {
        return this.container.stillValid(player);
    }

    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = (Slot)this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemStack2 = slot.getItem();
            itemStack = itemStack2.copy();
            if (index < this.container.getContainerSize()) {
                if (!this.moveItemStackTo(itemStack2, this.container.getContainerSize(), this.slots.size(), true)) {
                return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(itemStack2, 0, this.container.getContainerSize(), false)) {
                return ItemStack.EMPTY;
            }

            if (itemStack2.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return itemStack;
    }

    public Container getContainer() {
        return this.container;
    }

    public int getRowCount() {
        return this.containerRows;
    }

    public int getColumnCount() {
        return this.containerColumns;
    }
}
