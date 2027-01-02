package org.multicoder.mcpaintball.common.event;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.common.commands.MatchCommands;
import org.multicoder.mcpaintball.common.commands.TeamCommands;
import org.multicoder.mcpaintball.common.core.MCPaintballAttachments;
import org.multicoder.mcpaintball.common.core.MCPaintballItems;
import org.multicoder.mcpaintball.common.data.MCPaintballSaveData;
import org.multicoder.mcpaintball.common.network.SaveDataS2CPacket;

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

    @SubscribeEvent
    public static void PayloadRegisters(RegisterPayloadHandlersEvent event){
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(SaveDataS2CPacket.TYPE,SaveDataS2CPacket.STREAM_CODEC);
    }

    @SubscribeEvent
    public static void ServerTick(ServerTickEvent.Pre event){
        MinecraftServer server = event.getServer();
        if(server.getTickCount() % 20 == 0){
            server.getPlayerList().getPlayers().forEach(player -> PacketDistributor.sendToPlayer(player,new SaveDataS2CPacket(INSTANCE.RedPoints,INSTANCE.GreenPoints,INSTANCE.BluePoints,INSTANCE.GameStarted,INSTANCE.MatchStarted)));
        }
    }

}
