package com.easel.primitivemetallurgy.menu;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class BloomeryMenu extends AbstractContainerMenu {

    public BloomeryMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, new SimpleContainer(4));
    }

    public BloomeryMenu(int containerId, Inventory playerInventory, Container container) {
        super(ModMenus.BLOOMERY.get(), containerId);
        this.container = container;
        checkContainerSize(this.container, 4);
        AddBloomerySlots();
        AddPlayerInventory(playerInventory);
        AddHotbar(playerInventory);
    }

    private final Container container;

    @Override
    public ItemStack quickMoveStack(Player player, int i) {
        ItemStack original = ItemStack.EMPTY;
        Slot slot = this.slots.get(i);

        if (slot.hasItem()) {
            ItemStack stack = slot.getItem();
            original = stack.copy();

            if (i < 4) {
                // Bloomery -> Player inventory
                if (!moveItemStackTo(stack, 4, 40, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                // Player inventory -> Bloomery
                if (!moveItemStackTo(stack, 0, 4, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (stack.getCount() == original.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, stack);
        }

        return original;
    }

    @Override
    public boolean stillValid(Player player) {
        return container.stillValid(player);
    }

    private void AddBloomerySlots(){
        int index;
        int x;
        int y;
        for (int row = 0; row < 2; row++) {
            for (int column = 0; column < 2; column++) {
                index = row * 2 + column;
                x = 71 + column * 18;
                y = 25 + row * 18;
                this.addSlot(new Slot(container, index, x, y));
            }
        }
   }
    private void AddPlayerInventory(Inventory playerInventory){
        int index;
        int x;
        int y;
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                index = row * 9 + column + 9;
                x = 8 + column * 18;
                y = 84 + row * 18;
                this.addSlot(new Slot(playerInventory, index, x, y));
            }
        }
    }

    private void AddHotbar(Inventory playerInventory){
        int index;
        int x;
        int y;
        for (int column = 0; column < 9; column++) {
            index = column;
            x = 8 + column * 18;
            y = 142;
            this.addSlot(new Slot(playerInventory, index, x, y));
        }
    }

}
