package com.example.reservation;

import java.time.LocalDate;

import java.time.LocalDate;

public class Booking {
    private int id;
    private Client client;
    private Room room;
    private LocalDate startDate, endDate;

    public Booking(int id, Client client, Room room, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.client = client;
        this.room = room;
        this.startDate = startDate;
        this.endDate = endDate;
    }
}
