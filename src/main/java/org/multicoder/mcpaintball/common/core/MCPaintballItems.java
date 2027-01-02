package org.multicoder.mcpaintball.common.core;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import org.multicoder.mcpaintball.common.MCPaintball;
import org.multicoder.mcpaintball.common.item.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MCPaintballItems {
    public static List<Item> ITEMS = new ArrayList<>();
    public static final Item PAINTBALL_PISTOL = Register("paintball_pistol", PistolItem::new,new Item.Properties().stacksTo(1));
    public static final Item PAINTBALL_RIFLE = Register("paintball_rifle",RifleItem::new,new Item.Properties().stacksTo(1));
    public static final Item PAINTBALL_BURST_RIFLE = Register("paintball_burst_rifle",BurstRifleItem::new,new Item.Properties().stacksTo(1));

    public static final Item RED_PAINT_GRENADE = Register("red_paint_grenade", RedPaintGrenadeItem::new,new Item.Properties().stacksTo(1));
    public static final Item GREEN_PAINT_GRENADE = Register("green_paint_grenade", GreenPaintGrenadeItem::new,new Item.Properties().stacksTo(1));
    public static final Item BLUE_PAINT_GRENADE = Register("blue_paint_grenade", BluePaintGrenadeItem::new,new Item.Properties().stacksTo(1));

    public static final Item SMOKE_GRENADE = Register("smoke_grenade", SmokeGrenadeItem::new,new Item.Properties().stacksTo(1));

    public static final Item RED_BOOTS = Register("armor/red_boots", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.RED, ArmorType.BOOTS));
    public static final Item RED_LEGGINGS = Register("armor/red_leggings", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.RED, ArmorType.LEGGINGS));
    public static final Item RED_CHESTPLATE = Register("armor/red_chestplate", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.RED, ArmorType.CHESTPLATE));
    public static final Item RED_HELMET = Register("armor/red_helmet", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.RED, ArmorType.HELMET));

    public static final Item GREEN_BOOTS = Register("armor/green_boots", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.GREEN, ArmorType.BOOTS));
    public static final Item GREEN_LEGGINGS = Register("armor/green_leggings", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.GREEN, ArmorType.LEGGINGS));
    public static final Item GREEN_CHESTPLATE = Register("armor/green_chestplate", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.GREEN, ArmorType.CHESTPLATE));
    public static final Item GREEN_HELMET = Register("armor/green_helmet", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.GREEN, ArmorType.HELMET));

    public static final Item BLUE_BOOTS = Register("armor/blue_boots", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.BLUE, ArmorType.BOOTS));
    public static final Item BLUE_LEGGINGS = Register("armor/blue_leggings", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.BLUE, ArmorType.LEGGINGS));
    public static final Item BLUE_CHESTPLATE = Register("armor/blue_chestplate", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.BLUE, ArmorType.CHESTPLATE));
    public static final Item BLUE_HELMET = Register("armor/blue_helmet", Item::new,new Item.Properties().humanoidArmor(MCPaintballArmorMaterials.BLUE, ArmorType.HELMET));

    public static Item Register(String name,Function<Item.Properties, Item> itemFactory, Item.Properties settings){
        Item item = itemFactory.apply(settings.setId(ResourceKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,name))));
        Item ReturnValue = Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,name),item);
        ITEMS.add(ReturnValue);
        return ReturnValue;
    }

    public static void Initialize(){}
}
