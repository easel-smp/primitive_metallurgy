package com.easel.primitivemetallurgy.recipe;

import com.easel.primitivemetallurgy.primitivemetallurgy;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {

    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(
                    Registries.RECIPE_TYPE,
                    primitivemetallurgy.MODID
            );

    public static final DeferredHolder<RecipeType<?>, RecipeType<BloomeryRecipe>> BloomeryRecipe =
            TYPES.register(
                "bloomery",
                    () -> new RecipeType<BloomeryRecipe>() {}
            );

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZER_DEFERRED_REGISTER =
            DeferredRegister.create(
                    Registries.RECIPE_SERIALIZER,
                    primitivemetallurgy.MODID
            );

    public static final DeferredHolder<
            RecipeSerializer<?>,
            RecipeSerializer<BloomeryRecipe>> BloomerySerializer =
            RECIPE_SERIALIZER_DEFERRED_REGISTER.register(
                    "bloomery",
                    BloomeryRecipeSerializer::new
            );
}
