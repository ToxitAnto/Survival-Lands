package me.ckanto.survivallands.utils;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class ChunkBorderUtil {

    public static void showBorder(Player player, Chunk chunk, Particle particle) {
        World world = chunk.getWorld();
        int baseX = chunk.getX() * 16;
        int baseZ = chunk.getZ() * 16;
        double y = player.getLocation().getY() + 1.0;

        for (int i = 0; i <= 16; i++) {
            spawnParticle(player, world, particle, baseX + i, y, baseZ);
            spawnParticle(player, world, particle, baseX + i, y, baseZ + 16);
            spawnParticle(player, world, particle, baseX, y, baseZ + i);
            spawnParticle(player, world, particle, baseX + 16, y, baseZ + i);
        }
    }

    private static void spawnParticle(Player player, World world, Particle particle, double x, double y, double z) {
        player.spawnParticle(particle, new Location(world, x, y, z), 1, 0, 0, 0, 0);
    }

    public static String[][] generateMiniMap(Player player, Chunk center, me.ckanto.survivallands.managers.LandManager landManager) {
        int radius = 4;
        int size = radius * 2 + 1;
        String[][] map = new String[size][size];

        for (int dz = -radius; dz <= radius; dz++) {
            for (int dx = -radius; dx <= radius; dx++) {
                Chunk c = center.getWorld().getChunkAt(center.getX() + dx, center.getZ() + dz);
                me.ckanto.survivallands.models.Land land = landManager.getLandByChunk(c);

                if (land == null) {
                    map[dz + radius][dx + radius] = "&8□";
                } else if (land.getOwner().equals(player.getUniqueId())) {
                    if (dx == 0 && dz == 0) {
                        map[dz + radius][dx + radius] = "&b⬛";
                    } else {
                        map[dz + radius][dx + radius] = "&b■";
                    }
                } else if (land.isTrusted(player.getUniqueId())) {
                    map[dz + radius][dx + radius] = "&e■";
                } else {
                    map[dz + radius][dx + radius] = "&a■";
                }
            }
        }
        return map;
    }
}
