package com.example.javafxsnakegame;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class InicioController {
        @FXML
        private ResourceBundle resources;

        @FXML
        private URL location;

        @FXML
        private Button btnJugar;

        @FXML
        private TextField nombreJugador;

        @FXML
        private ListView<DB.ScoreEntry> puntajesAltos;

        private App mainApp;

        public void setMainApp(App mainApp) {
        this.mainApp = mainApp;
        loadHighScores();
        }


        @FXML
        void initialize() {
            btnJugar.setOnAction(e -> {
                String playerName = nombreJugador.getText();
                if (playerName == null || playerName.trim().isEmpty()) {
                    // If the name is empty, show an alert
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Nombre de jugador");
                    alert.setHeaderText(null);
                    alert.setContentText("No se ha ingresado un nombre. Jugarás como 'Player'.");
                    alert.showAndWait();

                    playerName = "Player"; // Set the default name
                }
                mainApp.startGame(playerName);
            });
        }
        private void loadHighScores() {
        DB db = new DB();
        List<DB.ScoreEntry> scores = db.getHighScores();
        puntajesAltos.setItems(FXCollections.observableArrayList(scores));
        }


    }
