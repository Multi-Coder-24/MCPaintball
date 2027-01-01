package org.multicoder.mcpaintball.common.core;

import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.multicoder.mcpaintball.MCPaintball;

import java.util.function.Supplier;

public class MCPaintballAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES.key(), MCPaintball.MODID);

    public static final Supplier<AttachmentType<Integer>> TEAM = ATTACHMENTS.register("team",() -> AttachmentType.builder(() -> 0).serialize(Codec.INT.fieldOf("team")).build());
}
