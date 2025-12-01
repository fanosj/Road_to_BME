package Controlling;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyInputHandler implements KeyListener {

    // A Controllernek szólunk, ha történt valami, nem közvetlenül a Modelnek.
    // Így a Controller dönthet, hogy továbbítja-e a kérést.
    private GameController controller;

    public KeyInputHandler(GameController controller) {
        this.controller = controller;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
                controller.requestMovement(0, -20);
                controller.setImagePlayer(1);
                break;
            case KeyEvent.VK_S:
                controller.requestMovement(0, 20);
                controller.setImagePlayer(0);
                break;
            case KeyEvent.VK_A:
                controller.requestMovement(-20, 0);
                controller.setImagePlayer(2);
                break;
            case KeyEvent.VK_D:
                controller.requestMovement(20, 0);
                controller.setImagePlayer(3);
                break;
            case KeyEvent.VK_ESCAPE:
                controller.handleEscape();
                break;
        }
    }
    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
}