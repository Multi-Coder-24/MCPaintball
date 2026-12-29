package org.multicoder.mcpaintball.common.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.server.command.EnumArgument;
import org.multicoder.mcpaintball.common.core.MCPaintballAttachments;
import org.multicoder.mcpaintball.common.util.PaintballTeam;

public class TeamCommands {
    public static void Register(CommandDispatcher<CommandSourceStack> dispatcher){
        dispatcher.register(Commands.literal(Component.translatable("text.mcpaintball.prefix").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.team").getString()).executes(TeamCommands::CheckTeam).then(Commands.argument("team", EnumArgument.enumArgument(PaintballTeam.class)).executes(TeamCommands::SetTeam)))).createBuilder().build();
    }

    @SuppressWarnings("all")
    private static int CheckTeam(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer serverPlayer = context.getSource().getPlayerOrException();
        int TeamValue = serverPlayer.getData(MCPaintballAttachments.TEAM.get());
        TeamValue--;
        if(TeamValue == -1){
            serverPlayer.sendSystemMessage(Component.translatable("command.mcpaintball.team_none"));
            return 0;
        }
        else {
            PaintballTeam team = PaintballTeam.values()[TeamValue];
            serverPlayer.sendSystemMessage(Component.translatable("command.mcpaintball.team",team.name()));
            return 0;
        }
    }

    private static int SetTeam(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer serverPlayer = context.getSource().getPlayerOrException();
        PaintballTeam team = context.getArgument("team", PaintballTeam.class);
        int TeamValue = team.ordinal() + 1;
        serverPlayer.setData(MCPaintballAttachments.TEAM.get(), TeamValue);
        serverPlayer.sendSystemMessage(Component.translatable("command.mcpaintball.team_set",team.name()));
        return 0;
    }

}
