package appli.accueil;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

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
        String email = this.email.getText();






    }

    @FXML
    void retour(ActionEvent event) {

    }

}
