package org.multicoder.mcpaintball.common.event;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTabOutput;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import org.multicoder.mcpaintball.common.commands.MatchCommands;
import org.multicoder.mcpaintball.common.commands.TeamCommands;
import org.multicoder.mcpaintball.common.core.MCPaintballAttachments;
import org.multicoder.mcpaintball.common.core.MCPaintballItems;
import org.multicoder.mcpaintball.common.data.MCPaintballSaveData;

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
}
