package ec.edu.espoch.calculadoras;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("interfaceCalculadora.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Calculadora ESPOCH");
        stage.setScene(scene);

        stage.setResizable(true); // IMPORTANTE
        stage.setMinWidth(400);
        stage.setMinHeight(500);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}