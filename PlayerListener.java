package me.ckanto.survivallands.listeners;

import me.ckanto.survivallands.SurvivalLands;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {

    private final SurvivalLands plugin;

    public PlayerListener(SurvivalLands plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        plugin.getBypassManager().remove(event.getPlayer().getUniqueId());
        plugin.getFlyManager().remove(event.getPlayer().getUniqueId());
    }
}
