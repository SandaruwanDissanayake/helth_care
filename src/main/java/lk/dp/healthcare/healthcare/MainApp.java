package lk.dp.healthcare.healthcare;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load the dashboard FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/dp/healthcare/healthcare/view/dashboard.fxml"));
        Parent root = loader.load();

        // Set up the scene
        Scene scene = new Scene(root, 1200, 800);

        // Configure the stage
        primaryStage.setTitle("Healthcare Channeling Center");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(1000);
        primaryStage.setMinHeight(700);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}