package com.easel.primitivemetallurgy.recipe;

import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public class BloomeryRecipeInput implements RecipeInput {

    public BloomeryRecipeInput(Container container) {
        this.container = container;
    }

    private Container container;

    @Override
    public ItemStack getItem(int index) {
        return container.getItem(index);
    }

    @Override
    public int size() {
        return container.getContainerSize();
    }
}
