package me.spectral8420.keepInventoryOnJoin.command;

import me.spectral8420.keepInventoryOnJoin.KeepInventoryOnJoin;
import me.spectral8420.keepInventoryOnJoin.misc.Lang;
import me.spectral8420.keepInventoryOnJoin.misc.Storage;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class SetTimeCommand extends CustomCommand{
    @Override
    public String getName() {
        return "kiojsettime";
    }

    @Override
    public List<CustomCommandArgumentType> arguments() {
        return Arrays.asList(CustomCommandArgumentType.PLAYER, CustomCommandArgumentType.TIME);
    }

    @Override
    public void onCommand(KeepInventoryOnJoin plugin, CommandSender sender, String[] args) {
        if(args.length < 2) {
            sender.sendMessage(Lang.getMessage("setTimeNoArguments", true));
            return;
        }

        Player player = plugin.getServer().getPlayer(args[0]);

        try {
            long time = Long.parseLong(args[1]);

            if(player == null) {
                sender.sendMessage(Lang.getMessage("noPlayer", true));
                return;
            }

            HashMap<UUID, Long> countdowns = Storage.getInventoryCountdowns();

            if(countdowns.containsKey(player.getUniqueId())) {
                countdowns.replace(player.getUniqueId(), time);
            }

            else {
                countdowns.put(player.getUniqueId(), time);
            }

            sender.sendMessage(Lang.getMessage("resetMessage", true).replace("{0}", player.getName()));
        }

        catch (NumberFormatException e) {
            sender.sendMessage(Lang.getMessage("setTimeBadArguments", true));
        }
    }
}
