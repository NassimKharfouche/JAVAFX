package appli.accueil;

import appli.StartApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.Utilisateur;
import repository.UtilisateurRepository;

import java.io.IOException;

public class InscriptionController {

    @FXML
    private TextField email;

    @FXML
    private PasswordField mdp;

    @FXML
    private PasswordField mdpconfirmation;

    @FXML
    private TextField nom;

    @FXML
    private TextField prenom;
    @FXML
    private Label labbelerreur;

    @FXML
    void inscription(ActionEvent event) {

        String emailInscription = email.getText();
        String mdpInscription = mdp.getText();
        String nomInscription = nom.getText();
        String prenomInscription = prenom.getText();
        String passwordInscription = mdpconfirmation.getText();
        System.out.println("Email: " + emailInscription);
        System.out.println("Mdp: " + mdpInscription);
        System.out.println("Nom: " + nomInscription);
        System.out.println("Prenom: " + prenomInscription);
        if(emailInscription.isEmpty() || mdpInscription.isEmpty()) {
                labbelerreur.setText("Veuillez remplir tous les champs");
        } else if(emailInscription.equals("nassim@hotmail.fr")){
            labbelerreur.setText("Vous avez déja utilisé cette email");
        } else if (passwordInscription.isEmpty()) {
            labbelerreur.setText("Veuillez confirmer le mot de passe");
        } else {
            labbelerreur.setText("Vous êtes connecté");
            UtilisateurRepository  repository = new UtilisateurRepository();
            Utilisateur utilisateur = new Utilisateur(nom.getText(),prenom.getText(),email.getText(),mdp.getText(),"user");
            repository.ajouterUtilisateur(utilisateur);
        }

    }


    @FXML
    void retour(ActionEvent event) throws IOException {
        StartApplication.changeScene("accueil/Login");

    }

}
