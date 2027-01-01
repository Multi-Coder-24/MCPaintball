package org.multicoder.mcpaintball.common.core;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import org.multicoder.mcpaintball.common.MCPaintball;

public class MCPaintballParticles {
    public static final SimpleParticleType RED_SMOKE = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"red_smoke"), FabricParticleTypes.simple(true));
    public static final SimpleParticleType GREEN_SMOKE = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"green_smoke"), FabricParticleTypes.simple(true));
    public static final SimpleParticleType BLUE_SMOKE = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"blue_smoke"), FabricParticleTypes.simple(true));


    public static void Initialize(){}
}
