package Controlling;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyInputHandler implements KeyListener {

    private GameController controller;
    private boolean wPressed = false;

    public KeyInputHandler(GameController controller) {
        this.controller = controller;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
                if (!wPressed) {
                    controller.requestMovement(0, -20);
                    controller.setImagePlayer(1);
                    wPressed = true;
                }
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
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_W) {
            wPressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}