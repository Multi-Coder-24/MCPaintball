package org.multicoder.mcpaintball.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.resources.Identifier;
import org.multicoder.mcpaintball.client.entity_renderers.BluePaintballEntityRender;
import org.multicoder.mcpaintball.client.entity_renderers.GreenPaintballEntityRender;
import org.multicoder.mcpaintball.client.entity_renderers.RedPaintballEntityRender;
import org.multicoder.mcpaintball.client.overlay.PaintballDataOverlay;
import org.multicoder.mcpaintball.common.MCPaintball;
import org.multicoder.mcpaintball.common.core.MCPaintballEntities;
import org.multicoder.mcpaintball.common.core.MCPaintballParticles;
import org.multicoder.mcpaintball.common.network.SaveDataS2CPacket;

public class MCPaintballClient implements ClientModInitializer {
    public static int RedCache = 0;
    public static int GreenCache = 0;
    public static int BlueCache = 0;
    public static boolean GameRunCache = false;
    public static boolean MatchRunCache = false;

    @Override
    @SuppressWarnings("all")
    public void onInitializeClient() {
        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"data_overlay"),PaintballDataOverlay::extractRenderState);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,MCPaintballEntities.RED_PAINT_GRENADE, ThrownItemRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,MCPaintballEntities.GREEN_PAINT_GRENADE, ThrownItemRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,MCPaintballEntities.BLUE_PAINT_GRENADE, ThrownItemRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,MCPaintballEntities.RED_PAINTBALL, RedPaintballEntityRender::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,MCPaintballEntities.GREEN_PAINTBALL, GreenPaintballEntityRender::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,MCPaintballEntities.BLUE_PAINTBALL, BluePaintballEntityRender::new);

        ParticleProviderRegistry.getInstance().register(MCPaintballParticles.RED_SMOKE, CampfireSmokeParticle.CosyProvider::new);
        ParticleProviderRegistry.getInstance().register(MCPaintballParticles.GREEN_SMOKE, CampfireSmokeParticle.CosyProvider::new);
        ParticleProviderRegistry.getInstance().register(MCPaintballParticles.BLUE_SMOKE, CampfireSmokeParticle.CosyProvider::new);
        ClientPlayNetworking.registerGlobalReceiver(SaveDataS2CPacket.TYPE, SaveDataS2CPacket::Handle);
    }
}
