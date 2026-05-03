package me.century;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class ResourceListener implements Listener {

    private CenturyManager manager;

    public ResourceListener(CenturyManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        Player p = e.getPlayer();

        String town = TownyHook.getTown(p);
        if (town == null) return;

        Material mat = e.getBlock().getType();

        if (mat == Material.STONE) manager.addResource(town, 1);
        if (mat == Material.IRON_ORE) manager.addResource(town, 3);
        if (mat == Material.DIAMOND_ORE) manager.addResource(town, 10);
    }
}