package com.example.reservation;

import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.util.*;

public class DataStore {
    public static List<Room> rooms = new ArrayList<>();
    public static List<Client> clients = new ArrayList<>();

    static {
        rooms.add(new Room(1, "Chambre 1", false));
        rooms.add(new Room(2, "Chambre 2", true));
        rooms.add(new Room(3, "Suite VIP", false));
    }

    // --- FILE WRITING (OUTPUT) ---
    public static void saveRooms() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("rooms.txt"))) {
            for (Room r : rooms) {
                writer.write(r.getName() + ";" + r.isBooked());
                writer.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- FILE READING (INPUT) ---
    public static void loadRooms() {
        try (BufferedReader reader = new BufferedReader(new FileReader("rooms.txt"))) {
            String line;
            rooms.clear();
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                rooms.add(new Room(rooms.size(), data[0], Boolean.parseBoolean(data[1])));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
