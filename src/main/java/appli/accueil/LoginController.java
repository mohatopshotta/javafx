package appli.accueil;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private Label LoginController;
    @FXML
    private TextField Email;
    @FXML
    private PasswordField Password;

    @FXML
    void connexion(ActionEvent event) throws Exception {
        if (Email.getText().equals("m.khelifi@lprs.fr") && Password.getText().equals("1234")) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/appli/accueil/loginview.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        } else {
            LoginController.setText("Login Failed");
        }



    }

    @FXML

    void inscription(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/appli/accueil/inscriptionview.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    @FXML
    void mdpoublie(ActionEvent event) {

    }


}
