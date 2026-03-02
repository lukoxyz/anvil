package com.github.lukoxyz.customanvil.command;

import com.github.lukoxyz.customanvil.inventory.AnvilInventory;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;

public class AnvilCommand extends Command {

    public AnvilCommand() {
        super("anvil");
        setAliases(Arrays.asList("bigorna"));
    }

    @Override
    public boolean execute(CommandSender commandSender, String s, String[] strings) {

        AnvilInventory.init((Player) commandSender);

        return false;

    }
}
