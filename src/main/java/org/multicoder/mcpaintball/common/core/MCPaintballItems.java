package org.multicoder.mcpaintball.common.core;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.mcpaintball.MCPaintball;
import org.multicoder.mcpaintball.common.item.BluePaintGrenadeItem;
import org.multicoder.mcpaintball.common.item.GreenPaintGrenadeItem;
import org.multicoder.mcpaintball.common.item.RedPaintGrenadeItem;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@SuppressWarnings("unused")
public class MCPaintballItems {
    public static final List<DeferredItem<?>> ITEMS_LIST = new ArrayList<>();
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MCPaintball.MODID);

    public static final DeferredItem<?> PAINTBALL_PISTOL = RegisterItem("paintball_pistol",Item::new);
    public static final DeferredItem<?> PAINTBALL_RIFLE = RegisterItem("paintball_rifle",Item::new);
    public static final DeferredItem<?> RED_PAINT_GRENADE = RegisterItem("red_paint_grenade", RedPaintGrenadeItem::new);
    public static final DeferredItem<?> GREEN_PAINT_GRENADE = RegisterItem("green_paint_grenade", GreenPaintGrenadeItem::new);
    public static final DeferredItem<?> BLUE_PAINT_GRENADE = RegisterItem("blue_paint_grenade", BluePaintGrenadeItem::new);

    public static final DeferredItem<?> RED_BOOTS = RegisterItem("armor/red_boots",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.RED_MATERIAL, ArmorType.BOOTS)));
    public static final DeferredItem<?> RED_LEGGINGS = RegisterItem("armor/red_leggings",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.RED_MATERIAL, ArmorType.LEGGINGS)));
    public static final DeferredItem<?> RED_CHESTPLATE = RegisterItem("armor/red_chestplate",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.RED_MATERIAL, ArmorType.CHESTPLATE)));
    public static final DeferredItem<?> RED_HELMET = RegisterItem("armor/red_helmet",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.RED_MATERIAL, ArmorType.HELMET)));

    public static final DeferredItem<?> GREEN_BOOTS = RegisterItem("armor/green_boots",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.GREEN_MATERIAL, ArmorType.BOOTS)));
    public static final DeferredItem<?> GREEN_LEGGINGS = RegisterItem("armor/green_leggings",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.GREEN_MATERIAL, ArmorType.LEGGINGS)));
    public static final DeferredItem<?> GREEN_CHESTPLATE = RegisterItem("armor/green_chestplate",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.GREEN_MATERIAL, ArmorType.CHESTPLATE)));
    public static final DeferredItem<?> GREEN_HELMET = RegisterItem("armor/green_helmet",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.GREEN_MATERIAL, ArmorType.HELMET)));

    public static final DeferredItem<?> BLUE_BOOTS = RegisterItem("armor/blue_boots",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.BLUE_MATERIAL, ArmorType.BOOTS)));
    public static final DeferredItem<?> BLUE_LEGGINGS = RegisterItem("armor/blue_leggings",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.BLUE_MATERIAL, ArmorType.LEGGINGS)));
    public static final DeferredItem<?> BLUE_CHESTPLATE = RegisterItem("armor/blue_chestplate",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.BLUE_MATERIAL, ArmorType.CHESTPLATE)));
    public static final DeferredItem<?> BLUE_HELMET = RegisterItem("armor/blue_helmet",props -> new Item(props.humanoidArmor(MCPaintballArmorMaterials.BLUE_MATERIAL, ArmorType.HELMET)));

    public static DeferredItem<?> RegisterItem(String name, Function<Item.Properties,? extends Item> function){
        DeferredItem<?> returnValue = ITEMS.registerItem(name,function);
        ITEMS_LIST.add(returnValue);
        return returnValue;
    }

}
