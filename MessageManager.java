package me.ckanto.survivallands.utils;

import me.ckanto.survivallands.SurvivalLands;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MessageManager {

    private final SurvivalLands plugin;

    public MessageManager(SurvivalLands plugin) {
        this.plugin = plugin;
    }

    public String get(String path) {
        String prefix = color(plugin.getConfig().getString("messages.prefix", "&8[&6Lands&8] "));
        String msg = plugin.getConfig().getString("messages." + path, "&cMessaggio non trovato: " + path);
        return color(prefix + msg);
    }

    public String getRaw(String path) {
        return color(plugin.getConfig().getString("messages." + path, "&cMessaggio non trovato: " + path));
    }

    public String get(String path, String... replacements) {
        String message = get(path);
        for (int i = 0; i < replacements.length - 1; i += 2) {
            message = message.replace(replacements[i], replacements[i + 1]);
        }
        return message;
    }

    public void send(CommandSender sender, String path) {
        sender.sendMessage(get(path));
    }

    public void send(CommandSender sender, String path, String... replacements) {
        sender.sendMessage(get(path, replacements));
    }

    public void sendRaw(Player player, String message) {
        player.sendMessage(color(message));
    }

    public static String color(String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }

    public static String strip(String text) {
        return ChatColor.stripColor(color(text));
    }
}
