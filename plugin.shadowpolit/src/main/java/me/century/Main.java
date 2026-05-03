package me.century;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    private static Main instance;
    private CenturyManager manager;

    @Override
    public void onEnable() {
        instance = this;

        manager = new CenturyManager();

        getServer().getPluginManager().registerEvents(new ResourceListener(manager), this);
        getServer().getPluginManager().registerEvents(new CraftListener(manager), this);

        getCommand("century").setExecutor(new CenturyCommand(manager));
    }

    public static Main getInstance() {
        return instance;
    }
}