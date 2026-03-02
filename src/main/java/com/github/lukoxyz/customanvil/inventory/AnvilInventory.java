package com.github.lukoxyz.customanvil.inventory;

import com.github.lukoxyz.customanvil.AnvilConstants;
import com.github.lukoxyz.customanvil.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class AnvilInventory {

    private final static ItemStack EMPTY = ItemBuilder.of(Material.STAINED_GLASS_PANE)
            .name("§1")
            .durability(15)
            .make();

    public static void init(Player player) {

        Inventory virtualAnvil = Bukkit.createInventory(null, 9, "Juntar Encantamentos");

        virtualAnvil.setItem(0, EMPTY);
        virtualAnvil.setItem(4, EMPTY);
        virtualAnvil.setItem(5, EMPTY);
        virtualAnvil.setItem(8, EMPTY);

        virtualAnvil.setItem(2, ItemBuilder.of(Material.SKULL_ITEM)
                .durability(3)
                .skullUrl("http://textures.minecraft.net/texture/9a2d891c6ae9f6baa040d736ab84d48344bb6b70d7f1a280dd12cbac4d777")
                .name("§1")
                .make()
        );

        virtualAnvil.setItem(6, ItemBuilder.of(Material.SKULL_ITEM)
                .durability(3)
                .skullUrl("http://textures.minecraft.net/texture/682ad1b9cb4dd21259c0d75aa315ff389c3cef752be3949338164bac84a96e")
                .name("§1")
                .make()
        );

        virtualAnvil.setItem(7, AnvilConstants.INVALID_EMPTY);

        player.openInventory(virtualAnvil);

    }

}
