package com.github.lukoxyz.customanvil;

import com.github.lukoxyz.customanvil.util.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.EnumSet;
import java.util.Set;

public interface AnvilConstants {

    Set<Material> ALLOWED_TOOLS = EnumSet.of(
            // Espadas
            Material.WOOD_SWORD, Material.STONE_SWORD, Material.IRON_SWORD,
            Material.GOLD_SWORD, Material.DIAMOND_SWORD,

            // Machados
            Material.WOOD_AXE, Material.STONE_AXE, Material.IRON_AXE,
            Material.GOLD_AXE, Material.DIAMOND_AXE,

            // Picaretas
            Material.WOOD_PICKAXE, Material.STONE_PICKAXE, Material.IRON_PICKAXE,
            Material.GOLD_PICKAXE, Material.DIAMOND_PICKAXE,

            // Enxadas
            Material.WOOD_HOE, Material.STONE_HOE, Material.IRON_HOE,
            Material.GOLD_HOE, Material.DIAMOND_HOE,

            // Pás
            Material.WOOD_SPADE, Material.STONE_SPADE, Material.IRON_SPADE,
            Material.GOLD_SPADE, Material.DIAMOND_SPADE,

            // Capacetes
            Material.LEATHER_HELMET, Material.CHAINMAIL_HELMET, Material.IRON_HELMET,
            Material.GOLD_HELMET, Material.DIAMOND_HELMET,

            // Peitorais
            Material.LEATHER_CHESTPLATE, Material.CHAINMAIL_CHESTPLATE, Material.IRON_CHESTPLATE,
            Material.GOLD_CHESTPLATE, Material.DIAMOND_CHESTPLATE,

            // Calças
            Material.LEATHER_LEGGINGS, Material.CHAINMAIL_LEGGINGS, Material.IRON_LEGGINGS,
            Material.GOLD_LEGGINGS, Material.DIAMOND_LEGGINGS,

            // Botas
            Material.LEATHER_BOOTS, Material.CHAINMAIL_BOOTS, Material.IRON_BOOTS,
            Material.GOLD_BOOTS, Material.DIAMOND_BOOTS
    );

    ItemStack INVALID_ITEM_TYPE = ItemBuilder.of(Material.BARRIER)
            .name("§cOs Items não são iguais.")
            .make();

    ItemStack INVALID_EMPTY = ItemBuilder.of(Material.BARRIER)
            .name("§c")
            .make();

}
