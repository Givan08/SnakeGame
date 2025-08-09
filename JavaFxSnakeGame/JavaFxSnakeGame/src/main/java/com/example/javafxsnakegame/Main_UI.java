package com.example.javafxsnakegame;

import javafx.animation.AnimationTimer;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;

public class Main_UI {

    static int block_size = 20;
    int width = 30, height = 15;
    int il = 5;
    long then = System.nanoTime();
    boolean changed = false;
    int nextUpdate;
    boolean hasNext = false;

    // Se eliminó el campo scoreLabel ya que el controlador lo maneja.

    // Se inicializan en el constructor
    Field f;
    String playerName;
    JuegoController juegoController;
    AnimationTimer timer;

    /**
     * Constructor para la lógica del juego. Recibe el controlador y el nombre del jugador.
     * @param controller El controlador de la escena del juego.
     * @param playerName El nombre del jugador actual.
     */
    public Main_UI(JuegoController controller, String playerName) {
        this.juegoController = controller;
        this.playerName = playerName;
        this.f = new Field(width, height);
        this.f.addSnake(new Snake(il, f));
    }

    /**
     * Inicia el bucle principal del juego.
     * @param root El panel raíz de la escena.
     */
    public void startGame(AnchorPane root) {
        // Obtenemos el panel de juego del controlador y agregamos el campo
        root.getChildren().add(f);
        juegoController.updateScore(f.score);

        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (now - then > 1000000000 / 8) {
                    f.update();
                    then = now;
                    juegoController.updateScore(f.score);
                    changed = false;
                    if (hasNext) {
                        setDirection(f.snake, nextUpdate);
                        hasNext = false;
                    }

                    if (f.isDeath()) {
                        stop();
                        // Llama al método del controlador para manejar el fin del juego
                        juegoController.handleGameOver(f.score);
                    }
                }
            }
        };
        timer.start();
    }


    public void handleKeyPressed(KeyEvent e) {
        if (e.getCode().equals(KeyCode.UP) && f.snake.getDirection() != Block.DOWN) {
            setDirection(f.snake, Block.UP);
        }
        if (e.getCode().equals(KeyCode.DOWN) && f.snake.getDirection() != Block.UP) {
            setDirection(f.snake, Block.DOWN);
        }
        if (e.getCode().equals(KeyCode.RIGHT) && f.snake.getDirection() != Block.LEFT) {
            setDirection(f.snake, Block.RIGHT);
        }
        if (e.getCode().equals(KeyCode.LEFT) && f.snake.getDirection() != Block.RIGHT) {
            setDirection(f.snake, Block.LEFT);
        }
    }

    public void setDirection(Snake s, int d) {
        if (!changed) {
            s.setDirection(d);
            changed = true;
        } else {
            hasNext = true;
            nextUpdate = d;
        }
    }
}