package org.multicoder.mcpaintball.client.overlay;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.gui.GuiLayer;
import org.jspecify.annotations.NonNull;
import org.multicoder.mcpaintball.client.MCPaintballClient;

public class PaintballDataOverlay implements GuiLayer {
    @Override
    public void render(@NonNull GuiGraphicsExtractor graphics, @NonNull DeltaTracker tracker) {
        Minecraft client = Minecraft.getInstance();
        Font font = client.font;
        if(MCPaintballClient.GameRunCache && MCPaintballClient.MatchRunCache){
            graphics.text(font, Component.translatable("overlay.mcpaintball.red_points", MCPaintballClient.RedCache),10,20,0xFFFFFFFF);
            graphics.text(font, Component.translatable("overlay.mcpaintball.green_points", MCPaintballClient.GreenCache),10,40,0xFFFFFFFF);
            graphics.text(font, Component.translatable("overlay.mcpaintball.blue_points", MCPaintballClient.BlueCache),10,60,0xFFFFFFFF);
        }
    }
}
