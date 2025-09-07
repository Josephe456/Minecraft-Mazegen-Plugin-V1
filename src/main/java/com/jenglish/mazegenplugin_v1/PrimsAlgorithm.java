package com.jenglish.mazegenplugin_v1;

import java.util.ArrayList;
import java.util.Random;

public class PrimsAlgorithm {
    //Variables for each maze level
    public int width;
    public int length;
    public Random rand;
    public int[] startLocation;

    //More niche variables
    ArrayList<PotentialRoom> potentialRooms;
    ArrayList<int[]>generatedRooms;
    int roomIDCounter;
    boolean generated;
    int[] newEntrance;

    public Room[][] primsGenerateLevel(int[] LocationVal, int widthVal, int lengthVal)
    {
        //Arraylist of PotentialRooms to store rooms that can be generated
        potentialRooms = new ArrayList<>();
        //Arraylist of int[] to store the coordinates of generated rooms
        generatedRooms = new ArrayList<>();
        //Variables for the maze
        width = widthVal;
        length = lengthVal;
        rand = new Random();
        startLocation = LocationVal;
        //newEntrance = LocationVal;
        roomIDCounter = 0;
        generated = false;

        //Array of rooms to store the maze
        Room[][] mazeArray = new Room[width][length];

        int startingX = startLocation[0]; //The randomly generated X coordinate for the starting room
        int startingY = startLocation[1]; //The randomly generated Y coordinate for the starting room

        //Rooms generated must have the properties Room(Location, Shape, ID)
        mazeArray[startingX][startingY] = new Room(startLocation, 0, roomIDCounter);
        roomIDCounter++;

        //Adds the coordinates of the generated room to a list of int[], to ensure to duplicate rooms are generated.
        generatedRooms.add(startLocation);

        //CHECKING THE SURROUNDING ROOMS
        //Checks that the surrounding coordinates are within the bounds of the grid and adds them to the potential rooms list
        if (startingX - 1 >= 0) {
            potentialRooms.add(new PotentialRoom(new int[] {startingX - 1, startingY}, startLocation));
        }
        if (startingX + 1 < width) {
            potentialRooms.add(new PotentialRoom(new int[] {startingX + 1, startingY}, startLocation));
        }
        if (startingY - 1 >= 0) {
            potentialRooms.add(new PotentialRoom(new int[] {startingX, startingY - 1}, startLocation));
        }
        if (startingY + 1 < length) {
            potentialRooms.add(new PotentialRoom(new int[] {startingX, startingY + 1}, startLocation));
        }

        //GENERATING MAZE
        while (!generated) {
            while (!potentialRooms.isEmpty()) {
                //Selects random position from potential rooms list
                int listPosition = rand.nextInt(potentialRooms.size());

                //Calculates what the next rooms initial shape will be
                //North door = 8
                //East door = 4
                //South door = 2
                //West door = 1
                int newRoomShapeVal = 0;
                int fromRoomShapeVal = 0;

                //Find the change in either the x or y value between the two rooms
                int xValChange = potentialRooms.get(listPosition).location[0] - potentialRooms.get(listPosition).fromLocation[0];
                int yValChange = potentialRooms.get(listPosition).location[1] - potentialRooms.get(listPosition).fromLocation[1];

                //Moved North
                if (yValChange == 1){
                    newRoomShapeVal = 2;
                    fromRoomShapeVal = 8;
                }
                //Moved East
                if (xValChange == 1){
                    newRoomShapeVal = 1;
                    fromRoomShapeVal = 4;
                }
                //Moved South
                if (yValChange == -1){
                    newRoomShapeVal = 8;
                    fromRoomShapeVal = 2;
                }
                //Moved West
                if (xValChange == -1){
                    newRoomShapeVal = 4;
                    fromRoomShapeVal = 1;
                }

                //GENERATE NEW ROOM
                mazeArray[potentialRooms.get(listPosition).location[0]][potentialRooms.get(listPosition).location[1]]
                        = new Room(potentialRooms.get(listPosition).location, newRoomShapeVal, roomIDCounter);
                roomIDCounter++;
                //Adds it to generatedRooms list
                generatedRooms.add(potentialRooms.get(listPosition).location);

                //ALTERING PREVIOUS ROOM
                //Alters the fromRoom to update its doors by adding the value of the new door to its existing shape value
                mazeArray[potentialRooms.get(listPosition).fromLocation[0]][potentialRooms.get(listPosition).fromLocation[1]].roomShape += fromRoomShapeVal;

                //CHECKING SURROUNDING ROOMS
                //Adds neighbouring empty rooms to the potentialRooms list
                int X = potentialRooms.get(listPosition).location[0];
                int Y = potentialRooms.get(listPosition).location[1];
                if (roomChecker(generatedRooms, potentialRooms, width, length, X - 1, Y)){
                    potentialRooms.add(new PotentialRoom(new int[] {X - 1, Y}, potentialRooms.get(listPosition).location));
                }
                if (roomChecker(generatedRooms, potentialRooms, width, length, X + 1, Y)){
                    potentialRooms.add(new PotentialRoom(new int[] {X + 1, Y}, potentialRooms.get(listPosition).location));
                }
                if (roomChecker(generatedRooms, potentialRooms, width, length, X, Y - 1)){
                    potentialRooms.add(new PotentialRoom(new int[] {X, Y - 1}, potentialRooms.get(listPosition).location));
                }
                if (roomChecker(generatedRooms, potentialRooms, width, length, X, Y + 1)){
                    potentialRooms.add(new PotentialRoom(new int[] {X, Y + 1}, potentialRooms.get(listPosition).location));
                }

                //Removes the room from the potentialRooms list
                potentialRooms.remove(listPosition);

                //EXIT CONDITION
                //If all rooms have been generated, exit the loop
                if (potentialRooms.isEmpty()){
                    //Gets the coordinates of the last room in generatedRooms to make it the exit
                    //TODO
                    generated = true;
                }
            }
        }
        return mazeArray;
    }

    public boolean roomChecker(ArrayList<int[]> generatedRooms, ArrayList<PotentialRoom> potentialRooms, int width, int length, int X, int Y){
        //Checks that the room is within the bounds of the grid
        if (X >= 0 && X < width && Y >= 0 && Y < length){
            //Checks that the room has not already been generated
            for (int i = 0; i < generatedRooms.size(); i++){
                if (generatedRooms.get(i)[0] == X && generatedRooms.get(i)[1] == Y){
                    return false;
                }
            }
            //Checks that the room is not already in the potentialRooms list
            for (int i = 0; i < potentialRooms.size(); i++){
                if (potentialRooms.get(i).location[0] == X && potentialRooms.get(i).location[1] == Y){
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
