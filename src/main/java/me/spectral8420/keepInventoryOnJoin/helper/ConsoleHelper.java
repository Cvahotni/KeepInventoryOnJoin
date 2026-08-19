package me.spectral8420.keepInventoryOnJoin.helper;

import org.bukkit.Bukkit;
import org.bukkit.command.ConsoleCommandSender;

public class ConsoleHelper {
    private static final String prefix = "[KeepInventoryOnJoin] ";

    public static void sendMessage(String message) {
        ConsoleCommandSender console = Bukkit.getConsoleSender();
        console.sendMessage(prefix + message);
    }
}