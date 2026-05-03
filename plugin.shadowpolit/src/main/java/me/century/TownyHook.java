package me.century;

import com.palmergames.bukkit.towny.TownyAPI;
import org.bukkit.entity.Player;

public class TownyHook {

    public static String getTown(Player p) {
        try {
            return TownyAPI.getInstance().getResident(p).getTown().getName();
        } catch (Exception e) {
            return null;
        }
    }
}