package com.jenglish.mazegenplugin_v1;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.Location;

public class StructureCommand implements CommandExecutor {
    //Constructor creates a new instance of the Main class
    private final Main plugin;
    public StructureCommand(Main plugin) {
        this.plugin = plugin;
    }

    //
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        //Finds if player is the sender
        if(!(sender instanceof Player)) {
            sender.sendMessage("You must be a player to use this command");
            return true;
        }
        Player player = (Player) sender;


        //Checks if the command is "placeStructure"
        if (cmd.getName().equalsIgnoreCase("placestructure")) {
            if (args.length != 5) {
                player.sendMessage("Usage: /placeStructure <x> <y> <z> <rotation> <filename.nbt>");
            }
            else {
                try {
                    Location location = new Location(player.getWorld(), Double.parseDouble(args[0]), Double.parseDouble(args[1]), Double.parseDouble(args[2])); //Creates a new location based on the x, y, and z coordinates
                    String rotation = args[3]; //Sets the rotation to the 4th argument
                    //Wrap the fileName in quotes if it contains spaces
                    String fileName = args[4];


                    //Calls the triggerStructurePlacement method in the Main class
                    plugin.triggerStructurePlacement(location, rotation, fileName);
                    //Sends a message to the player
                    player.sendMessage("Structure placed");
                    //provide feedback to the console
                    plugin.getLogger().info("Structure placed at " + location.toString() + " with rotation " + rotation + " and file " + fileName);
                    return true;
                }
                catch (IllegalArgumentException e) {
                    player.sendMessage("Invalid arguments. Usage: /placeStructure <x> <y> <z> <rotation> <filename.nbt>");
                    //write the error to the console
                    plugin.getLogger().severe("Invalid arguments for /placeStructure command");
                }
            }
        }

        //Checks if the command is "generateMaze"
        if (cmd.getName().equalsIgnoreCase("generatemaze")) {
            if (args.length != 6) {
                player.sendMessage("Usage: /generatemaze <x> <y> <z> <width> <length> <height>");
            }
            else {
                try {
                    Location location = new Location(player.getWorld(), Double.parseDouble(args[0]), Double.parseDouble(args[1]), Double.parseDouble(args[2])); //Creates a new location based on the x, y, and z coordinates
                    int width = Integer.parseInt(args[3]); //Sets the width to the 4th argument
                    int length = Integer.parseInt(args[4]); //Sets the length to the 5th argument
                    int height = Integer.parseInt(args[5]); //Sets the height to the 6th argument

                    //Calls the generateMaze method in the Main class
                    plugin.generateMaze(location, width, length, height);
                    //Sends a message to the player
                    player.sendMessage("Maze generated :)");
                    
                    return true;
                } catch (IllegalArgumentException e) {
                    player.sendMessage("Invalid arguments. Usage: /generatemaze <x> <y> <z> <width> <length> <height>");
                    //write the error to the console
                    plugin.getLogger().severe("Invalid arguments for /generatemaze command");
                }
            }
        }



        return true;
    }

}

