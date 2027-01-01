package org.multicoder.mcpaintball.common.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;
import org.multicoder.mcpaintball.client.MCPaintballClient;
import org.multicoder.mcpaintball.common.MCPaintball;

public record SaveDataS2CPacket(int red,int green,int blue,boolean game,boolean match) implements CustomPacketPayload {
    public static final Type<SaveDataS2CPacket> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"data_sync"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SaveDataS2CPacket> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.INT,SaveDataS2CPacket::red, ByteBufCodecs.INT,SaveDataS2CPacket::green, ByteBufCodecs.INT,SaveDataS2CPacket::blue, ByteBufCodecs.BOOL,SaveDataS2CPacket::game, ByteBufCodecs.BOOL,SaveDataS2CPacket::match, SaveDataS2CPacket::new);

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void Handle(SaveDataS2CPacket payload, ClientPlayNetworking.Context ignored) {
        MCPaintballClient.RedCache = payload.red;
        MCPaintballClient.GreenCache = payload.green;
        MCPaintballClient.BlueCache = payload.blue;
        MCPaintballClient.GameRunCache = payload.game;
        MCPaintballClient.MatchRunCache = payload.match;
    }
}
