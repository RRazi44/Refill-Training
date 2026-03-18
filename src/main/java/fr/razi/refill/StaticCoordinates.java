package fr.razi.refill;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class StaticCoordinates {
    public static double x;
    public static double y;
    public static double z;

    private static final String PATH = "spawn.";

    public static void loadCoordinates(JavaPlugin plugin) {
        FileConfiguration config = plugin.getConfig();
        x = config.getDouble(PATH + "x");
        y = config.getDouble(PATH + "y");
        z = config.getDouble(PATH + "z");
    }

    public static void saveCoordinates(double x, double y, double z, JavaPlugin plugin){
        plugin.getConfig().set(PATH + "x", x);
        plugin.getConfig().set(PATH + "y", y);
        plugin.getConfig().set(PATH + "z", z);
        loadCoordinates(plugin);
    }

}
