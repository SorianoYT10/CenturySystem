package me.century;

import java.util.HashMap;

public class CenturyManager {

    private HashMap<String, Integer> townCentury = new HashMap<>();
    private HashMap<String, Integer> resources = new HashMap<>();

    public int getCentury(String town) {
        return townCentury.getOrDefault(town, 1);
    }

    public void setCentury(String town, int level) {
        townCentury.put(town, level);
    }

    public void addResource(String town, int amount) {
        int current = resources.getOrDefault(town, 0) + amount;
        resources.put(town, current);

        checkUpgrade(town);
    }

    private void checkUpgrade(String town) {
        int res = resources.getOrDefault(town, 0);
        int century = getCentury(town);

        if (century == 1 && res >= 500) setCentury(town, 2);
        if (century == 2 && res >= 1500) setCentury(town, 3);
        if (century == 3 && res >= 3000) setCentury(town, 4);
        if (century == 4 && res >= 6000) setCentury(town, 5);
        if (century == 5 && res >= 10000) setCentury(town, 6);
    }
}