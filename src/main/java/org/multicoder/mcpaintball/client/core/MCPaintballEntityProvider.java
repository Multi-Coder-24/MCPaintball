package org.multicoder.mcpaintball.client.core;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.client.entity_renderers.*;
import org.multicoder.mcpaintball.common.entity.*;

import java.util.function.Supplier;

public class MCPaintballEntityProvider {
    public static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERERS = DeferredRegister.create(BuiltInClientRegistries.ENTITY_RENDERER.key(), MCPaintball.MODID);

    public static final Supplier<EntityRendererProvider<RedPaintballEntity>> RED_PAINTBALL_RENDERER = ENTITY_RENDERERS.register("red_paintball",() ->  RedPaintballEntityRender::new);
    public static final Supplier<EntityRendererProvider<GreenPaintballEntity>> GREEN_PAINTBALL_RENDERER = ENTITY_RENDERERS.register("green_paintball",() ->  GreenPaintballEntityRender::new);
    public static final Supplier<EntityRendererProvider<BluePaintballEntity>> BLUE_PAINTBALL_RENDERER = ENTITY_RENDERERS.register("blue_paintball",() ->  BluePaintballEntityRender::new);
    public static final Supplier<EntityRendererProvider<RedPaintGrenadeEntity>> RED_PAINT_GRENADE_RENDERER = ENTITY_RENDERERS.register("red_paint_grenade", () -> ThrownItemRenderer::new);
    public static final Supplier<EntityRendererProvider<GreenPaintGrenadeEntity>> GREEN_PAINT_GRENADE_RENDERER = ENTITY_RENDERERS.register("green_paint_grenade", () -> ThrownItemRenderer::new);
    public static final Supplier<EntityRendererProvider<BluePaintGrenadeEntity>> BLUE_PAINT_GRENADE_RENDERER = ENTITY_RENDERERS.register("blue_paint_grenade", () -> ThrownItemRenderer::new);


}
