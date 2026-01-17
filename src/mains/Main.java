package mains;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Main extends Application {

    public static final String CURRENCY = "₪";

    @Override
    public void start(Stage primaryStage) throws Exception{
        primaryStage.setTitle("lions");
        primaryStage.setScene(new Scene(FXMLLoader.load(Objects.requireNonNull(getClass().getResource("../views/market.fxml")))));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
