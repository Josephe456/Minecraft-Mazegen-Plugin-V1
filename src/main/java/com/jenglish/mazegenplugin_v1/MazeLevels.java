package com.jenglish.mazegenplugin_v1;

import java.util.Random;
import java.util.ArrayList;

public class MazeLevels extends PrimsAlgorithm {
    //Arraylist of Levels to store mazes
    ArrayList<Room[][]> levels;
    int level;
    //Variables for each level
    public int width;
    public int length;
    public Random rand;
    public int[] startLocation;

    //Method that generates many maze levels and stores them in a levels arraylist
    public ArrayList<Room[][]> generateMazeLevels (int mazeWidth, int mazeLength, int height) {
        width = mazeWidth;
        length = mazeLength;
        rand = new Random();
        levels = new ArrayList<Room[][]>();

        startLocation = new int[] {rand.nextInt(width-1), rand.nextInt(length-1)};

        //Runs Prims algorithm for each level
        for (int i = 0; i < height; i++){
            Room[][] mazeArray = primsGenerateLevel(startLocation, width, length);
            levels.add(mazeArray);
        }

        return levels;
    }

    //Runs Prims algorithm to generate a maze


}
