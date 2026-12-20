package GameSystem;

import Controlling.GameController;

import java.awt.*;

public class GameLauncher {
    public GameLauncher() {
        javax.swing.SwingUtilities.invokeLater(() -> {
            GameView view = new GameView(null);
            GameWindow window = new GameWindow(view);
            GameController controller = new GameController(view);
            GameMenuBar menuBar = new GameMenuBar(controller);
            window.setJMenuBar(menuBar);
            menuBar.setVisible(false);
            window.pack();
            window.setLocationRelativeTo(null);
            window.setLayout(new BorderLayout(0, 0));
            window.setVisible(true);
            view.requestFocusInWindow();
        });
    }
}
