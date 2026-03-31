package me.ckanto.survivallands.managers;

import me.ckanto.survivallands.SurvivalLands;
import me.ckanto.survivallands.models.Land;
import org.bukkit.Chunk;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class LandManager {

    private final SurvivalLands plugin;
    private final Map<UUID, Land> lands;
    private final Map<String, UUID> chunkOwners;

    private File dataFile;
    private FileConfiguration dataConfig;

    public LandManager(SurvivalLands plugin) {
        this.plugin = plugin;
        this.lands = new HashMap<>();
        this.chunkOwners = new HashMap<>();
        loadData();
    }

    public static String toKey(Chunk chunk) {
        return chunk.getWorld().getName() + ":" + chunk.getX() + ":" + chunk.getZ();
    }

    public Land getLand(UUID ownerUUID) {
        return lands.get(ownerUUID);
    }

    public Land getLandByChunk(Chunk chunk) {
        UUID ownerUUID = chunkOwners.get(toKey(chunk));
        if (ownerUUID == null) return null;
        return lands.get(ownerUUID);
    }

    public boolean isChunkClaimed(Chunk chunk) {
        return chunkOwners.containsKey(toKey(chunk));
    }

    public boolean isOwner(UUID uuid, Chunk chunk) {
        Land land = getLandByChunk(chunk);
        return land != null && land.getOwner().equals(uuid);
    }

    public boolean hasTrustOrOwner(UUID uuid, Chunk chunk) {
        Land land = getLandByChunk(chunk);
        if (land == null) return true;
        return land.getOwner().equals(uuid) || land.isTrusted(uuid);
    }

    public int getMaxClaims() {
        return plugin.getConfig().getInt("settings.max-claims-per-player", 10);
    }

    public boolean createLand(UUID ownerUUID, String name) {
        if (lands.containsKey(ownerUUID)) return false;
        Land land = new Land(ownerUUID, name);
        lands.put(ownerUUID, land);
        return true;
    }

    public boolean claimChunk(UUID ownerUUID, Chunk chunk) {
        String key = toKey(chunk);
        if (chunkOwners.containsKey(key)) return false;

        Land land = lands.computeIfAbsent(ownerUUID, uuid -> new Land(uuid, "Land di " + plugin.getServer().getOfflinePlayer(uuid).getName()));

        if (!plugin.getServer().getPlayer(ownerUUID).hasPermission("survivallands.land.unlimited")) {
            if (land.getChunkCount() >= getMaxClaims()) return false;
        }

        land.addChunk(key);
        chunkOwners.put(key, ownerUUID);
        saveData();
        return true;
    }

    public boolean unclaimChunk(UUID ownerUUID, Chunk chunk) {
        String key = toKey(chunk);
        UUID chunkOwner = chunkOwners.get(key);
        if (chunkOwner == null || !chunkOwner.equals(ownerUUID)) return false;

        Land land = lands.get(ownerUUID);
        if (land == null) return false;

        land.removeChunk(key);
        chunkOwners.remove(key);

        if (land.getChunkCount() == 0) {
            lands.remove(ownerUUID);
        }

        saveData();
        return true;
    }

    public boolean deleteLand(UUID ownerUUID) {
        Land land = lands.get(ownerUUID);
        if (land == null) return false;

        for (String key : land.getClaimedChunks()) {
            chunkOwners.remove(key);
        }

        lands.remove(ownerUUID);
        saveData();
        return true;
    }

    public Map<UUID, Land> getAllLands() {
        return Collections.unmodifiableMap(lands);
    }

    private void loadData() {
        dataFile = new File(plugin.getDataFolder(), "lands.yml");
        if (!dataFile.exists()) {
            plugin.getDataFolder().mkdirs();
            try {
                dataFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        dataConfig = YamlConfiguration.loadConfiguration(dataFile);

        if (!dataConfig.contains("lands")) return;

        for (String uuidStr : dataConfig.getConfigurationSection("lands").getKeys(false)) {
            UUID ownerUUID = UUID.fromString(uuidStr);
            String path = "lands." + uuidStr;

            String name = dataConfig.getString(path + ".name", "Land");
            Land land = new Land(ownerUUID, name);

            land.setPvpEnabled(dataConfig.getBoolean(path + ".pvp", false));
            land.setFlyEnabled(dataConfig.getBoolean(path + ".fly", true));

            for (String chunkKey : dataConfig.getStringList(path + ".chunks")) {
                land.addChunk(chunkKey);
                chunkOwners.put(chunkKey, ownerUUID);
            }

            for (String uuidTrusted : dataConfig.getStringList(path + ".trusted")) {
                land.trustPlayer(UUID.fromString(uuidTrusted));
            }

            for (String uuidBanned : dataConfig.getStringList(path + ".banned")) {
                land.banPlayer(UUID.fromString(uuidBanned));
            }

            if (dataConfig.contains(path + ".spawn")) {
                String world = dataConfig.getString(path + ".spawn.world");
                double x = dataConfig.getDouble(path + ".spawn.x");
                double y = dataConfig.getDouble(path + ".spawn.y");
                double z = dataConfig.getDouble(path + ".spawn.z");
                float yaw = (float) dataConfig.getDouble(path + ".spawn.yaw");
                float pitch = (float) dataConfig.getDouble(path + ".spawn.pitch");

                if (plugin.getServer().getWorld(world) != null) {
                    land.setSpawn(new org.bukkit.Location(plugin.getServer().getWorld(world), x, y, z, yaw, pitch));
                }
            }

            lands.put(ownerUUID, land);
        }
    }

    public void saveData() {
        if (dataConfig == null || dataFile == null) return;

        dataConfig.set("lands", null);

        for (Map.Entry<UUID, Land> entry : lands.entrySet()) {
            String uuidStr = entry.getKey().toString();
            Land land = entry.getValue();
            String path = "lands." + uuidStr;

            dataConfig.set(path + ".name", land.getName());
            dataConfig.set(path + ".pvp", land.isPvpEnabled());
            dataConfig.set(path + ".fly", land.isFlyEnabled());
            dataConfig.set(path + ".chunks", new ArrayList<>(land.getClaimedChunks()));

            List<String> trusted = new ArrayList<>();
            for (UUID u : land.getTrustedPlayers()) trusted.add(u.toString());
            dataConfig.set(path + ".trusted", trusted);

            List<String> banned = new ArrayList<>();
            for (UUID u : land.getBannedPlayers()) banned.add(u.toString());
            dataConfig.set(path + ".banned", banned);

            if (land.hasSpawn()) {
                org.bukkit.Location sp = land.getSpawn();
                dataConfig.set(path + ".spawn.world", sp.getWorld().getName());
                dataConfig.set(path + ".spawn.x", sp.getX());
                dataConfig.set(path + ".spawn.y", sp.getY());
                dataConfig.set(path + ".spawn.z", sp.getZ());
                dataConfig.set(path + ".spawn.yaw", sp.getYaw());
                dataConfig.set(path + ".spawn.pitch", sp.getPitch());
            }
        }

        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
