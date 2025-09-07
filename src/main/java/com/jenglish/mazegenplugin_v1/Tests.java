package com.jenglish.mazegenplugin_v1;

import java.util.ArrayList;

public class Tests {
    public static void main(String[] args) {
        Tests tests = new Tests();
        tests.TestMaze(10,10,1);
    }

    public void TestMaze(int width, int length, int levels) {
        MazeLevels mazeLevels = new MazeLevels();
        mazeLevels.generateMazeLevels(width, length, 1);


        //Arraylist of strings to store the shapes of the rooms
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
                //Output each row to java console
                System.out.println(row);
            }
        }
    }
}
