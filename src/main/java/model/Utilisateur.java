package model;

public class Utilisateur {


    private String nom;
    private String prenom;
    private String email;
    private String mdp;
    private String role;
    private int id;


    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getMdp() {
        return mdp;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public Utilisateur(int id, String  nom, String prenom, String mdp, String email, String role) {
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
        this.mdp = mdp;
        this.email = email;
        this.id = id;
    }


    public Utilisateur(String nom, String prenom, String email, String mdp, String role) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.mdp = mdp;
        this.role = role;
    }


    public Utilisateur(String email, String mdp) {
        this.email = email;
        this.mdp = mdp;
    }

    @Override
    public String toString() {
        return "Utilsateur{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", mdp='" + mdp + '\'' +
                ", role ='" + role + '\'' +
                ", id='" + id + '\'' +
                '}';
    }
}


