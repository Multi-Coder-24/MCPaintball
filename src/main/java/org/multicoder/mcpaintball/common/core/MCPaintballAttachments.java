package org.multicoder.mcpaintball.common.core;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import org.multicoder.mcpaintball.common.MCPaintball;

public class MCPaintballAttachments {
    public static final AttachmentType<Integer> TEAM = AttachmentRegistry.create(Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"team"),builder -> builder.persistent(Codec.INT).copyOnDeath().initializer(() -> 0).buildAndRegister(Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"team")));

    public static void Initialize(){}
}
