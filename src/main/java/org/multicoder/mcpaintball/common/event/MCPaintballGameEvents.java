package org.multicoder.mcpaintball.common.event;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTabOutput;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import org.multicoder.mcpaintball.common.commands.MatchCommands;
import org.multicoder.mcpaintball.common.commands.TeamCommands;
import org.multicoder.mcpaintball.common.core.MCPaintballAttachments;
import org.multicoder.mcpaintball.common.core.MCPaintballItems;
import org.multicoder.mcpaintball.common.data.MCPaintballSaveData;
import org.multicoder.mcpaintball.common.network.SaveDataS2CPacket;

public class MCPaintballGameEvents {
    public static MCPaintballSaveData INSTANCE;
    public static void ModifyCreative(FabricCreativeModeTabOutput output) {
       MCPaintballItems.ITEMS.forEach(item -> output.accept(item.asItem()));
    }

    public static void ServerStart(MinecraftServer server) {
        INSTANCE = server.overworld().getDataStorage().computeIfAbsent(MCPaintballSaveData.TYPE);
        INSTANCE.setDirty(true);
    }

    public static void PlayerJoin(ServerPlayer player) {
        player.getAttachedOrCreate(MCPaintballAttachments.TEAM,() -> 0);
    }

    public static void CommandRegister(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext ignored, Commands.CommandSelection ignored1) {
        MatchCommands.Register(dispatcher);
        TeamCommands.Register(dispatcher);
    }

    public static void ServerTick(MinecraftServer server) {
        if(server.getTickCount() % 20 == 0){
            PlayerList players = server.getPlayerList();
            int R = MCPaintballGameEvents.INSTANCE.RedPoints;
            int G = MCPaintballGameEvents.INSTANCE.GreenPoints;
            int B = MCPaintballGameEvents.INSTANCE.BluePoints;
            boolean Game = MCPaintballGameEvents.INSTANCE.GameStarted;
            boolean Match = MCPaintballGameEvents.INSTANCE.MatchStarted;
            players.getPlayers().forEach(player -> ServerPlayNetworking.send(player,new SaveDataS2CPacket(R,G,B,Game,Match)));
        }
    }


}
