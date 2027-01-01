package org.multicoder.mcpaintball.common.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.*;
import org.multicoder.mcpaintball.common.event.MCPaintballGameEvents;
import org.multicoder.mcpaintball.common.util.PaintballTeam;

public class MatchCommands {
    public static void Register(CommandDispatcher<CommandSourceStack> dispatcher){
        dispatcher.register(Commands.literal(Component.translatable("text.mcpaintball.prefix").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.match").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.start").getString()).executes(MatchCommands::StartMatch)).then(Commands.literal(Component.translatable("text.mcpaintball.stop").getString()).executes(MatchCommands::StopMatch)).then(Commands.literal(Component.translatable("text.mcpaintball.winner").getString()).executes(MatchCommands::MatchWinner)))).createBuilder().build();
        dispatcher.register(Commands.literal(Component.translatable("text.mcpaintball.prefix").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.game").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.start").getString()).executes(MatchCommands::StartGame)).then(Commands.literal(Component.translatable("text.mcpaintball.stop").getString()).executes(MatchCommands::StopGame)))).createBuilder().build();
    }

    private static int MatchWinner(CommandContext<CommandSourceStack> context) {
        int WinningTeam = MCPaintballGameEvents.INSTANCE.WinningTeam();
        WinningTeam--;
        PaintballTeam winners = PaintballTeam.values()[WinningTeam];
        context.getSource().getServer().getPlayerList().broadcastSystemMessage(Component.translatable("command.mcpaintball.match_winner",winners.name()),true);
        return 0;
    }

    private static int StopGame(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if(MCPaintballGameEvents.INSTANCE.StopGame()){
            context.getSource().getServer().getPlayerList().broadcastSystemMessage(Component.translatable("command.mcpaintball.game_stop"),false);
            return 0;
        }else{
            context.getSource().getPlayerOrException().sendSystemMessage(Component.translatable("command.mcpaintball.game_stop_error"));
            return 1;
        }
    }

    private static int StartGame(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if(MCPaintballGameEvents.INSTANCE.StartGame()){
            context.getSource().getServer().getPlayerList().broadcastSystemMessage(Component.translatable("command.mcpaintball.game_start"),false);
            return 0;
        }else{
            context.getSource().getPlayerOrException().sendSystemMessage(Component.translatable("command.mcpaintball.game_start_error"));
            return 1;
        }
    }

    private static int StopMatch(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if(MCPaintballGameEvents.INSTANCE.StopMatch()){
            context.getSource().getServer().getPlayerList().broadcastSystemMessage(Component.translatable("command.mcpaintball.match_stop"),false);
            return 0;
        }else{
            context.getSource().getPlayerOrException().sendSystemMessage(Component.translatable("command.mcpaintball.match_stop_error"));
            return 1;
        }
    }

    private static int StartMatch(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if(MCPaintballGameEvents.INSTANCE.StartMatch()){
            context.getSource().getServer().getPlayerList().broadcastSystemMessage(Component.translatable("command.mcpaintball.match_start"),false);
            return 0;
        }else{
            context.getSource().getPlayerOrException().sendSystemMessage(Component.translatable("command.mcpaintball.match_start_error"));
            return 1;
        }
    }
}
