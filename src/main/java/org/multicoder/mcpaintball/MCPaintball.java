package org.multicoder.mcpaintball;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.multicoder.mcpaintball.client.core.MCPaintballEntityProvider;
import org.multicoder.mcpaintball.client.core.MCPaintballParticleProvider;
import org.multicoder.mcpaintball.common.core.*;
import org.slf4j.Logger;

@Mod(MCPaintball.MODID)
public class MCPaintball {
    public static final String MODID = "mcpaintball";
    public static final Logger LOGGER = LogUtils.getLogger();
    public MCPaintball(IEventBus eventBus, ModContainer ignored) {
        LOGGER.debug("Initialisation Of MCPaintball");
        MCPaintballItems.ITEMS.register(eventBus);
        MCPaintballEntities.ENTITIES.register(eventBus);
        MCPaintballAttachments.ATTACHMENTS.register(eventBus);
        MCPaintballParticles.PARTICLES.register(eventBus);
        MCPaintballSounds.SOUNDS.register(eventBus);
        MCPaintballEntityProvider.ENTITY_RENDERERS.register(eventBus);
        MCPaintballParticleProvider.PARTICLE_PROVIDER.register(eventBus);
        LOGGER.debug("MCPaintball Initialised");
    }
}
