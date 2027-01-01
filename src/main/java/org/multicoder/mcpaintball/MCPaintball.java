package org.multicoder.mcpaintball;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.multicoder.mcpaintball.common.core.*;

@Mod(MCPaintball.MODID)
public class MCPaintball {
    public static final String MODID = "mcpaintball";
    public MCPaintball(IEventBus eventBus, ModContainer ignored) {
        MCPaintballItems.ITEMS.register(eventBus);
        MCPaintballEntities.ENTITIES.register(eventBus);
        MCPaintballAttachments.ATTACHMENTS.register(eventBus);
        MCPaintballParticles.PARTICLES.register(eventBus);
        MCPaintballSounds.SOUNDS.register(eventBus);
    }
}
