package com.jenglish.mazegenplugin_v1;

public class Room {
    //Room class to store information about each room
    //Location of room
    public int[] location;
    //Room shape corresponding to exits of room, converted from binary
    public int roomShape;
    //Numerical ID for each room
    public int roomID;

    public Room(int[] locationValue, int shapeValue, int roomIDValue) {
        location = locationValue;
        roomShape = shapeValue;
        roomID = roomIDValue;
    }
}
