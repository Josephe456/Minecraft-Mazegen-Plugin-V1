package com.jenglish.mazegenplugin_v1;

public class PotentialRoom {
    //Location of room
    public int[] location;
    //Location the room has come from, for the exits
    public int[] fromLocation;

    //Generates a PotentialRoom object with specific location and fromLocation values
    public PotentialRoom(int[] locationValue, int[] fromLocationValue) {
        location = locationValue;
        fromLocation = fromLocationValue;
    }
}
