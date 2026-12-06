package com.forjaarcana;

import java.util.Map;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;

public final class ArcaneMaterials {
    private ArcaneMaterials() {}

    public static final TagKey<Item> REPAIRS_ARCANE_GEAR =
            TagKey.create(BuiltInRegistries.ITEM.key(), ForjaArcana.id("repairs_arcane_gear"));
    public static final TagKey<Block> INCORRECT_FOR_ARCANE_TOOL =
            TagKey.create(Registries.BLOCK, ForjaArcana.id("incorrect_for_arcane_tool"));

    public static final int BASE_DURABILITY = 38;

    public static final ResourceKey<EquipmentAsset> ARCANE_ASSET =
            ResourceKey.create(EquipmentAssets.ROOT_ID, ForjaArcana.id("arcane"));

    // orden: incorrectBlocksForDrops, durability, speed, attackDamageBonus, enchantmentValue, repairItems
    public static final ToolMaterial TOOL = new ToolMaterial(
            INCORRECT_FOR_ARCANE_TOOL, 1800, 8.0F, 3.0F, 22, REPAIRS_ARCANE_GEAR);

    // orden: durability, defense, enchantmentValue, equipSound, toughness, knockbackResistance, repairIngredient, assetId
    public static final ArmorMaterial ARMOR = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(ArmorType.HELMET, 3, ArmorType.CHESTPLATE, 8, ArmorType.LEGGINGS, 6, ArmorType.BOOTS, 3),
            22,
            SoundEvents.ARMOR_EQUIP_DIAMOND,
            3.0F,
            0.1F,
            REPAIRS_ARCANE_GEAR,
            ARCANE_ASSET);
}
