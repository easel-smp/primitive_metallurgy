package com.easel.primitivemetallurgy.client.screen;

import com.easel.primitivemetallurgy.menu.BloomeryMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;

public class BloomeryScreen extends AbstractContainerScreen<BloomeryMenu> {

    public BloomeryScreen(BloomeryMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick,
                            int mouseX, int mouseY) {

        // Vanilla chest background
        graphics.blit(TEXTURE, leftPos, topPos,
                0, 0, 176, 71);

        // Player inventory background
        graphics.blit(TEXTURE, leftPos, topPos + 70,
                0, 126, 176, 96);

        // Cover unwanted chest slots
        graphics.fill(
                leftPos + 7, topPos + 17,
                leftPos + 169, topPos + 70,
                0xFFC6C6C6
        );

        // Draw the four bloomery slots
        for (int i = 0; i < 4; i++) {
            Slot slot = menu.slots.get(i);

            graphics.blit(TEXTURE,
                    leftPos + slot.x - 1,
                    topPos + slot.y - 1,
                    7, 17, 18, 18);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX,
                       int mouseY, float partialTick) {

        super.render(graphics, mouseX, mouseY, partialTick);

        this.renderTooltip(graphics, mouseX, mouseY);
    }

    private static final ResourceLocation TEXTURE =
        ResourceLocation.withDefaultNamespace(
                "textures/gui/container/generic_54.png"
        );


}
