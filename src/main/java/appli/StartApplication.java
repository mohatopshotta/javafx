package appli;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StartApplication extends Application {

    private static Stage mainStage;

    @Override
    public void start(Stage stage) {
        try {
            mainStage = stage;

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/appli/accueil/loginview.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root, 400, 400);

            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void changeScene(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(StartApplication.class.getResource(fxmlFile));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            mainStage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}