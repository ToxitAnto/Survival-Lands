package me.ckanto.survivallands;

import me.ckanto.survivallands.commands.LandAdminCommand;
import me.ckanto.survivallands.commands.LandCommand;
import me.ckanto.survivallands.listeners.PlayerListener;
import me.ckanto.survivallands.listeners.ProtectionListener;
import me.ckanto.survivallands.managers.BypassManager;
import me.ckanto.survivallands.managers.FlyManager;
import me.ckanto.survivallands.managers.LandManager;
import me.ckanto.survivallands.utils.MessageManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class SurvivalLands extends JavaPlugin {

    private LandManager landManager;
    private BypassManager bypassManager;
    private FlyManager flyManager;
    private MessageManager messageManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        landManager = new LandManager(this);
        bypassManager = new BypassManager();
        flyManager = new FlyManager();
        messageManager = new MessageManager(this);

        registerCommands();
        registerListeners();

        getLogger().info("SurvivalLands abilitato con successo.");
    }

    @Override
    public void onDisable() {
        if (landManager != null) {
            landManager.saveData();
        }
        getLogger().info("SurvivalLands disabilitato. Dati salvati.");
    }

    private void registerCommands() {
        LandCommand landCommand = new LandCommand(this);
        getCommand("land").setExecutor(landCommand);
        getCommand("land").setTabCompleter(landCommand);

        LandAdminCommand landAdminCommand = new LandAdminCommand(this);
        getCommand("landadmin").setExecutor(landAdminCommand);
        getCommand("landadmin").setTabCompleter(landAdminCommand);
    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(new ProtectionListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
    }

    public LandManager getLandManager() {
        return landManager;
    }

    public BypassManager getBypassManager() {
        return bypassManager;
    }

    public FlyManager getFlyManager() {
        return flyManager;
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }
}
