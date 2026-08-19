package me.spectral8420.keepInventoryOnJoin.command;

import me.spectral8420.keepInventoryOnJoin.KeepInventoryOnJoin;
import me.spectral8420.keepInventoryOnJoin.helper.TimeHelper;
import me.spectral8420.keepInventoryOnJoin.misc.Lang;
import me.spectral8420.keepInventoryOnJoin.misc.Settings;
import me.spectral8420.keepInventoryOnJoin.misc.Storage;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class ResetCommand extends CustomCommand{
    @Override
    public String getName() {
        return "kiojreset";
    }

    @Override
    public List<CustomCommandArgumentType> arguments() {
        return List.of(CustomCommandArgumentType.PLAYER);
    }

    @Override
    public void onCommand(KeepInventoryOnJoin plugin, CommandSender sender, String[] args) {
        if(args.length < 1) {
            sender.sendMessage(Lang.getMessage("resetNoArguments", true));
            return;
        }

        Player player = plugin.getServer().getPlayer(args[0]);

        if(player == null) {
            sender.sendMessage(Lang.getMessage("noPlayer", true));
            return;
        }

        HashMap<UUID, Long> countdowns = Storage.getInventoryCountdowns();

        if(countdowns.containsKey(player.getUniqueId())) {
            countdowns.replace(player.getUniqueId(), Settings.getInventoryCountdownInSeconds());
        }

        else {
            countdowns.put(player.getUniqueId(), Settings.getInventoryCountdownInSeconds());
        }

        String formattedTime = TimeHelper.formatTime(Settings.getInventoryCountdownInSeconds());

        player.sendMessage(
                Lang.getMessage("keepInventoryNotifyMessage", true).replace("{0}", formattedTime)
        );

        if(Settings.getFirstJoinSound() != null) {
            player.playSound(player, Settings.getFirstJoinSound(), 1.0F, 1.0F);
        }

        sender.sendMessage(Lang.getMessage("resetMessage", true).replace("{0}", player.getName()));
    }
}
