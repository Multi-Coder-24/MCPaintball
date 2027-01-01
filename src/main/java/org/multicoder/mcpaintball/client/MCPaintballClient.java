package org.multicoder.mcpaintball.client;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.client.entity_renderers.BluePaintballEntityRender;
import org.multicoder.mcpaintball.client.entity_renderers.GreenPaintballEntityRender;
import org.multicoder.mcpaintball.client.entity_renderers.RedPaintballEntityRender;
import org.multicoder.mcpaintball.common.entity.*;

public class MCPaintballClient {

    public static final EntityRendererProvider<RedPaintGrenadeEntity> RED_PAINT_GRENADE_ENTITY_RENDERER = Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, Identifier.fromNamespaceAndPath(MCPaintball.MODID,"red_paint_grenade"),ThrownItemRenderer::new);
    public static final EntityRendererProvider<GreenPaintGrenadeEntity> GREEN_PAINT_GRENADE_ENTITY_RENDERER = Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, Identifier.fromNamespaceAndPath(MCPaintball.MODID,"green_paint_grenade"),ThrownItemRenderer::new);
    public static final EntityRendererProvider<BluePaintGrenadeEntity> BLUE_PAINT_GRENADE_ENTITY_RENDERER = Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, Identifier.fromNamespaceAndPath(MCPaintball.MODID,"blue_paint_grenade"),ThrownItemRenderer::new);
    public static final EntityRendererProvider<RedPaintballEntity> RED_PAINTBALL_RENDERER = Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, Identifier.fromNamespaceAndPath(MCPaintball.MODID,"red_paintball"), RedPaintballEntityRender::new);
    public static final EntityRendererProvider<GreenPaintballEntity> GREEN_PAINTBALL_RENDERER = Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, Identifier.fromNamespaceAndPath(MCPaintball.MODID,"green_paintball"), GreenPaintballEntityRender::new);
    public static final EntityRendererProvider<BluePaintballEntity> BLUE_PAINTBALL_RENDERER = Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, Identifier.fromNamespaceAndPath(MCPaintball.MODID,"blue_paintball"), BluePaintballEntityRender::new);


}
