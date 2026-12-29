package org.multicoder.mcpaintball.common.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.OutgoingChatMessage;
import org.multicoder.mcpaintball.common.event.MCPaintballGameEvents;

public class MatchCommands {
    public static void Register(CommandDispatcher<CommandSourceStack> dispatcher){
        dispatcher.register(Commands.literal(Component.translatable("text.mcpaintball.prefix").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.match").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.start").getString()).executes(MatchCommands::StartMatch)))).createBuilder().build();
        dispatcher.register(Commands.literal(Component.translatable("text.mcpaintball.prefix").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.match").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.stop").getString()).executes(MatchCommands::StopMatch)))).createBuilder().build();
        dispatcher.register(Commands.literal(Component.translatable("text.mcpaintball.prefix").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.game").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.start").getString()).executes(MatchCommands::StartGame)))).createBuilder().build();
        dispatcher.register(Commands.literal(Component.translatable("text.mcpaintball.prefix").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.game").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.stop").getString()).executes(MatchCommands::StopGame)))).createBuilder().build();
    }

    private static int StopGame(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if(MCPaintballGameEvents.INSTANCE.StopGame()){
            context.getSource().getPlayerOrException().sendChatMessage(new OutgoingChatMessage.Disguised(Component.translatable("command.mcpaintball.game_stop")),false, ChatType.bind(ChatType.CHAT,context.getSource()));
        }else{
            context.getSource().getPlayerOrException().sendSystemMessage(Component.translatable("command.mcpaintball.game_stop_error"));
        }
        return 0;
    }

    private static int StartGame(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if(MCPaintballGameEvents.INSTANCE.StartGame()){
            context.getSource().getPlayerOrException().sendChatMessage(new OutgoingChatMessage.Disguised(Component.translatable("command.mcpaintball.game_start")),false, ChatType.bind(ChatType.CHAT,context.getSource()));
        }else{
            context.getSource().getPlayerOrException().sendSystemMessage(Component.translatable("command.mcpaintball.game_start_error"));
        }
        return 0;
    }

    private static int StopMatch(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if(MCPaintballGameEvents.INSTANCE.StopMatch()){
            context.getSource().getPlayerOrException().sendChatMessage(new OutgoingChatMessage.Disguised(Component.translatable("command.mcpaintball.match_stop")),false, ChatType.bind(ChatType.CHAT,context.getSource()));
        }else{
            context.getSource().getPlayerOrException().sendSystemMessage(Component.translatable("command.mcpaintball.match_stop_error"));
        }
        return 0;
    }

    private static int StartMatch(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if(MCPaintballGameEvents.INSTANCE.StartMatch()){
            context.getSource().getPlayerOrException().sendChatMessage(new OutgoingChatMessage.Disguised(Component.translatable("command.mcpaintball.match_start")),false, ChatType.bind(ChatType.CHAT,context.getSource()));
        }else{
            context.getSource().getPlayerOrException().sendSystemMessage(Component.translatable("command.mcpaintball.match_start_error"));
        }
        return 0;
    }
}
