package com.easel.primitivemetallurgy.recipe;

import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Set;

public class BloomeryRecipe implements Recipe<BloomeryRecipeInput> {

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.BloomeryRecipe.get();
    }

    public List<CountedIngredient> getCountedIngredients() {
        return ingredients;
    }

    public ItemStack getResult() {
        return result;
    }

    public int getDuration() {
        return duration;
    }

    private final List<ResourceLocation> requirements;

    public BloomeryRecipe(List<CountedIngredient> ingredients, ItemStack result, int duration, List<ResourceLocation> requirements) {
        this.ingredients = ingredients;
        this.result = result;
        this.duration = duration;
        this.requirements = requirements;
    }

    private final List<CountedIngredient> ingredients;
    private final ItemStack result;
    private final int duration;

    public int GetAvailableBatchSize(BloomeryRecipeInput bloomeryRecipeInput) {
        if (ingredients.isEmpty()) {
            return 0;
        }

        int availableBatchSize = Integer.MAX_VALUE;

        for (CountedIngredient ingredient : ingredients) {
            int available = 0;

            for (int i = 0; i < bloomeryRecipeInput.size(); i++) {
                ItemStack stack = bloomeryRecipeInput.getItem(i);

                if (ingredient.ingredient().test(stack)) {
                    available += stack.getCount();
                }
            }
            int possible = available / ingredient.count();
            availableBatchSize = Math.min(availableBatchSize, possible);

            if (availableBatchSize == 0) {
                return 0;
            }
        }

        return availableBatchSize;
    }

    public boolean MeetsRequirements(Set<ResourceLocation> capabilities) {
        return capabilities.containsAll(requirements);
    }

    @Override
    public boolean matches(BloomeryRecipeInput input, Level level) {
        return GetAvailableBatchSize(input) > 0;
    }

    @Override
    public ItemStack assemble(BloomeryRecipeInput bloomeryRecipeInput, HolderLookup.Provider provider) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return result.copy();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.BloomerySerializer.get();
    }
    public List<ResourceLocation> getRequirements() {
        return requirements;
    }

}
