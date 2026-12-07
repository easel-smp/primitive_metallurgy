package com.easel.primitivemetallurgy.compat.jei;

import com.easel.primitivemetallurgy.block.ModBlock;
import com.easel.primitivemetallurgy.recipe.BloomeryRecipe;
import com.easel.primitivemetallurgy.recipe.ModRecipes;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

import com.easel.primitivemetallurgy.primitivemetallurgy;

@JeiPlugin
public class BloomeryJeiPlugin implements IModPlugin {

    public static final RecipeType<BloomeryRecipe> BLOOMERY =
            RecipeType.create(
                    primitivemetallurgy.MODID,
                    "bloomery",
                    BloomeryRecipe.class
            );

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(
                primitivemetallurgy.MODID,
                "jei_plugin"
        );
    }

    @Override
    public void registerCategories(
            IRecipeCategoryRegistration registration) {

        registration.addRecipeCategories(
                new BloomeryRecipeCategory(
                        registration.getJeiHelpers().getGuiHelper()
                )
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {

        var level = Minecraft.getInstance().level;

        if (level == null) {
            return;
        }

        var recipes = level.getRecipeManager()
                .getAllRecipesFor(ModRecipes.BloomeryRecipe.get())
                .stream()
                .map(RecipeHolder::value)
                .toList();

        registration.addRecipes(BLOOMERY, recipes);
    }

    @Override
    public void registerRecipeCatalysts(
            IRecipeCatalystRegistration registration) {

        registration.addRecipeCatalyst(
                new ItemStack(ModBlock.Bloomery.get()),
                BLOOMERY
        );
    }
}