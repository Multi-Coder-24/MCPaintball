package org.multicoder.mcpaintball.client.entity_renderers;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;
import org.multicoder.mcpaintball.common.MCPaintball;
import org.multicoder.mcpaintball.common.entity.GreenPaintballEntity;
import org.multicoder.mcpaintball.common.entity.RedPaintballEntity;

public class GreenPaintballEntityRender extends ArrowRenderer<GreenPaintballEntity, ArrowRenderState> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"textures/entity/projectiles/green_paintball.png");

    public GreenPaintballEntityRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected @NonNull Identifier getTextureLocation(@NonNull ArrowRenderState state) {
        return TEXTURE;
    }

    @Override
    public @NonNull ArrowRenderState createRenderState() {
        return new ArrowRenderState();
    }
}
