public class GameLauncher {
    public GameLauncher() {
        javax.swing.SwingUtilities.invokeLater(() -> {
            GameView view = new GameView(null);
            GameWindow window = new GameWindow(view);
            new GameController(view);
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
            view.requestFocusInWindow();
        });
    }
}
