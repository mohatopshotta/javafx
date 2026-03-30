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

public class InscriptionController {

    @FXML
    private TextField Confirmation;

    @FXML
    private TextField Email;

    @FXML
    private Label InscriptionController;

    @FXML
    private TextField Nom;

    @FXML
    private PasswordField Password;

    @FXML
    private TextField Prenom;


    @FXML
    void inscrire(ActionEvent event) {

        String nom = Nom.getText();
        String prenom = Prenom.getText();
        String email = Email.getText();
        String password = Password.getText();
        String confirmation = Confirmation.getText();

        if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirmation.isEmpty()) {
            InscriptionController.setText("Tous les champs sont obligatoires !");
            return;
        }


        if (!password.equals(confirmation)) {
            InscriptionController.setText("Les mots de passe ne correspondent pas !");
            return;
        }

        if (!email.contains("@")) {
            InscriptionController.setText("Email invalide !");
            return;
        }

        System.out.println("Utilisateur inscrit : " + nom + " " + prenom);

        InscriptionController.setText("Inscription réussie !");

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/appli/accueil/login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    @FXML
    void retour(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/appli/accueil/login.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    }



