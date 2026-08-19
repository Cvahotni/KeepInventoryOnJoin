package me.spectral8420.keepInventoryOnJoin.command;

import me.spectral8420.keepInventoryOnJoin.KeepInventoryOnJoin;
import me.spectral8420.keepInventoryOnJoin.helper.ConsoleHelper;
import me.spectral8420.keepInventoryOnJoin.misc.Lang;
import me.spectral8420.keepInventoryOnJoin.misc.Settings;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;

import java.util.List;

public class ToggleCommand extends CustomCommand{
    @Override
    public String getName() {
        return "kiojtoggle";
    }

    @Override
    public List<CustomCommandArgumentType> arguments() {
        return List.of();
    }

    @Override
    public void onCommand(KeepInventoryOnJoin plugin, CommandSender sender, String[] args) {
        Settings.setStatus(!Settings.status());

        if(Settings.status()) {
            sender.sendMessage(Lang.getMessage("toggleOnMessage", true));
            ConsoleHelper.sendMessage(ChatColor.GREEN + "Notice: Grace period was toggled on for all players");
        }

        else {
            sender.sendMessage(Lang.getMessage("toggleOffMessage", true));
            ConsoleHelper.sendMessage(ChatColor.GREEN + "Notice: Grace period was toggled off for all players");
        }
    }
}
