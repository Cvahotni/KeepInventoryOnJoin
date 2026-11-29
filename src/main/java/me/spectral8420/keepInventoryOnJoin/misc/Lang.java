package me.spectral8420.keepInventoryOnJoin.misc;

import me.spectral8420.keepInventoryOnJoin.config.CustomConfig;
import me.spectral8420.keepInventoryOnJoin.config.CustomConfigManager;
import me.spectral8420.keepInventoryOnJoin.helper.ConsoleHelper;
import org.bukkit.ChatColor;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Lang {
    private static final HashMap<String, String> messages = new HashMap<>();

    public static void getData() {
        CustomConfig langConfig = CustomConfigManager.getConfig("lang");

        List<String> messages = Arrays.asList(
                "prefix",
                "keepInventoryMessage",
                "keepInventoryNotifyMessage",
                "keepInventoryExpiredMessage",
                "noPlayer",
                "toggleOffMessage",
                "toggleOnMessage",
                "resetMessage",
                "setTimeNoArguments",
                "setTimeBadArguments",
                "setTimeMessage",
                "queryNoArguments",
                "queryMessage"
        );

        for(String message : messages) {
            addMessage(message, langConfig);
        }
    }

    public static void addMessage(String key, CustomConfig langConfig) {
        try {
            messages.put(key, langConfig.getString(key));
        }

        catch (Exception e) {
            ConsoleHelper.sendMessage(ChatColor.RED + "Failed to load message from lang file due to an exception: " + e);
        }
    }

    public static String getMessage(String key, boolean includePrefix) {
        if(!messages.containsKey(key)) {
            return key;
        }

        String message = messages.get(key);

        if(message == null) {
            return key;
        }

        String prefix = messages.get("prefix");

        if(prefix == null) {
            return key;
        }

        return includePrefix ? prefix + message : message;
    }
}
