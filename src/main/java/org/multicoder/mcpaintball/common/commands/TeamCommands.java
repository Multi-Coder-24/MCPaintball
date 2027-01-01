package org.multicoder.mcpaintball.common.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.ArgumentUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.MessageArgument;
import net.minecraft.commands.arguments.SerializableArgumentTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.multicoder.mcpaintball.common.core.MCPaintballAttachments;
import org.multicoder.mcpaintball.common.core.MCPaintballItems;
import org.multicoder.mcpaintball.common.util.PaintballTeam;

import java.util.Objects;

public class TeamCommands {
    public static void Register(CommandDispatcher<CommandSourceStack> dispatcher){
        dispatcher.register(Commands.literal(Component.translatable("text.mcpaintball.prefix").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.team").getString()).executes(TeamCommands::CheckTeam).then(Commands.argument("team", MessageArgument.message()).executes(TeamCommands::SetTeam)))).createBuilder().build();
        dispatcher.register(Commands.literal(Component.translatable("text.mcpaintball.prefix").getString()).then(Commands.literal(Component.translatable("text.mcpaintball.kit").getString()).executes(TeamCommands::Kit))).createBuilder().build();
    }

    private static int Kit(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        int Team = player.getData(MCPaintballAttachments.TEAM.get());
        switch(Team){
            case 1: {
                player.addItem(new ItemStack(MCPaintballItems.PAINTBALL_PISTOL.asItem()));
                player.addItem(new ItemStack(MCPaintballItems.PAINTBALL_RIFLE.asItem()));
                player.addItem(new ItemStack(MCPaintballItems.RED_PAINT_GRENADE.asItem(),16));
                player.addItem(MCPaintballItems.RED_BOOTS.toStack());
                player.addItem(MCPaintballItems.RED_LEGGINGS.toStack());
                player.addItem(MCPaintballItems.RED_CHESTPLATE.toStack());
                player.addItem(MCPaintballItems.RED_HELMET.toStack());
                return 0;
            }
            case 2:{
                player.addItem(new ItemStack(MCPaintballItems.PAINTBALL_PISTOL.asItem()));
                player.addItem(new ItemStack(MCPaintballItems.PAINTBALL_RIFLE.asItem()));
                player.addItem(new ItemStack(MCPaintballItems.GREEN_PAINT_GRENADE.asItem(),16));
                player.addItem(MCPaintballItems.GREEN_BOOTS.toStack());
                player.addItem(MCPaintballItems.GREEN_LEGGINGS.toStack());
                player.addItem(MCPaintballItems.GREEN_CHESTPLATE.toStack());
                player.addItem(MCPaintballItems.GREEN_HELMET.toStack());
                return 0;
            }
            case 3:{
                player.addItem(new ItemStack(MCPaintballItems.PAINTBALL_PISTOL.asItem()));
                player.addItem(new ItemStack(MCPaintballItems.PAINTBALL_RIFLE.asItem()));
                player.addItem(new ItemStack(MCPaintballItems.BLUE_PAINT_GRENADE.asItem(),16));
                player.addItem(MCPaintballItems.BLUE_BOOTS.toStack());
                player.addItem(MCPaintballItems.BLUE_LEGGINGS.toStack());
                player.addItem(MCPaintballItems.BLUE_CHESTPLATE.toStack());
                player.addItem(MCPaintballItems.BLUE_HELMET.toStack());
                return 0;
            }
        }
        return 1;
    }

    private static int CheckTeam(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer serverPlayer = context.getSource().getPlayerOrException();
        int TeamValue = serverPlayer.getData(MCPaintballAttachments.TEAM.get());
        TeamValue--;
        if(TeamValue == -1){
            serverPlayer.sendSystemMessage(Component.translatable("command.mcpaintball.team_none"));
            return 1;
        }
        else {
            PaintballTeam team = PaintballTeam.values()[TeamValue];
            serverPlayer.sendSystemMessage(Component.translatable("command.mcpaintball.team",team.name()));
            return 0;
        }
    }

    private static int SetTeam(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer serverPlayer = context.getSource().getPlayerOrException();
        try{
            PaintballTeam team = PaintballTeam.valueOf(MessageArgument.getMessage(context,"team").getString().toUpperCase());
            int TeamValue = team.ordinal() + 1;
            serverPlayer.setData(MCPaintballAttachments.TEAM.get(), TeamValue);
            serverPlayer.sendSystemMessage(Component.translatable("command.mcpaintball.team_set",team.name()));
            return 0;
        } catch (Exception e) {
            return 1;
        }

    }

}
