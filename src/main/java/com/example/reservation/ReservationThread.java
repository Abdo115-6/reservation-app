package com.example.reservation;

public class ReservationThread extends Thread {

    @Override
    public void run() {
        try {
            System.out.println("Processing booking…");
            Thread.sleep(2000);
            System.out.println("Booking finished!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
