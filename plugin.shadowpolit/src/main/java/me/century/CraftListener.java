package me.century;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.inventory.CraftItemEvent;

public class CraftListener implements Listener {

    private CenturyManager manager;

    public CraftListener(CenturyManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onCraft(CraftItemEvent e) {
        Player p = (Player) e.getWhoClicked();

        String town = TownyHook.getTown(p);
        if (town == null) return;

        int century = manager.getCentury(town);
        Material mat = e.getRecipe().getResult().getType();

        if (isBlocked(mat, century)) {
            p.sendMessage("§cНедоступно в вашем веке!");
            e.setCancelled(true);
        }
    }

    private boolean isBlocked(Material m, int c) {

        if (c == 1)
            return m.toString().contains("IRON") || m.toString().contains("DIAMOND");

        if (c == 2)
            return m.toString().contains("DIAMOND");

        if (c == 5)
            return m.toString().contains("NETHERITE");

        return false;
    }
}