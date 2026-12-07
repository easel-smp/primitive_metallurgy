package com.easel.primitivemetallurgy.processing;

import com.easel.primitivemetallurgy.recipe.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Set;

public class BloomeryProcessor {

    public static List<RecipeHolder<BloomeryRecipe>> GetMatchingRecipes(
            Container container, Level level, Set<ResourceLocation> capabilities) {
        if (level == null || level.isClientSide) {
            return List.of();
        }

        BloomeryRecipeInput input = new BloomeryRecipeInput(container);

        return level.getRecipeManager()
                .getRecipesFor(ModRecipes.BloomeryRecipe.get(), input, level)
                .stream()
                .filter(holder -> holder.value().MeetsRequirements(capabilities))
                .toList();
    }

    public static BloomeryRecipe GetBestRecipe(
            Container container, Level level, Set<ResourceLocation> capabilities) {

        BloomeryRecipe bestRecipe = null;
        int highestIngredientCount = 0;

        for (RecipeHolder<BloomeryRecipe> holder :
                GetMatchingRecipes(container, level, capabilities)) {

            BloomeryRecipe recipe = holder.value();
            int ingredientCount =
                    recipe.getCountedIngredients().size();

            if (ingredientCount > highestIngredientCount) {
                bestRecipe = recipe;
                highestIngredientCount = ingredientCount;
            }
        }

        return bestRecipe;
    }

    public static int GetBatchSize(
            Container container,
            BloomeryRecipe recipe,
            int maxBatchSize) {

        if (recipe == null || maxBatchSize <= 0) {
            return 0;
        }

        BloomeryRecipeInput input = new BloomeryRecipeInput(container);

        return Math.min(
                maxBatchSize,
                recipe.GetAvailableBatchSize(input)
        );
    }

    private static int[] CreateConsumptionPlan(
            Container container,
            BloomeryRecipe recipe,
            int batchSize) {

        if (batchSize <= 0) {
            return null;
        }

        int[] plan = new int[container.getContainerSize()];

        for (CountedIngredient ingredient :
                recipe.getCountedIngredients()) {

            int remaining = ingredient.count() * batchSize;

            for (int i = 0; i < container.getContainerSize(); i++) {

                ItemStack stack = container.getItem(i);

                if (ingredient.ingredient().test(stack)) {

                    int available = stack.getCount() - plan[i];
                    int count = Math.min(available, remaining);

                    plan[i] += count;
                    remaining -= count;

                    if (remaining == 0) {
                        break;
                    }
                }
            }

            if (remaining > 0) {
                return null;
            }
        }

        return plan;
    }

    private static void ConsumeIngredients(
            Container container, int[] plan) {

        for (int i = 0; i < plan.length; i++) {
            if (plan[i] > 0) {
                container.removeItem(i, plan[i]);
            }        }

        container.setChanged();
    }

    public static Batch TryCraft(Container container, Level level, int maxBatchSize, Set<ResourceLocation> capabilities) {

        BloomeryRecipe recipe = GetBestRecipe(container, level, capabilities);
        if (recipe == null) {
            return null;
        }

        int batchSize = GetBatchSize(
                container, recipe, maxBatchSize
        );

        while (batchSize > 0) {

            int[] plan = CreateConsumptionPlan(
                    container, recipe, batchSize
            );

            if (plan != null) {

                ItemStack output = recipe.getResult().copy();
                output.setCount(output.getCount() * batchSize);

                Batch batch = new Batch(
                        output,
                        recipe.getDuration(),
                        batchSize
                );

                ConsumeIngredients(container, plan);

                return batch;
            }

            batchSize--;
        }

        return null;
    }

    public record Batch(
            ItemStack output,
            int duration,
            int size
    ) {}
}