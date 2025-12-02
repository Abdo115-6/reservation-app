package com.example.reservation;

import java.time.LocalDateTime;

@FunctionalInterface
public interface Paiement {
    double calculer(double montant);
}

//public class paiements {
//    private int id;
//    private double prix;
//    private LocalDateTime date;
//    private TypePaiement type;
//
//    public paiements(int id, double prix, LocalDateTime date, TypePaiement type) {
//        this.id = id;
//        this.prix = prix;
//        this.date = date;
//        this.type = type;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public double getPrix() {
//        return prix;
//    }
//
//    public void setPrix(double prix) {
//        this.prix = prix;
//    }
//
//    public LocalDateTime getDate() {
//        return date;
//    }
//
//    public void setDate(LocalDateTime date) {
//        this.date = date;
//    }
//
//    public TypePaiement getType() {
//        return type;
//    }
//
//    public void setType(TypePaiement type) {
//        this.type = type;
//    }
//
//    public enum TypePaiement {
//        CHEQUE("Chèque"),
//        ESPECES("Espèces"),
//        VIREMENT("Virement");
//
//        private final String label;
//
//        TypePaiement(String label) {
//            this.label = label;
//        }
//
//        public String getLabel() {
//            return label;
//        }
//
//        @Override
//        public String toString() {
//            return label; // affichage lisible dans ComboBox ou TableView
//        }
//    }
//}
//
