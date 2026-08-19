package me.spectral8420.keepInventoryOnJoin.command;

import me.spectral8420.keepInventoryOnJoin.KeepInventoryOnJoin;
import org.bukkit.command.CommandSender;

import java.util.List;

public abstract class CustomCommand {
    public abstract String getName();
    public abstract List<CustomCommandArgumentType> arguments();
    public abstract void onCommand(KeepInventoryOnJoin plugin, CommandSender sender, String[] args);
}