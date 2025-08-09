package com.example.javafxsnakegame;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;


public class JuegoController {

    @FXML
    private AnchorPane paneljuego;

    @FXML
    private Label puntaje;

    private App mainApp;
    private String playerName;

    public void setMainApp(App mainApp) {
        this.mainApp = mainApp;
    }

    public void setPlayerName(String playerName){
        this.playerName = playerName;
    }


    public void updateScore(int score) {
        puntaje.setText("Puntaje: " + score);
    }

    public void handleGameOver(int score) {
        DB db = new DB();
        db.saveScore(this.playerName, score);


        Platform.runLater(() -> {
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setHeaderText("Game Over!");
            al.setContentText("Tu puntaje fue: " + score);
            al.showAndWait();

            mainApp.showMenuScreen();
        });
    }

    public AnchorPane getPaneljuego() {
        return paneljuego;
    }

    @FXML
    public void initialize() {
    }

}
