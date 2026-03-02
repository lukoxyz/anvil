package com.github.lukoxyz.customanvil.listener;

import com.github.lukoxyz.customanvil.inventory.AnvilInventory;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class PlayerInteractListener implements Listener {

    @EventHandler
    protected void onInteract(PlayerInteractEvent event) {

        if (event.getAction() != Action.RIGHT_CLICK_BLOCK || !event.hasBlock() || event.getClickedBlock().getType() != Material.ANVIL)
            return;

        event.setCancelled(true);
        AnvilInventory.init(event.getPlayer());

    }

}
