package Controlling;

import GameSystem.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.*;

public class GameController implements ActionListener {

    private GameModel model;
    private GameView view;
    private GameLoop gameLoop;
    private Thread gameThread;

    public GameController(GameView view) {
        this.view = view;
        initGame();
    }

    private void initGame() {
        // 1. Ha már fut egy játék, állítsuk le rendesen!
        if (gameLoop != null && gameThread != null) {
            gameLoop.stop(); // Jelezzük, hogy álljon le
            try {
                // A LÉNYEG: Megvárjuk, amíg a régi szál TÉNYLEG befejezi a futást.
                // Addig itt áll a program (pár ezredmásodperc), amíg a szál el nem tűnik.
                gameThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // 2. Csak ezután hozzuk létre az újat (ez a rész marad a régi)
        BufferedImage carImg = loadImage("/car1.png");
        BufferedImage playerImg = loadImage("/player3.png");

        this.model = new GameModel(carImg, playerImg);
        this.view.setModel(model);

        KeyInputHandler inputHandler = new KeyInputHandler(this);

        for (java.awt.event.KeyListener kl : this.view.getKeyListeners()) {
            this.view.removeKeyListener(kl);
        }
        this.view.addKeyListener(inputHandler);
        this.gameLoop = new GameLoop(model, view);
        this.gameThread = new Thread(gameLoop);
        this.gameThread.start();
        view.requestFocusInWindow();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case GameMenuBar.CMD_NEW_GAME:
                System.out.println("Új játék indítása...");
                initGame(); // Újrainicializáljuk a játékot
                view.requestFocusInWindow(); // Visszaadjuk a fókuszt a játéknak, hogy a billentyűk működjenek
                break;
            case GameMenuBar.CMD_EXIT:
                System.exit(0);
                break;
        }
    }
    public void handleEscape() {
        // 1. Szünet állapot váltása (ez marad)
        if (gameLoop != null) {
            gameLoop.togglePause();
        }

        // 2. Menü vezérlése (NYITÁS ÉS ZÁRÁS)
        java.awt.Window window = javax.swing.SwingUtilities.getWindowAncestor(view);

        if (window instanceof javax.swing.JFrame) {
            javax.swing.JFrame frame = (javax.swing.JFrame) window;
            javax.swing.JMenuBar bar = frame.getJMenuBar();

            if (bar != null && bar.getMenuCount() > 0) {
                javax.swing.JMenu gameMenu = bar.getMenu(0); // Az első menü ("Játék")

                boolean isPaused = gameLoop.isPaused();

                // ITT A JAVÍTÁS:
                // Szinkronizáljuk a menüt a szünet állapottal.
                // Ha true (szünet) -> Kinyit.
                // Ha false (játék) -> Bezár.
                gameMenu.setSelected(!isPaused);
                gameMenu.setPopupMenuVisible(!isPaused);
            }
        }

        // 3. Fókusz visszaadása
        // Ha levettük a szünetet, nagyon fontos, hogy a játék (View) visszakapja a fókuszt,
        // különben nem fogod tudni irányítani az autót a billentyűkkel.
        if (gameLoop.isPaused()) {
            view.requestFocusInWindow();
        }
    }

    public void requestMovement(int speedX, int speedY) {
        model.tryToJump(speedX, speedY);
    }

    private BufferedImage loadImage(String path) {
        BufferedImage img = null;
        try {
            img = ImageIO.read(getClass().getResource(path));
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Hiba a kép betöltésekor: " + path);
        }
        return img;
    }
}