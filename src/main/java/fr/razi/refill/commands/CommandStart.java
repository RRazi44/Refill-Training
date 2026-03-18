package fr.razi.refill.commands;

import fr.razi.refill.StaticCoordinates;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandStart implements CommandExecutor {

    private final JavaPlugin plugin;

    public CommandStart(JavaPlugin plugin){
        this.plugin = plugin;
    }


    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if(sender instanceof Player){
            Player player = (Player) sender;
            Location location = new Location(player.getWorld(), StaticCoordinates.x, StaticCoordinates.y, StaticCoordinates.z);
        }

        return false;
    }

}
