package org.multicoder.mcpaintball.common.core;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.mcpaintball.MCPaintball;

@SuppressWarnings("unused")
public class MCPaintballItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MCPaintball.MODID);

    public static final DeferredItem<Item> PAINTBALL_PISTOL = ITEMS.registerItem("paintball_pistol",Item::new);
    public static final DeferredItem<Item> PAINTBALL_RIFLE = ITEMS.registerItem("paintball_rifle",Item::new);
    public static final DeferredItem<Item> RED_PAINT_GRENADE = ITEMS.registerItem("red_paint_grenade",Item::new);
    public static final DeferredItem<Item> GREEN_PAINT_GRENADE = ITEMS.registerItem("green_paint_grenade",Item::new);
    public static final DeferredItem<Item> BLUE_PAINT_GRENADE = ITEMS.registerItem("blue_paint_grenade",Item::new);
}
