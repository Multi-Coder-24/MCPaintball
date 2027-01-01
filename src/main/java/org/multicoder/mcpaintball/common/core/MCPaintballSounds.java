package org.multicoder.mcpaintball.common.core;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import org.multicoder.mcpaintball.common.MCPaintball;

import java.util.Optional;

public class MCPaintballSounds {
    public static final SoundEvent SHOT = Registry.register(BuiltInRegistries.SOUND_EVENT, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"shot"),new SoundEvent(Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"shot"), Optional.of(16f)));
    public static final SoundEvent HIT = Registry.register(BuiltInRegistries.SOUND_EVENT, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"hit"),new SoundEvent(Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"hit"), Optional.of(16f)));
    public static final SoundEvent SPLAT = Registry.register(BuiltInRegistries.SOUND_EVENT, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"splat"),new SoundEvent(Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"splat"), Optional.of(16f)));
    public static final SoundEvent GRENADE = Registry.register(BuiltInRegistries.SOUND_EVENT, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"grenade"),new SoundEvent(Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"grenade"), Optional.of(16f)));

    public static void Initialize(){}
}
