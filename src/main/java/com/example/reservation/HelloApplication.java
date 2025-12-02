package com.example.reservation;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Login Page");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {

        DataStore.loadRooms();

        DataStore.saveRooms();
        launch();
//        DatabaseConnection.connect();
        DatabaseSetup.initialize();
        Persone p = new Client("Ahmed", "Ali", "0666-777777"); // Upcasting

        if (p instanceof Client) {
            Client c = (Client) p; // Downcasting
            System.out.println("Telephone: " + c.getTelephone());
        }
        Paiement taxe = m -> m * 1.20; // Lambda
        double total = taxe.calculer(100);
        System.out.println("Montant final = " + total);

        new ReservationThread().start();
        Room firstFree = DataStore.rooms
                .stream()
                .filter(r -> !r.isBooked())
                .findFirst()
                .orElse(null);

        System.out.println("First free room: " + firstFree.getName());


//        // 👤 Create some people
//        Client client = new Client("Ali", "Bennani", "ali@gmail.com", "Client", "pass123", 600123456, "AB123456");
//        Proprietaire proprietaire = new Proprietaire("Sara", "El Fassi", "sara@gmail.com", "Propriétaire", "sara2025", 601987654, 123456789, "Villa Casablanca");
//        Admin admin = new Admin("Omar", "Tahiri", "omar@admin.com", "Admin", "rootadmin", 600112233);
//
//        // 💬 Display info
//        System.out.println(client);
//        System.out.println(proprietaire);
//        System.out.println(admin);
//        Persone p1 = new Proprietaire("Sara", "El Fassi", "sara@gmail.com", "Propriétaire", "sara2025", 601987654, 123456789, "Villa Casablanca");
//        System.out.println(p1);
//
//
//        Persone p2 = p1;
//
//
//        if (p2 instanceof Proprietaire) {
//            Proprietaire prop = (Proprietaire) p2;
//            System.out.println("RIB of Proprietaire: " + prop.getRIB());
//            System.out.println("Possession: " + prop.getPossesion());
//        }
//
//        // Wrong downcasting example (safe check with instanceof)
//        if (p2 instanceof Client) {
//            Client c = (Client) p2; // won't execute because p2 is not a Client
//        } else {
//            System.out.println("p2 is NOT a Client, cannot cast!");
//        }
    }

    }
