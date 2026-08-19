package me.spectral8420.keepInventoryOnJoin.command;

import me.spectral8420.keepInventoryOnJoin.KeepInventoryOnJoin;
import me.spectral8420.keepInventoryOnJoin.helper.TimeHelper;
import me.spectral8420.keepInventoryOnJoin.misc.Lang;
import me.spectral8420.keepInventoryOnJoin.misc.Storage;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.time.Duration;
import java.util.List;

public class QueryCommand extends CustomCommand{
    @Override
    public String getName() {
        return "kiojquery";
    }

    @Override
    public List<CustomCommandArgumentType> arguments() {
        return List.of(CustomCommandArgumentType.PLAYER);
    }

    @Override
    public void onCommand(KeepInventoryOnJoin plugin, CommandSender sender, String[] args) {
        if(args.length < 1) {
            sender.sendMessage(Lang.getMessage("queryNoArguments", true));
            return;
        }

        Player player = plugin.getServer().getPlayer(args[0]);

        if(player == null) {
            sender.sendMessage(Lang.getMessage("noPlayer", true));
            return;
        }

        long gracePeriod = Storage.getInventoryCountdown(player.getUniqueId());
        String formattedTime = TimeHelper.formatTime(gracePeriod);

        sender.sendMessage(
                Lang.getMessage("queryMessage", true)
                        .replace("{0}", player.getName()).replace("{1}", formattedTime)
        );
    }
}
