package me.spectral8420.keepInventoryOnJoin.helper;

import java.time.Duration;

public class TimeHelper {
    public static String formatTime(long seconds) {
        return Duration.ofSeconds(seconds).toString().substring(2)
                .replaceAll("(\\d[HMS])(?!$)", "$1 ")
                .toLowerCase();
    }
}
