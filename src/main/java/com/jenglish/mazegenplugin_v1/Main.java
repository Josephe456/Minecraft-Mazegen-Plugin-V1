package com.jenglish.mazegenplugin_v1;

import org.bukkit.block.Structure;
import org.bukkit.command.CommandExecutor;
import org.bukkit.event.Listener;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.HashMap;

public final class Main extends JavaPlugin implements Listener, CommandExecutor {
    private StructureGenerate structureGenerate;

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new JoinListener(),this);

        //Create an instance of StructureGenerate and register the event listener.
        structureGenerate = new StructureGenerate(this);
        getServer().getPluginManager().registerEvents(new StructureGenerate(this), this);

        //Register commands
        if (this.getCommand("placestructure") != null) {
            this.getCommand("placestructure").setExecutor(new StructureCommand(this));
        } else {
            getLogger().severe("Failed to register command: placestructure");
        }
        if (this.getCommand("generatemaze") != null) {
            this.getCommand("generatemaze").setExecutor(new StructureCommand(this));
        } else {
            getLogger().severe("Failed to register command: generatemaze");
        }

    }

    //Method to trigger structure placement using location, rotation, and filename.
    public void triggerStructurePlacement(Location location, String rotation, String fileName){
        try{
            structureGenerate.placeStructure(location, rotation, fileName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Generate a maze at location with width x length number of rooms and levels number of levels
    public void generateMaze(Location location, int width, int length, int levels) {
        MazeLevels mazeLevels = new MazeLevels(); //Create a new instance of MazeLevels
        mazeLevels.generateMazeLevels(width, length, 1);

        //Place each room in the maze at the location
        for (int i = 0; i < levels; i++) {
            Room[][] mazeArray = mazeLevels.levels.get(i);
            //j = South/North, k = East/West
            for (int j = 0; j < width; j++) {
                for (int k = 0; k < length; k++) {
                    int z = j;
                    int x = k;
                    Room room = mazeArray[x][(length - 1) - z];

                    //Finds coordinates to place room by multiplying room coordinates by 5 and adding it to the location coordinates
                    Location roomLocation = new Location(location.getWorld(), location.getX() + x * 5, location.getY(), location.getZ() - z * 5);

                    //Finds the filename of the room based on the room shape converted to binary to denote all exit directions
                    String fileName = "room" + Integer.toBinaryString(room.roomShape) + ".nbt";
                    structureGenerate.placeStructure(roomLocation, "NONE", fileName);
                }
            }
        }

        //Creates dictionary of room shapes
        ArrayList<String> roomShapes = new ArrayList<>();
        roomShapes.add(0, "   ");
        roomShapes.add(1, " _|");
        roomShapes.add(2, "|‾|");
        roomShapes.add(3, " ‾|");
        roomShapes.add(4, "|_ ");
        roomShapes.add(5, " _ ");
        roomShapes.add(6, "|‾ ");
        roomShapes.add(7, " ‾ ");
        roomShapes.add(8, "|_|");
        roomShapes.add(9, " _|");
        roomShapes.add(10, "| |");
        roomShapes.add(11, "  |");
        roomShapes.add(12, "|_ ");
        roomShapes.add(13, " _ ");
        roomShapes.add(14, "|  ");
        roomShapes.add(15, "   ");

        //Arraylist of strings to store the shapes of the rooms
        ArrayList<String> roomShapes2 = new ArrayList<>();
        roomShapes2.add(0, "╳");
        roomShapes2.add(1, "╡");
        roomShapes2.add(2, "╥");
        roomShapes2.add(3, "╗");
        roomShapes2.add(4, "╞");
        roomShapes2.add(5, "═");
        roomShapes2.add(6, "╔");
        roomShapes2.add(7, "╦");
        roomShapes2.add(8, "╩");
        roomShapes2.add(9, "╝");
        roomShapes2.add(10, "║");
        roomShapes2.add(11, "╣");
        roomShapes2.add(12, "╚");
        roomShapes2.add(13, "╩");
        roomShapes2.add(14, "╠");
        roomShapes2.add(15, "╬");

        //Generate a text output of the maze using "_", "‾" and "|" characters'
        for (int i = 0; i < levels; i++) {
            Room[][] mazeArray = mazeLevels.levels.get(i);
            for (int j = 0; j < width; j++) {
                String row = "";
                for (int k = 0; k < length; k++) {
                    int z = j;
                    int x = k;
                    Room room = mazeArray[x][(length - 1) - z];
                    row += roomShapes2.get(room.roomShape);
                }
                getLogger().info(row);
            }
        }
    }

}
