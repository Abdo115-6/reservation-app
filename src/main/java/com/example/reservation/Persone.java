package com.example.reservation;
public class Persone {
    protected String nom;
    protected String prenom;

    public Persone(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public Persone(String nom, String prenom, String gmail, String role, String password) {
    }

    public Persone(int id, int tel, String nom, String prenom, String gmail, String password, String password1) {
    }

    public void afficher() {
        System.out.println("Person: " + nom + " " + prenom);
    }
}

//
//public class Persone {
//    private String nom,prenom,gmail,role,password,id;
//    private  int tel;
//
//
//    public Persone(String nom, String prenom, String gmail, String role, String password, int tel,String id) {
//        this.nom = nom;
//        this.prenom = prenom;
//        this.gmail = gmail;
//        this.role = role;
//        this.password = password;
//        this.tel = tel;
//        this.id=id;    }
//
//    public Persone(int id, String username, String password) {
//    }
//
//    public Persone(int id, int tel, String nom, String prenom, String gmail, String password, String password1) {
//        this.nom = nom;
//        this.prenom = prenom;
//        this.gmail = gmail;
//        this.password = password;
//        this.tel = tel;
//
//    }
//
//    public String getInt() {
//        return id;
//    }
//
//    public void setId(String id) {
//        this.id = id;
//    }
//
//    public String getNom() {
//        return nom;
//    }
//
//    public String getPrenom() {
//        return prenom;
//    }
//
//    public String getGmail() {
//        return gmail;
//    }
//
//    public String getRole() {
//        return role;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public int getTel() {
//        return tel;
//    }
//
//    public void setNom(String nom) {
//        this.nom = nom;
//    }
//
//    public void setPrenom(String prenom) {
//        this.prenom = prenom;
//    }
//
//    public void setGmail(String gmail) {
//        this.gmail = gmail;
//    }
//
//    public void setRole(String role) {
//        this.role = role;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public void setTel(int tel) {
//        this.tel = tel;
//    }
//}
