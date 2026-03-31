package me.ckanto.survivallands.managers;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class FlyManager {

    private final Set<UUID> landFlyPlayers = new HashSet<>();

    public void enableFly(org.bukkit.entity.Player player) {
        if (!player.getAllowFlight()) {
            player.setAllowFlight(true);
            landFlyPlayers.add(player.getUniqueId());
        }
    }

    public void disableFly(org.bukkit.entity.Player player) {
        if (landFlyPlayers.contains(player.getUniqueId())) {
            player.setAllowFlight(false);
            player.setFlying(false);
            landFlyPlayers.remove(player.getUniqueId());
        }
    }

    public boolean isFlyingByLand(UUID uuid) {
        return landFlyPlayers.contains(uuid);
    }

    public void remove(UUID uuid) {
        landFlyPlayers.remove(uuid);
    }
}
