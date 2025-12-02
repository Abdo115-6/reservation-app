package com.example.reservation;

public class Room {
    private int id;
    private String name;
    private boolean booked;

    public Room(int id, String name, boolean booked) {
        this.id = id;
        this.name = name;
        this.booked = booked;
    }

    public boolean isBooked() { return booked; }
    public String getName() { return name; }
}
