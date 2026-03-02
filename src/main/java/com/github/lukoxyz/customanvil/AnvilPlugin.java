package com.github.lukoxyz.customanvil;

import com.github.lukoxyz.customanvil.command.AnvilCommand;
import com.github.lukoxyz.customanvil.inventory.listener.AnvilInventoryListener;
import com.github.lukoxyz.customanvil.listener.InventoryCloseListener;
import com.github.lukoxyz.customanvil.listener.PlayerInteractListener;
import com.github.lukoxyz.customanvil.util.CommandRegister;
import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class AnvilPlugin extends JavaPlugin {

    @Override
    public void onEnable() {

        saveDefaultConfig();

        CommandRegister.register(new AnvilCommand());

        if (getConfig().getBoolean("functions.open-on-anvil-click"))
            Bukkit.getPluginManager().registerEvents(new PlayerInteractListener(), this);

        Bukkit.getPluginManager().registerEvents(new AnvilInventoryListener(this), this);
        Bukkit.getPluginManager().registerEvents(new InventoryCloseListener(), this);

    }

    @Override
    public void onDisable() {
        HandlerList.unregisterAll(this);
        Bukkit.getScheduler().cancelTasks(this);
    }
}
