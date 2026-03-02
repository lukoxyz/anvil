package com.github.lukoxyz.customanvil.inventory.listener;

import com.github.lukoxyz.customanvil.AnvilConstants;
import com.github.lukoxyz.customanvil.util.ItemBuilder;
import com.github.lukoxyz.customanvil.util.LuckPermsAPI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.Plugin;

import java.util.Objects;

public class AnvilInventoryListener implements Listener {

    private final Plugin plugin;

    public AnvilInventoryListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    protected void onClick(InventoryClickEvent event) {

        if (!event.getInventory().getTitle().equalsIgnoreCase("Juntar Encantamentos"))
            return;

        if (event.getAction() == InventoryAction.CLONE_STACK || event.getAction() == InventoryAction.COLLECT_TO_CURSOR) {
            event.setCancelled(true);
            return;
        }

        Player player = (Player) event.getWhoClicked();

        Bukkit.getScheduler().runTaskLater(plugin, player::updateInventory, 1L);

        if (event.getClickedInventory() instanceof PlayerInventory && event.getClick().isShiftClick()) {

            ItemStack first = event.getInventory().getItem(1),
                    second = event.getInventory().getItem(3);

            if (first == null && second != null)
                first = event.getCurrentItem();

            if (second == null && first != null)
                second = event.getCurrentItem();

            event.getInventory().setItem(7, merge(player, first, second));

            Bukkit.getScheduler().runTaskLater(plugin, player::updateInventory, 1L);

            return;

        }

        switch (event.getSlot()) {

            case 1: case 3:

                if (event.getCursor() == null && event.getCurrentItem() != null && event.getCurrentItem().getType() != Material.AIR) {
                    event.getInventory().setItem(7, AnvilConstants.INVALID_ITEM_TYPE);
                    return;
                }

                ItemStack first = event.getInventory().getItem(1),
                        second = event.getInventory().getItem(3);

                if (event.getAction() == InventoryAction.HOTBAR_SWAP) {
                    first = event.getSlot() == 1 ? player.getInventory().getItem(event.getHotbarButton()) : event.getInventory().getItem(1);
                    second = event.getSlot() == 3 ? player.getInventory().getItem(event.getHotbarButton()) : event.getInventory().getItem(3);
                }

                else if (event.getCursor() != null) {
                    first = event.getSlot() == 1 ? event.getCursor() : event.getInventory().getItem(1);
                    second = event.getSlot() == 3 ? event.getCursor() : event.getInventory().getItem(3);
                }

                event.getInventory().setItem(7, merge(player, first, second));

                break;

            case 7:

                if (event.getClickedInventory() instanceof PlayerInventory)
                    return;

                event.setCancelled(true);

                if (event.getCurrentItem().getType() == Material.BARRIER)
                    return;

                event.getInventory().setItem(1, null);
                event.getInventory().setItem(3, null);

                event.setCursor(event.getCurrentItem().clone());
                event.setCurrentItem(AnvilConstants.INVALID_EMPTY);

                player.playSound(player.getLocation(), Sound.ANVIL_USE, 1f, 1f);

                break;

            default:
                if (!(event.getClickedInventory() instanceof PlayerInventory))
                    event.setCancelled(true);
                break;

        }

    }

    protected ItemStack merge(Player player, ItemStack first, ItemStack second) {

        if (Objects.isNull(first) || Objects.isNull(second))
            return AnvilConstants.INVALID_EMPTY;

        if (!AnvilConstants.ALLOWED_TOOLS.contains(first.getType()) || !AnvilConstants.ALLOWED_TOOLS.contains(second.getType()))
            return AnvilConstants.INVALID_EMPTY;

        if (first.getType() != second.getType())
            return AnvilConstants.INVALID_ITEM_TYPE;

        ItemBuilder result = ItemBuilder.of(first, false);

        if (second.getItemMeta().hasDisplayName() && !first.getItemMeta().hasDisplayName())
            result.name(second.getItemMeta().getDisplayName());

        if (second.getItemMeta().hasLore() && !first.getItemMeta().hasLore())
            result.lore(second.getItemMeta().getLore());

        if (plugin.getConfig().getBoolean("functions.forge-message")) {

            String prefix = LuckPermsAPI.getInstance().getPrefix(player);
            if (prefix == null) prefix = ""; // evita crash

            result.loreFilter(string -> string.endsWith("§9§0"));
            String finalPrefix = prefix;
            result.lore(false,
                    plugin.getConfig().getStringList("messages.forged")
                            .stream()
                            .map(string -> string.replaceAll("&", "§").replaceAll("%player%", player.getName()).replaceAll("%prefix%", finalPrefix) + "§9§0")
                            .toArray(String[]::new)
            );
        }

        second.getEnchantments().forEach((enchantment, enchantmentLevel) -> {

            int firstLevel = first.getEnchantmentLevel(enchantment);

            int newLevel;

            if (!first.containsEnchantment(enchantment)) {
                newLevel = enchantmentLevel;
            } else {
                if (firstLevel == enchantmentLevel) {
                    newLevel = firstLevel + 1;
                } else {
                    newLevel = Math.max(firstLevel, enchantmentLevel);
                }
            }

            int max = plugin.getConfig().getInt("enchantments." + enchantment.getName() + ".max-level", newLevel);

            newLevel = Math.min(newLevel, max);

            result.enchantment(enchantment, newLevel);

        });


        return result.make();

    }

}
