package appli.accueil;

import appli.StartApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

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
    void inscription(ActionEvent event) {



    }

    @FXML
    void retour(ActionEvent event) throws IOException {
        StartApplication.changeScene("accueil/Login");

    }

}
