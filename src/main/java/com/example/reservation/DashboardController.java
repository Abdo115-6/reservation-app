package com.example.reservation;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.time.LocalDate;

public class DashboardController {

    public void initialize() {
        // Test Streams
        DataStore.rooms.stream().forEach(r -> System.out.println(r.getName()));
    }

    public void simulateThread() {
        new ReservationThread().start();
    }
}

//
//public class DashboardController {
//    @FXML
//    private ComboBox<Room> roomCombo;
//
//    @FXML
//    private TextField customerField;
//
//    @FXML
//    private DatePicker startDate;
//
//    @FXML
//    private DatePicker endDate;
//
//    @FXML
//    private TableView<Booking> bookingTable;
//
//    public void createBooking() {
//        Room selectedRoom = roomCombo.getSelectionModel().getSelectedItem();
//        String customer = customerField.getText();
//        LocalDate start = startDate.getValue();
//        LocalDate end = endDate.getValue();
//
//        Booking b = new Booking(
//                DataStore.bookings.size() + 1,
//                customer,
//                selectedRoom,
//                start,
//                end
//        );
//
//        DataStore.bookings.add(b);
//        selectedRoom.setBooked(true);
//
//        loadBookingTable();
//    }
//
//    private void loadBookingTable() {
//    }
//
//}
