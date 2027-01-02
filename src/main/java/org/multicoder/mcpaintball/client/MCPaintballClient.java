package org.multicoder.mcpaintball.client;

import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterHudLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.client.overlay.PaintballDataOverlay;
import org.multicoder.mcpaintball.common.network.SaveDataS2CPacket;

@EventBusSubscriber(modid = MCPaintball.MODID,value = Dist.CLIENT)
public class MCPaintballClient {
    public static int RedCache= 0;
    public static int GreenCache= 0;
    public static int BlueCache= 0;
    public static boolean GameRunCache= false;
    public static boolean MatchRunCache= false;

    @SubscribeEvent
    public static void RegisterPayloadHandlers(RegisterClientPayloadHandlersEvent event){
        event.register(SaveDataS2CPacket.TYPE,SaveDataS2CPacket::Handle);
    }

    @SubscribeEvent
    public static void RegisterOverlay(RegisterHudLayersEvent event){
        event.registerBelow(VanillaHudLayers.CHAT,Identifier.fromNamespaceAndPath(MCPaintball.MODID,"data"),new PaintballDataOverlay());
    }
}
