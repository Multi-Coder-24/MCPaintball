package org.multicoder.mcpaintball.client;

import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.client.entity_renderers.BluePaintballEntityRender;
import org.multicoder.mcpaintball.client.entity_renderers.GreenPaintballEntityRender;
import org.multicoder.mcpaintball.client.entity_renderers.RedPaintballEntityRender;
import org.multicoder.mcpaintball.common.core.MCPaintballEntities;
import org.multicoder.mcpaintball.common.core.MCPaintballParticles;

@EventBusSubscriber(modid = MCPaintball.MODID,value = Dist.CLIENT)
public class MCPaintballClient {

    @SubscribeEvent
    public static void RegisterEntityRenderers(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(MCPaintballEntities.RED_PAINT_GRENADE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(MCPaintballEntities.GREEN_PAINT_GRENADE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(MCPaintballEntities.BLUE_PAINT_GRENADE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(MCPaintballEntities.RED_PAINTBALL.get(), RedPaintballEntityRender::new);
        event.registerEntityRenderer(MCPaintballEntities.GREEN_PAINTBALL.get(), GreenPaintballEntityRender::new);
        event.registerEntityRenderer(MCPaintballEntities.BLUE_PAINTBALL.get(), BluePaintballEntityRender::new);
    }

    @SubscribeEvent
    public static void ParticleRegistry(RegisterParticleProvidersEvent event){
        MCPaintball.LOGGER.info("Particle Reg");
        event.registerSpriteSet(MCPaintballParticles.RED_SMOKE.get(), CampfireSmokeParticle.CosyProvider::new);
        event.registerSpriteSet(MCPaintballParticles.GREEN_SMOKE.get(), CampfireSmokeParticle.CosyProvider::new);
        event.registerSpriteSet(MCPaintballParticles.BLUE_SMOKE.get(), CampfireSmokeParticle.CosyProvider::new);
    }

}
