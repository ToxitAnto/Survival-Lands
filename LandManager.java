package me.ckanto.survivallands.managers;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class BypassManager {

    private final Set<UUID> bypassPlayers = new HashSet<>();

    public void toggle(UUID uuid) {
        if (bypassPlayers.contains(uuid)) {
            bypassPlayers.remove(uuid);
        } else {
            bypassPlayers.add(uuid);
        }
    }

    public boolean isBypassing(UUID uuid) {
        return bypassPlayers.contains(uuid);
    }

    public void remove(UUID uuid) {
        bypassPlayers.remove(uuid);
    }
}
