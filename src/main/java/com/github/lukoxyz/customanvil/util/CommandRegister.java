package com.github.lukoxyz.customanvil.util;

import com.google.common.collect.Lists;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class CommandRegister {

    public static void register(Command customCommand) {

        try {

            Object craftServer = Bukkit.getServer();
            Field commandMapField = craftServer.getClass().getDeclaredField("commandMap");

            commandMapField.setAccessible(true);

            Object commandMap = commandMapField.get(craftServer);

            Field knownCommandsField = commandMap.getClass().getDeclaredField("knownCommands");

            knownCommandsField.setAccessible(true);

            Map<String, Command> knownCommands = (Map<String, Command>) knownCommandsField.get(commandMap);

            Method getCommandsMethod = commandMap.getClass().getMethod("getCommands");

            Collection<Command> registeredCommandsRaw = (Collection<Command>) getCommandsMethod.invoke(commandMap);
            List<Command> registeredCommands = Lists.newArrayList(registeredCommandsRaw);

            for (Command command : Lists.newArrayList(registeredCommands)) {

                if (!command.getName().equalsIgnoreCase(customCommand.getName())) continue;

                Method unregisterMethod = command.getClass().getMethod("unregister", commandMap.getClass());
                unregisterMethod.invoke(command, commandMap);

                knownCommands.remove(command.getName());
                command.getAliases().forEach(knownCommands::remove);

            }

            Method registerMethod = commandMap.getClass().getMethod("register", String.class, Command.class);
            registerMethod.invoke(commandMap, customCommand.getName(), customCommand);

        }

        catch (Exception exception) { exception.printStackTrace(); }

    }

}
