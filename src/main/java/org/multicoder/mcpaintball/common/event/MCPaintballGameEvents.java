package org.multicoder.mcpaintball.common.event;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.common.commands.MatchCommands;
import org.multicoder.mcpaintball.common.commands.TeamCommands;
import org.multicoder.mcpaintball.common.core.MCPaintballAttachments;
import org.multicoder.mcpaintball.common.core.MCPaintballItems;
import org.multicoder.mcpaintball.common.data.MCPaintballSaveData;

import java.util.Objects;

@EventBusSubscriber(modid = MCPaintball.MODID)
public class MCPaintballGameEvents {
    public static MCPaintballSaveData INSTANCE;

    @SubscribeEvent
    public static void RegisterCommands(RegisterCommandsEvent event){
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        MatchCommands.Register(dispatcher);
        TeamCommands.Register(dispatcher);
    }

    @SubscribeEvent
    public static void AppendCreative(BuildCreativeModeTabContentsEvent event){
        if(event.getTabKey() == CreativeModeTabs.OP_BLOCKS){
            MCPaintballItems.ITEMS_LIST.forEach(event::accept);
        }
    }

    @SubscribeEvent
    public static void PlayerJoin(PlayerEvent.PlayerLoggedInEvent event){
        ServerPlayer player = (ServerPlayer) event.getEntity();
        if(!player.hasData(MCPaintballAttachments.TEAM.get())){
            player.setData(MCPaintballAttachments.TEAM.get(), 0);
        }
    }

    @SubscribeEvent
    public static void WorldStart(ServerStartedEvent event){
        INSTANCE = Objects.requireNonNull(event.getServer().overworld()).getDataStorage().computeIfAbsent(MCPaintballSaveData.TYPE);
        INSTANCE.setDirty(true);
    }

}
