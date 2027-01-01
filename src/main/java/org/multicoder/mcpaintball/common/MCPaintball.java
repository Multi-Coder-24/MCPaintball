package org.multicoder.mcpaintball.common;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.world.item.CreativeModeTabs;
import org.multicoder.mcpaintball.common.core.*;
import org.multicoder.mcpaintball.common.event.MCPaintballGameEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MCPaintball implements ModInitializer {
	public static final String MOD_ID = "mcpaintball";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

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
	}
}
