package org.multicoder.mcpaintball.common.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.mcpaintball.MCPaintball;

import java.util.Optional;
import java.util.function.Supplier;

public class MCPaintballSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, MCPaintball.MODID);

    public static final Supplier<SoundEvent> SHOT = SOUNDS.register("shot",() -> new SoundEvent(Identifier.fromNamespaceAndPath(MCPaintball.MODID,"shot"), Optional.of(16f)));
    public static final Supplier<SoundEvent> HIT = SOUNDS.register("hit",() -> new SoundEvent(Identifier.fromNamespaceAndPath(MCPaintball.MODID,"hit"), Optional.of(16f)));
    public static final Supplier<SoundEvent> SPLAT = SOUNDS.register("splat",() -> new SoundEvent(Identifier.fromNamespaceAndPath(MCPaintball.MODID,"splat"), Optional.of(16f)));
    public static final Supplier<SoundEvent> GRENADE = SOUNDS.register("grenade",() -> new SoundEvent(Identifier.fromNamespaceAndPath(MCPaintball.MODID,"grenade"), Optional.of(16f)));



}
