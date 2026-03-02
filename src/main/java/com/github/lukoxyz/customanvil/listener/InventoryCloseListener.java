package com.github.lukoxyz.customanvil.listener;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class InventoryCloseListener implements Listener {

    @EventHandler
    protected void handle(@NotNull InventoryCloseEvent event) {

        if (!event.getInventory().getTitle().equalsIgnoreCase("Juntar Encantamentos"))
            return;

        ItemStack first = event.getInventory().getItem(1),
                second = event.getInventory().getItem(3);

        if (first != null && first.getType() != Material.AIR)
            event.getPlayer().getInventory().addItem(first);

        if (second != null && second.getType() != Material.AIR)
            event.getPlayer().getInventory().addItem(second);

    }

}
