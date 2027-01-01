package org.multicoder.mcpaintball.common;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.world.item.CreativeModeTabs;
import org.multicoder.mcpaintball.common.core.*;
import org.multicoder.mcpaintball.common.event.MCPaintballGameEvents;
import org.multicoder.mcpaintball.common.network.SaveDataS2CPacket;

public class MCPaintball implements ModInitializer {
	public static final String MOD_ID = "mcpaintball";

	@Override
	public void onInitialize() {
		MCPaintballItems.Initialize();
		MCPaintballEntities.Initialize();
		MCPaintballParticles.Initialize();
		MCPaintballAttachments.Initialize();
		MCPaintballArmorMaterials.Initialize();
		MCPaintballSounds.Initialize();
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.OP_BLOCKS).register(MCPaintballGameEvents::ModifyCreative);
		ServerLifecycleEvents.SERVER_STARTED.register(MCPaintballGameEvents::ServerStart);
		ServerPlayerEvents.JOIN.register(MCPaintballGameEvents::PlayerJoin);
		CommandRegistrationCallback.EVENT.register(MCPaintballGameEvents::CommandRegister);
		PayloadTypeRegistry.clientboundPlay().register(SaveDataS2CPacket.TYPE,SaveDataS2CPacket.STREAM_CODEC);
		ServerTickEvents.START_SERVER_TICK.register(MCPaintballGameEvents::ServerTick);
	}
}
