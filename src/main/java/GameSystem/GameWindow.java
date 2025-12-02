package GameSystem;

import javax.swing.*;

public class GameWindow extends JFrame {

    public GameWindow(GameView view) {
        this.setTitle("Road to BME - Pro MVC Version");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.add(view);
    }
}