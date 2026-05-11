package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import database.Database;
import model.Utilisateur;
import java.sql.*;
import static database.Database.getConnexion;

public class UtilisateurRepository {

    private Connection connexion;

    public UtilisateurRepository() {
        this.connexion=getConnexion();
    }


    public void ajouterUtilisateur(Utilisateur utilisateur) {
        String sql = "INSERT INTO utilisateurs (nom, prenom, email, mdp, role) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setString(1, utilisateur.getNom());
            stmt.setString(2, utilisateur.getPrenom());
            stmt.setString(3, utilisateur.getEmail());
            stmt.setString(4, utilisateur.getMdp());
            stmt.setString(5, utilisateur.getRole());
            stmt.executeUpdate();
            System.out.println("Utilisateur ajouté avec succès !");
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout de l'utilisateur : " + e.getMessage());
        }
    }


    public Utilisateur getUtilisateurParEmail(Utilisateur utilisateur, String email) {
        String sql = "SELECT * FROM utilisateurs WHERE email = " + email;
        if (utilisateur.getEmail().equals(email)) {
            return utilisateur;
        } else {
            System.out.println("L'email n'existe pas !");

        }
        return null;
    }


    public ArrayList<Utilisateur> getTousLesUtilisateurs() {
        String sql = "SELECT * FROM utilisateurs";
        ArrayList<Utilisateur> utilisateurs = new ArrayList<>();
       try {
           PreparedStatement stmt = connexion.prepareStatement(sql);
           ResultSet rs = stmt.executeQuery();
           while (rs.next()) {
               Utilisateur utilisateur = new Utilisateur(
                       rs.getInt("id"),
                       rs.getString("nom"),
                       rs.getString("prenom"),
                       rs.getString("email"),
                       rs.getString("mdp"),
                       rs.getString("role")
               );
               utilisateurs.add(utilisateur);
           }
           System.out.println("Utilisateur ajouté avec succès ! ");
           for (Utilisateur utilisateur : utilisateurs) {
               System.out.println(utilisateur);
           }
       } catch (SQLException e) {
           System.out.println("Erreur lors de l'ajout de l'utilisateur : " + e.getMessage());
       }
        return null;
    }

    public void supprimerUtilisateurParEmail(String email) throws SQLException {
        String sql = "DELETE FROM utilisateurs WHERE email = " + email;
        PreparedStatement stmt = connexion.prepareStatement(sql);
        if(email != null) {
           stmt.executeUpdate(sql);
        }else {
            throw new SQLException("L'email n'existe pas !");
        }
    }

    public void modifierUtilisateur(Utilisateur utilisateur) {
        String sql = "UPDATE utilisateurs SET nom = ?, prenom = ?, mdp = ?, role = ? , email = ? WHERE email " + utilisateur.getEmail();
        try {
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setString(1, utilisateur.getNom());
            stmt.setString(2, utilisateur.getPrenom());
            stmt.setString(3, utilisateur.getEmail());
            stmt.setString(4, utilisateur.getMdp());
            stmt.setString(5, utilisateur.getRole());
            stmt.executeUpdate();
            System.out.println("Utilisateur modifié avec succes !");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification de l'utilisateur : " + e.getMessage());
        }

    }
}









