package com.example.reservation;

public class Immo {
    private  int id;
    private String localisation ;
    private  type bienimmo;
    private int nbrchambre;
    public enum type {
        VILLA("Villa"),
        APPARTEMENT("Appartement"),
        AUTRE("Autre");

        private final String label;

        type(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }

        @Override
        public String toString() {
            return label; // nice display name in ComboBox or TableView
        }
    }


    public Immo(int id, String localisation,type bienimmo,int nbrchambre) {
        this.id = id;
        this.localisation = localisation;
        this.bienimmo=bienimmo;
        this.nbrchambre=nbrchambre;
    }

    public int getNbrchambre() {
        return nbrchambre;
    }

    public void setNbrchambre(int nbrchambre) {
        this.nbrchambre = nbrchambre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public type getBienimmo() {
        return bienimmo;
    }

    public void setBienimmo(type bienimmo) {
        this.bienimmo = bienimmo;
    }
}
