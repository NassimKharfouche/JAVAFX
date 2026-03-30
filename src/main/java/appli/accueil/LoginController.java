package appli.accueil;

import appli.StartApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField ajoutEmail;

    @FXML
    private PasswordField ajoutMDP;

    @FXML
    private Label labelerreur;

    @FXML
    void connexion(ActionEvent event) {

        String email = ajoutEmail.getText();
        String mdp = ajoutMDP.getText();
        System.out.println("email" + email);
        System.out.println("mot de passe : " + mdp);
        if(email.isEmpty() || mdp.isEmpty()){
            labelerreur.setText("Tous les champs sont obligatoires !");
        } else if (email.equals("nassim@hotmail.fr") && mdp.equals("nassim")) {
            labelerreur.setText("Vous êtes connecté !");
        }else {
            labelerreur.setText(" Les informations ne sont pas bonnes");
        }
    }

    @FXML
    void inscription(ActionEvent event) throws IOException {
        StartApplication.changeScene("accueil/Inscription.fxml");

    }
    @FXML
    void mdpOublie(ActionEvent event) {


    }

}
