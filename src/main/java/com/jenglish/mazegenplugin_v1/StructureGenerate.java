package com.jenglish.mazegenplugin_v1;

import org.bukkit.*;
import org.bukkit.block.structure.Mirror;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.entity.Player;


import org.bukkit.structure.Structure;
import org.bukkit.structure.StructureManager;
import org.bukkit.plugin.java.JavaPlugin;


import org.bukkit.block.structure.StructureRotation;


import java.util.Random;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;


public class StructureGenerate implements Listener {
    //Constructor
    private final JavaPlugin plugin;
    public StructureGenerate(JavaPlugin plugin){
        this.plugin = plugin;
    }

    //TESTING PURPOSES
    @EventHandler
    //Place a structure when a block is placed
    public void onBlockPlace(BlockPlaceEvent event) {
        Player player = event.getPlayer();
        player.sendMessage("Boom");
        player.sendMessage(plugin.getDataFolder().getAbsolutePath());

        //Check if block places was an Emerald block
        if (event.getBlock().getType() == Material.EMERALD_BLOCK) {
            placeStructure(event.getBlock().getLocation(), "NONE", "test.nbt");
        }
    }

    //Places a structure at a location, with a certain rotation, using a filename given ("test.nbt")
    public void placeStructure(Location location,String rotation, String fileName){
        //Finds the folder that the nbt file is in
        File dataFolder = plugin.getDataFolder();
        File structureFilePath = new File(dataFolder, fileName);

        //Ensures that the rotation is valid.
        if (rotation != "NONE" && rotation != "CLOCKWISE_90" && rotation != "CLOCKWISE_180" && rotation != "COUNTERCLOCKWISE_90") {
            rotation = "NONE";
        }
        //Creates new structure manager
        StructureManager structureManager = Bukkit.getStructureManager();

        //Tries to find the file based on the path provided
        try(FileInputStream fis = new FileInputStream(structureFilePath)){
            //Creates a new structure
            Structure structure = structureManager.loadStructure(fis);
            //Places the structure
            structure.place(location, true, StructureRotation.valueOf(rotation), Mirror.NONE, 0, 1.0f, new Random());
        }
        catch(IOException e) {
            e.printStackTrace();
        }

    }
}