package org.multicoder.mcpaintball.common.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Util;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import org.multicoder.mcpaintball.MCPaintball;

import java.util.EnumMap;

public class MCPaintballArmorMaterials {
    public static final ResourceKey<EquipmentAsset> RED_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MCPaintball.MODID,"red"));
    public static final ResourceKey<EquipmentAsset> GREEN_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MCPaintball.MODID,"green"));
    public static final ResourceKey<EquipmentAsset> BLUE_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MCPaintball.MODID,"blue"));

    public static final ArmorMaterial RED_MATERIAL = new ArmorMaterial(1000, Util.make(new EnumMap<>(ArmorType.class), map -> {
        map.put(ArmorType.BOOTS, 0);
        map.put(ArmorType.LEGGINGS, 0);
        map.put(ArmorType.CHESTPLATE, 0);
        map.put(ArmorType.HELMET, 0);
        map.put(ArmorType.BODY, 0);
    }),1, SoundEvents.ARMOR_EQUIP_GENERIC,1,1, TagKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath("minecraft","air")),RED_ASSET);

    public static final ArmorMaterial GREEN_MATERIAL = new ArmorMaterial(1000, Util.make(new EnumMap<>(ArmorType.class), map -> {
        map.put(ArmorType.BOOTS, 0);
        map.put(ArmorType.LEGGINGS, 0);
        map.put(ArmorType.CHESTPLATE, 0);
        map.put(ArmorType.HELMET, 0);
        map.put(ArmorType.BODY, 0);
    }),1, SoundEvents.ARMOR_EQUIP_GENERIC,1,1,TagKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath("minecraft","air")),GREEN_ASSET);

    public static final ArmorMaterial BLUE_MATERIAL = new ArmorMaterial(1000, Util.make(new EnumMap<>(ArmorType.class), map -> {
        map.put(ArmorType.BOOTS, 0);
        map.put(ArmorType.LEGGINGS, 0);
        map.put(ArmorType.CHESTPLATE, 0);
        map.put(ArmorType.HELMET, 0);
        map.put(ArmorType.BODY, 0);
    }),1, SoundEvents.ARMOR_EQUIP_GENERIC,1,1,TagKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath("minecraft","air")),BLUE_ASSET);
}
