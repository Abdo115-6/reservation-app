package com.example.reservation;
public class Proprietaire extends Persone {
    private String entreprise;

    public Proprietaire(String nom, String prenom, String entreprise) {
        super(nom, prenom);
        this.entreprise = entreprise;
    }

    @Override
    public void afficher() {
        System.out.println("Proprietaire: " + nom + " " + prenom + " Entreprise: " + entreprise);
    }
}

//public class Proprietaire extends Persone{
//private int RIB;
//private String possesion;
//    public Proprietaire(String nom, String prenom, String gmail, String role, String password, int tel,int RIB,String possesion) {
//        super(nom, prenom, gmail, role, password, tel);
//        this.RIB=RIB;
//        this.possesion=possesion;
//    }
//
//    public int getRIB() {
//        return RIB;
//    }
//
//    public void setRIB(int RIB) {
//        this.RIB = RIB;
//    }
//
//    public String getPossesion() {
//        return possesion;
//    }
//
//    public void setPossesion(String possesion) {
//        this.possesion = possesion;
//    }
//}
