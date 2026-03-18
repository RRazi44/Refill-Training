package fr.razi.refill.commands;

import fr.razi.refill.StaticCoordinates;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;


public class CommandSetSpawn implements CommandExecutor {

    private final JavaPlugin plugin;

    public CommandSetSpawn(JavaPlugin plugin){
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if(sender instanceof Player){
            Player player = (Player) sender;
            Location location = player.getLocation();
            if(args.length == 0){
                StaticCoordinates.saveCoordinates(location.getX(), location.getY(), location.getZ(), plugin);
            }else{
                player.sendMessage("§cThis commande take 0 or three arguments.");
                return false;
            }
        }
        return false;
    }

}
