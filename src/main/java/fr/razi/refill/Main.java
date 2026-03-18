package fr.razi.refill;

import fr.razi.refill.commands.CommandSetSpawn;
import fr.razi.refill.commands.CommandStart;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Plugin refill enabled.");
        registerCommands();
        StaticCoordinates.loadCoordinates(this);
    }

    private void registerCommands(){
        getCommand("startrefill").setExecutor(new CommandStart(this));
        getCommand("setspawn").setExecutor(new CommandSetSpawn(this));
    }

}
