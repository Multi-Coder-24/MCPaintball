package org.multicoder.mcpaintball.client.core;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.common.core.MCPaintballParticles;

import java.util.function.Supplier;

public class MCPaintballParticleProvider {
    public static final DeferredRegister<ParticleProvider<?>> PARTICLE_PROVIDER = DeferredRegister.create(BuiltInClientRegistries.PARTICLE_PROVIDER.key(), MCPaintball.MODID);

    public static final Supplier<ParticleProvider<?>> RED_SMOKE_REG = PARTICLE_PROVIDER.register("red_smoke",() ->  ParticleResources.instantiateSpriteParticleRegistration(MCPaintballParticles.RED_SMOKE.get(),CampfireSmokeParticle.CosyProvider::new));
    public static final Supplier<ParticleProvider<?>> GREEN_SMOKE_REG = PARTICLE_PROVIDER.register("green_smoke",() ->  ParticleResources.instantiateSpriteParticleRegistration(MCPaintballParticles.GREEN_SMOKE.get(),CampfireSmokeParticle.CosyProvider::new));
    public static final Supplier<ParticleProvider<?>> BLUE_SMOKE_REG = PARTICLE_PROVIDER.register("blue_smoke",() ->  ParticleResources.instantiateSpriteParticleRegistration(MCPaintballParticles.BLUE_SMOKE.get(),CampfireSmokeParticle.CosyProvider::new));


}
