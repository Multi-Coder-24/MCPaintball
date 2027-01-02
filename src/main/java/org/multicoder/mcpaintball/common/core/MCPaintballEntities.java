package org.multicoder.mcpaintball.common.core;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import org.multicoder.mcpaintball.common.MCPaintball;
import org.multicoder.mcpaintball.common.entity.*;

@SuppressWarnings("all")
public class MCPaintballEntities {

    public static final EntityType<RedPaintGrenadeEntity> RED_PAINT_GRENADE = Registry.register(BuiltInRegistries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"red_paint_grenade"),EntityType.Builder.<RedPaintGrenadeEntity>of(RedPaintGrenadeEntity::new,MobCategory.MISC).sized(0.1f,0.1f).build(ResourceKey.create(Registries.ENTITY_TYPE,Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"red_paint_grenade"))));
    public static final EntityType<GreenPaintGrenadeEntity> GREEN_PAINT_GRENADE = Registry.register(BuiltInRegistries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"green_paint_grenade"),EntityType.Builder.<GreenPaintGrenadeEntity>of(GreenPaintGrenadeEntity::new,MobCategory.MISC).sized(0.1f,0.1f).build(ResourceKey.create(Registries.ENTITY_TYPE,Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"green_paint_grenade"))));
    public static final EntityType<BluePaintGrenadeEntity> BLUE_PAINT_GRENADE = Registry.register(BuiltInRegistries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"blue_paint_grenade"),EntityType.Builder.<BluePaintGrenadeEntity>of(BluePaintGrenadeEntity::new,MobCategory.MISC).sized(0.1f,0.1f).build(ResourceKey.create(Registries.ENTITY_TYPE,Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"blue_paint_grenade"))));
    public static final EntityType<SmokeGrenadeEntity> SMOKE_GRENADE = Registry.register(BuiltInRegistries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"smoke_grenade"),EntityType.Builder.<SmokeGrenadeEntity>of(SmokeGrenadeEntity::new,MobCategory.MISC).sized(0.1f,0.1f).build(ResourceKey.create(Registries.ENTITY_TYPE,Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"smoke_grenade"))));

    public static final EntityType<RedPaintballEntity> RED_PAINTBALL = Registry.register(BuiltInRegistries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"red_paintball"),EntityType.Builder.<RedPaintballEntity>of(RedPaintballEntity::new,MobCategory.MISC).sized(0.1f,0.1f).build(ResourceKey.create(Registries.ENTITY_TYPE,Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"red_paintball"))));
    public static final EntityType<GreenPaintballEntity> GREEN_PAINTBALL = Registry.register(BuiltInRegistries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"green_paintball"),EntityType.Builder.<GreenPaintballEntity>of(GreenPaintballEntity::new,MobCategory.MISC).sized(0.1f,0.1f).build(ResourceKey.create(Registries.ENTITY_TYPE,Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"green_paintball"))));
    public static final EntityType<BluePaintballEntity> BLUE_PAINTBALL = Registry.register(BuiltInRegistries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"blue_paintball"),EntityType.Builder.<BluePaintballEntity>of(BluePaintballEntity::new,MobCategory.MISC).sized(0.1f,0.1f).build(ResourceKey.create(Registries.ENTITY_TYPE,Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"blue_paintball"))));

    public static void Initialize(){}
}
