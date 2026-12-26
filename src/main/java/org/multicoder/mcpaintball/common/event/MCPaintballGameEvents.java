package org.multicoder.mcpaintball.common.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.multicoder.mcpaintball.MCPaintball;

@EventBusSubscriber(modid = MCPaintball.MODID)
public class MCPaintballGameEvents {


    @SubscribeEvent
    public static void RegisterCommands(RegisterCommandsEvent event){

    }
}
