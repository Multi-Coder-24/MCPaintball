package org.multicoder.mcpaintball.common.event;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.common.core.MCPaintballItems;

@EventBusSubscriber(modid = MCPaintball.MODID)
public class MCPaintballGameEvents {


    @SubscribeEvent
    public static void RegisterCommands(RegisterCommandsEvent event){

    }

    @SubscribeEvent
    public static void AppendCreative(BuildCreativeModeTabContentsEvent event){
        if(event.getTabKey() == CreativeModeTabs.OP_BLOCKS){
            MCPaintballItems.ITEMS_LIST.forEach(event::accept);
        }
    }

}
