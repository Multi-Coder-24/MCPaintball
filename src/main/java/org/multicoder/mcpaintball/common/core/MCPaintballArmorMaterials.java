package org.multicoder.mcpaintball.common.core;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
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
import org.multicoder.mcpaintball.common.MCPaintball;

import java.util.Map;

public class MCPaintballArmorMaterials {
    public static final ResourceKey<EquipmentAsset> RED_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"red"));
    public static final ResourceKey<EquipmentAsset> GREEN_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"green"));
    public static final ResourceKey<EquipmentAsset> BLUE_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MCPaintball.MOD_ID,"blue"));
    public static final ArmorMaterial RED = new ArmorMaterial(1000, Map.of(
            ArmorType.HELMET, 0,
            ArmorType.CHESTPLATE, 0,
            ArmorType.LEGGINGS, 0,
            ArmorType.BOOTS, 0
    ),1, SoundEvents.ARMOR_EQUIP_GENERIC,0,0, ConventionalItemTags.HIDDEN_FROM_RECIPE_VIEWERS,RED_KEY);
    public static final ArmorMaterial GREEN = new ArmorMaterial(1000, Map.of(
            ArmorType.HELMET, 0,
            ArmorType.CHESTPLATE, 0,
            ArmorType.LEGGINGS, 0,
            ArmorType.BOOTS, 0
    ),1, SoundEvents.ARMOR_EQUIP_GENERIC,0,0, ConventionalItemTags.HIDDEN_FROM_RECIPE_VIEWERS,GREEN_KEY);
    public static final ArmorMaterial BLUE = new ArmorMaterial(1000, Map.of(
            ArmorType.HELMET, 0,
            ArmorType.CHESTPLATE, 0,
            ArmorType.LEGGINGS, 0,
            ArmorType.BOOTS, 0
    ),1, SoundEvents.ARMOR_EQUIP_GENERIC,0,0, ConventionalItemTags.HIDDEN_FROM_RECIPE_VIEWERS,BLUE_KEY);

    public static void Initialize(){}
}
