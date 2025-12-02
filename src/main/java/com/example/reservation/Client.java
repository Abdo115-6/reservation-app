package com.example.reservation;
public class Client extends Persone {
    private String telephone;

    public Client(String nom, String prenom, String telephone) {
        super(nom, prenom);
        this.telephone = telephone;
    }

    @Override
    public void afficher() {
        System.out.println("Client: " + nom + " " + prenom + " Tel: " + telephone);
    }

    public String getTelephone() {
        return telephone;
    }
}

//public class Client extends Persone{
//    private String cin;
//
//
//
//    public Client(String nom, String prenom, String gmail, String role, String password, int tel,String cin) {
//        super(nom, prenom, gmail, role, password, tel);
//        this.cin=cin;
//    }
//}
