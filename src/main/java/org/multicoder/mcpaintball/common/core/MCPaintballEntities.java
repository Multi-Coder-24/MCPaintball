package org.multicoder.mcpaintball.common.core;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.common.entity.*;

import java.util.function.Supplier;

public class MCPaintballEntities {
    public static final DeferredRegister.Entities ENTITIES = DeferredRegister.createEntities(MCPaintball.MODID);

    public static final Supplier<EntityType<RedPaintGrenadeEntity>> RED_PAINT_GRENADE = ENTITIES.registerEntityType("red_paint_grenade",RedPaintGrenadeEntity::new,MobCategory.MISC,builder -> builder.sized(0.5f,0.5f));
    public static final Supplier<EntityType<GreenPaintGrenadeEntity>> GREEN_PAINT_GRENADE = ENTITIES.registerEntityType("green_paint_grenade", GreenPaintGrenadeEntity::new,MobCategory.MISC, builder -> builder.sized(0.5f,0.5f));
    public static final Supplier<EntityType<BluePaintGrenadeEntity>> BLUE_PAINT_GRENADE = ENTITIES.registerEntityType("blue_paint_grenade", BluePaintGrenadeEntity::new,MobCategory.MISC, builder -> builder.sized(0.5f,0.5f));

    public static final Supplier<EntityType<RedPaintballEntity>> RED_PAINTBALL = ENTITIES.registerEntityType("red_paintball",RedPaintballEntity::new,MobCategory.MISC,builder -> builder.sized(0.1f,0.1f));
    public static final Supplier<EntityType<GreenPaintballEntity>> GREEN_PAINTBALL = ENTITIES.registerEntityType("green_paintball",GreenPaintballEntity::new,MobCategory.MISC, builder -> builder.sized(0.1f,0.1f));
    public static final Supplier<EntityType<BluePaintballEntity>> BLUE_PAINTBALL = ENTITIES.registerEntityType("blue_paintball",BluePaintballEntity::new,MobCategory.MISC,builder -> builder.sized(0.1f,0.1f));
}
