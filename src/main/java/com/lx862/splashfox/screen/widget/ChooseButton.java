package com.lx862.splashfox.screen.widget;

import com.mojang.blaze3d.platform.cursor.CursorTypes;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class ChooseButton extends Button {
    public static final int PADDING = 4;
    private final Identifier buttonTextureId;
    private boolean selected;
    private int baseY;

    public ChooseButton(int x, int y, int width, int height, boolean selected, Identifier buttonTextureId, Button.OnPress pressAction, Component text) {
        super(x, y, width, height, text, pressAction, DEFAULT_NARRATION);
        this.baseY = y;
        this.buttonTextureId = buttonTextureId;
        this.selected = selected;
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor graphics) {
        int startX = getX() - PADDING;
        int startY = getY() - PADDING;
        int sizeWidth = getWidth() + PADDING + PADDING;
        int sizeHeight = getHeight() + PADDING + PADDING;
        int endX = getX() + getWidth() + PADDING;
        int endY = getY() + getHeight() + PADDING;
        if(selected) {
            graphics.fill(startX-1, startY-1, startX + sizeWidth+1, startY + sizeHeight+1, 0xFFFFFFFF);
            graphics.fill(startX, startY, endX, endY, 0xFF000000);
        } else if (this.isHovered() || this.isFocused()) {
            int eX = startX + sizeWidth;
            int eY = startY + sizeHeight;
            // top bottom
            graphics.fill(startX, startY-1, eX, startY, 0x66FFFFFF);
            graphics.fill(startX, eY, eX, eY+1, 0x66FFFFFF);

            // left right (includ. corner)
            graphics.fill(startX-1, startY-1, startX, eY+1, 0x66FFFFFF);
            graphics.fill(eX, startY-1, eX+1, eY+1, 0x66FFFFFF);
        }
        if (this.isHovered()) {
            graphics.requestCursor(CursorTypes.POINTING_HAND);
        }
        graphics.blit(GuiPipeline.TEXTURED, buttonTextureId, this.getX(), this.getY(), 0, 0, this.width, this.height, this.width, this.height);
    }

    public void setSelected(boolean bl) {
        this.selected = bl;
    }

    @Override
    public void setY(int y) {
        super.setY(y);
        this.baseY = y;
    }

    public void setYOffset(int offset) {
        super.setY(baseY + offset);
    }
}
