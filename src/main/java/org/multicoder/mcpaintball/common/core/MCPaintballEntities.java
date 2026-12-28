package org.multicoder.mcpaintball.common.core;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.common.entity.BluePaintGrenadeEntity;
import org.multicoder.mcpaintball.common.entity.GreenPaintGrenadeEntity;
import org.multicoder.mcpaintball.common.entity.RedPaintGrenadeEntity;

import java.util.function.Supplier;

public class MCPaintballEntities {
    public static final DeferredRegister.Entities ENTITIES = DeferredRegister.createEntities(MCPaintball.MODID);

    public static final Supplier<EntityType<RedPaintGrenadeEntity>> RED_PAINT_GRENADE = ENTITIES.registerEntityType("red_paint_grenade",RedPaintGrenadeEntity::new,MobCategory.MISC,builder -> builder.sized(0.5f,0.5f));
    public static final Supplier<EntityType<GreenPaintGrenadeEntity>> GREEN_PAINT_GRENADE = ENTITIES.registerEntityType("green_paint_grenade", GreenPaintGrenadeEntity::new,MobCategory.MISC, builder -> builder.sized(0.5f,0.5f));
    public static final Supplier<EntityType<BluePaintGrenadeEntity>> BLUE_PAINT_GRENADE = ENTITIES.registerEntityType("blue_paint_grenade", BluePaintGrenadeEntity::new,MobCategory.MISC, builder -> builder.sized(0.5f,0.5f));
}
