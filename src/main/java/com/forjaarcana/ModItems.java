package com.forjaarcana;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.equipment.ArmorType;

public final class ModItems {
    private ModItems() {}

    public static final Item ARCANE_INGOT = register("arcane_ingot", Item::new, new Item.Properties());

    // Herramientas y armas
    public static final Item ARCANE_SWORD = register("arcane_sword", ArcaneSwordItem::new,
            new Item.Properties().sword(ArcaneMaterials.TOOL, 3.0F, -2.4F));
    public static final Item ARCANE_PICKAXE = register("arcane_pickaxe", Item::new,
            new Item.Properties().pickaxe(ArcaneMaterials.TOOL, 1.0F, -2.8F));
    public static final Item ARCANE_AXE = register("arcane_axe",
            p -> new AxeItem(ArcaneMaterials.TOOL, 5.0F, -3.0F, p), new Item.Properties());
    public static final Item ARCANE_SHOVEL = register("arcane_shovel",
            p -> new ShovelItem(ArcaneMaterials.TOOL, 1.5F, -3.0F, p), new Item.Properties());
    public static final Item ARCANE_HOE = register("arcane_hoe",
            p -> new HoeItem(ArcaneMaterials.TOOL, -1.0F, 0.0F, p), new Item.Properties());

    // Armadura
    public static final Item ARCANE_HELMET = armor("arcane_helmet", ArmorType.HELMET);
    public static final Item ARCANE_CHESTPLATE = armor("arcane_chestplate", ArmorType.CHESTPLATE);
    public static final Item ARCANE_LEGGINGS = armor("arcane_leggings", ArmorType.LEGGINGS);
    public static final Item ARCANE_BOOTS = armor("arcane_boots", ArmorType.BOOTS);

    private static Item armor(String name, ArmorType type) {
        return register(name, Item::new, new Item.Properties()
                .humanoidArmor(ArcaneMaterials.ARMOR, type)
                .durability(type.getDurability(ArcaneMaterials.BASE_DURABILITY)));
    }

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, ForjaArcana.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(props.setId(key)));
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(tab -> {
            tab.accept(ARCANE_PICKAXE);
            tab.accept(ARCANE_AXE);
            tab.accept(ARCANE_SHOVEL);
            tab.accept(ARCANE_HOE);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(tab -> {
            tab.accept(ARCANE_SWORD);
            tab.accept(ARCANE_HELMET);
            tab.accept(ARCANE_CHESTPLATE);
            tab.accept(ARCANE_LEGGINGS);
            tab.accept(ARCANE_BOOTS);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(tab -> tab.accept(ARCANE_INGOT));
    }
}
