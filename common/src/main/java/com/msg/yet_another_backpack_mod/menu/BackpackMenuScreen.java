package com.msg.yet_another_backpack_mod.menu;

import com.mojang.blaze3d.systems.RenderSystem;
import com.msg.yet_another_backpack_mod.Constants;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class BackpackMenuScreen extends AbstractContainerScreen<BackpackMenu>{

    private final ResourceLocation bgTexture;
    private static final ResourceLocation bgTexture3 = Constants.resourcesLocation("textures/gui/container/backpack_9.png");
    private static final ResourceLocation bgTexture6 = Constants.resourcesLocation("textures/gui/container/backpack_18.png");
    private static final ResourceLocation bgTexture9 = Constants.resourcesLocation("textures/gui/container/backpack_27.png");

    public BackpackMenuScreen(BackpackMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        switch (menu.getColumnCount()) {
            case 6:
                this.bgTexture = bgTexture6;
                break;
            case 9:
                this.bgTexture = bgTexture9;
                break;
            default:
                this.bgTexture = bgTexture3;
                break;
        }
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, this.bgTexture);
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(this.bgTexture, x, y, 0, 0, this.imageWidth, this.imageHeight);
    }

}