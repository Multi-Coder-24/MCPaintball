package org.multicoder.mcpaintball.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import org.multicoder.mcpaintball.client.entity_renderers.BluePaintballEntityRender;
import org.multicoder.mcpaintball.client.entity_renderers.GreenPaintballEntityRender;
import org.multicoder.mcpaintball.client.entity_renderers.RedPaintballEntityRender;
import org.multicoder.mcpaintball.common.core.MCPaintballEntities;
import org.multicoder.mcpaintball.common.core.MCPaintballParticles;

public class MCPaintballClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(MCPaintballEntities.RED_PAINT_GRENADE, ThrownItemRenderer::new);
        EntityRenderers.register(MCPaintballEntities.GREEN_PAINT_GRENADE, ThrownItemRenderer::new);
        EntityRenderers.register(MCPaintballEntities.BLUE_PAINT_GRENADE, ThrownItemRenderer::new);
        EntityRenderers.register(MCPaintballEntities.RED_PAINTBALL, RedPaintballEntityRender::new);
        EntityRenderers.register(MCPaintballEntities.GREEN_PAINTBALL, GreenPaintballEntityRender::new);
        EntityRenderers.register(MCPaintballEntities.BLUE_PAINTBALL, BluePaintballEntityRender::new);

        ParticleProviderRegistry.getInstance().register(MCPaintballParticles.RED_SMOKE, CampfireSmokeParticle.CosyProvider::new);
        ParticleProviderRegistry.getInstance().register(MCPaintballParticles.GREEN_SMOKE, CampfireSmokeParticle.CosyProvider::new);
        ParticleProviderRegistry.getInstance().register(MCPaintballParticles.BLUE_SMOKE, CampfireSmokeParticle.CosyProvider::new);
    }
}
