package org.multicoder.mcpaintball.common.core;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.mcpaintball.MCPaintball;

import java.util.function.Supplier;

public class MCPaintballParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(Registries.PARTICLE_TYPE, MCPaintball.MODID);
    public static final Supplier<SimpleParticleType> RED_SMOKE = PARTICLES.register("red_smoke",() -> new SimpleParticleType(true));
    public static final Supplier<SimpleParticleType> GREEN_SMOKE = PARTICLES.register("green_smoke",() -> new SimpleParticleType(true));
    public static final Supplier<SimpleParticleType> BLUE_SMOKE = PARTICLES.register("blue_smoke",() -> new SimpleParticleType(true));
}
