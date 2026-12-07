package com.easel.primitivemetallurgy.compat.jei;

import com.easel.primitivemetallurgy.block.ModBlock;
import com.easel.primitivemetallurgy.recipe.BloomeryRecipe;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.Arrays;

public class BloomeryRecipeCategory
        implements IRecipeCategory<BloomeryRecipe> {

    private final IDrawable icon;
    private final IDrawable slot;

    public BloomeryRecipeCategory(IGuiHelper helper) {

        icon = helper.createDrawableIngredient(
                VanillaTypes.ITEM_STACK,
                new ItemStack(ModBlock.Bloomery.get())
        );

        slot = helper.getSlotDrawable();

    }

    @Override
    public RecipeType<BloomeryRecipe> getRecipeType() {
        return BloomeryJeiPlugin.BLOOMERY;
    }

    @Override
    public Component getTitle() {
        return Component.translatable(
                "jei.primitivemetallurgy.bloomery"
        );
    }

    @Override
    public int getWidth() {
        return 160;
    }

    @Override
    public int getHeight() {
        return 88;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(
            IRecipeLayoutBuilder builder,
            BloomeryRecipe recipe,
            IFocusGroup focuses) {

        var ingredients = recipe.getCountedIngredients();

        for (int i = 0; i < ingredients.size(); i++) {

            var ingredient = ingredients.get(i);

            var stacks = Arrays.stream(
                    ingredient.ingredient().getItems()
            ).map(stack ->
                    stack.copyWithCount(ingredient.count())
            ).toList();

            int x = 10 + (i % 4) * 18;
            int y = 8 + (i / 4) * 18;

            builder.addSlot(
                            RecipeIngredientRole.INPUT, x, y
                    )
                    .setBackground(slot, -1, -1)
                    .addItemStacks(stacks);
        }

        builder.addSlot(
                        RecipeIngredientRole.OUTPUT, 130, 17
                )
                .setBackground(slot, -1, -1)
                .addItemStack(recipe.getResult());
    }

    @Override
    public void draw(
            BloomeryRecipe recipe,
            IRecipeSlotsView recipeSlotsView,
            GuiGraphics graphics,
            double mouseX,
            double mouseY) {

        var font = Minecraft.getInstance().font;

        graphics.drawString(
                font,
                "→",
                94, 21,
                0x404040,
                false
        );

        graphics.drawString(
                font,
                "Duration: " + recipe.getDuration() / 20.0 + "s",
                5, 48, 0x404040, false
        );

        if (recipe.getRequirements().isEmpty()) {

            graphics.drawString(
                    font,
                    "No attachments required",
                    5, 60, 0x404040, false
            );

            return;
        }

        graphics.drawString(
                font,
                "Requires:",
                5, 60, 0x404040, false
        );

        int y = 71;

        for (var requirement : recipe.getRequirements()) {

            String name = switch (requirement.getPath()) {
                case "melting" -> "Chimney";
                case "forced_air" -> "Bellows";
                default -> requirement.getPath();
            };

            graphics.drawString(
                    font,
                    name,
                    5, y, 0x404040, false
            );

            y += 10;
        }
    }
}