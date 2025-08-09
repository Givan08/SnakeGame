package com.example.javafxsnakegame;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Snake Game");
        showMenuScreen();
    }

    public void showMenuScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("inicio.fxml"));
            AnchorPane root = loader.load();
            InicioController inicioController = loader.getController();
            inicioController.setMainApp(this);
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void startGame(String playerName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("juego.fxml"));
            AnchorPane gameRoot = loader.load();
            JuegoController juegoController = loader.getController();
            juegoController.setMainApp(this);
            juegoController.setPlayerName(playerName);


            Main_UI gameLogic = new Main_UI(juegoController, playerName);
            gameLogic.startGame(gameRoot);

            Scene scene = new Scene(gameRoot);
            scene.setOnKeyPressed(gameLogic::handleKeyPressed);

            primaryStage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
