package com.github.lukoxyz.customanvil.util;

import lombok.Getter;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

import java.util.concurrent.TimeUnit;

public class LuckPermsAPI implements Listener {

    private static LuckPermsAPI instance;

    @Getter
    private final LuckPerms luckPerms = Bukkit.getServicesManager().getRegistration(LuckPerms.class).getProvider();

    public static LuckPermsAPI getInstance() {

        if (instance == null) instance = new LuckPermsAPI();

        return instance;

    }

    public String getColor(Player player) {

        String prefix = getPrefix(player);

        return prefix.isEmpty() ? "§7" : prefix.substring(0, 2);

    }

    public String getColor(String player) {

        String prefix = getPrefix(player);

        return prefix.isEmpty() ? "§7" : prefix.substring(0, 2);

    }

    public String getPrefix(Player player) {
        return getPrefix(player.getName());
    }

    public String getPrefix(String username) {

        String prefix = null;

        try {

            User user = luckPerms.getUserManager().getUser(username);

            if (user != null) return user.getCachedData().getMetaData().getPrefix();

            prefix = luckPerms.getUserManager().loadUser(luckPerms.getUserManager().lookupUniqueId(username).get()).get(5L, TimeUnit.MILLISECONDS).getCachedData().getMetaData().getPrefix();

        }

        catch (Exception ignored) {}

        return prefix == null ? "§7" : prefix;

    }
}
