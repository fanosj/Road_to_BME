package Controlling;

import GameSystem.*;
import leaderBoard.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.util.List;

public class GameController implements ActionListener {

    private GameModel model;
    private GameView view;
    private GameLoop gameLoop;
    private Thread gameThread;
    private ScoreManager scoreManager;

    public GameController(GameView view) {
        this.view = view;
        this.scoreManager = new ScoreManager();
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
        List<BufferedImage> images = new java.util.ArrayList<>();
        BufferedImage img = null;
        for(int i = 1; i < 5; i++) {
            img = loadImage("/player" + i + ".png");
            images.add(img);
        }
        img = loadImage("/car1.png");
        images.add(img);

        this.model = new GameModel(images);
        this.view.setModel(model);

        KeyInputHandler inputHandler = new KeyInputHandler(this);

        for (java.awt.event.KeyListener kl : this.view.getKeyListeners()) {
            this.view.removeKeyListener(kl);
        }
        this.view.addKeyListener(inputHandler);
        this.gameLoop = new GameLoop(model, view,this);
        this.gameThread = new Thread(gameLoop);
        this.gameThread.start();
        view.requestFocusInWindow();
    }

    public void handleGameOver() {
        // Mivel a GameLoop külön szálon fut, a Swing ablakokat (UI)
        // biztonságosan az Event Dispatch Thread-en kell kezelni:
        SwingUtilities.invokeLater(() -> {
            int finalScore = model.getScore();

            // Bekérjük a nevet egy felugró ablakban
            String name = JOptionPane.showInputDialog(
                    view,
                    "Sajnos ütköztél!\nElért pontszám: " + finalScore + "\n\nÍrd be a neved a toplistához:",
                    "Játék Vége",
                    JOptionPane.PLAIN_MESSAGE
            );

            // Ha nem nyomott Mégsem-et és írt be valamit
            if (name != null && !name.trim().isEmpty()) {
                // Mentés
                scoreManager.addScore(name, finalScore, "Normál"); // Nehézség fixen "Normál", vagy paraméterezhető

                // Megmutatjuk a toplistát, hogy lássa magát
                showHighScores();
            }

            // Opcionális: Visszaállás vagy új játék indítása azonnal?
            // Most csak hagyjuk megállva a játékot, a menüből indíthat újat.
        });
    }

    private void showHighScores() {
        // Megkeressük a szülő ablakot a Dialoghoz
        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(view);

        // Létrehozzuk és megjelenítjük a Swing Dialogot
        HighScoreDialog dialog = new HighScoreDialog(parentFrame, scoreManager);
        dialog.setVisible(true); // Mivel modal=true, itt megáll a futás amíg be nem zárják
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
            case GameMenuBar.CMD_SHOW_HIGHSCORE:
                showHighScores(); // <--- 4. ITT HÍVJUK MEG
                break;
        }
    }
    public void handleEscape() {
        // 1. Pause váltása
        if (gameLoop != null) {
            gameLoop.togglePause();
        }
        boolean isPaused = gameLoop.isPaused();

        // 2. Ablak és Menü kezelése
        java.awt.Window window = javax.swing.SwingUtilities.getWindowAncestor(view);

        if (window instanceof JFrame) {
            JFrame frame = (javax.swing.JFrame) window;
            JMenuBar bar = frame.getJMenuBar();

            if (bar != null && bar.getMenuCount() > 0) {
                // A. LÁTHATÓSÁG KAPCSOLÁSA
                // Ha szünet van -> Legyen látható a csík. Ha nincs -> Tűnjön el.
                bar.setVisible(isPaused);

                // B. ABLAK ÚJRATERVEZÉSE (Nagyon fontos!)
                // Mivel a menüsor megjelenése megváltoztatja az ablak tartalmát,
                // szólni kell a keretnek, hogy rajzolja újra a layoutot.
                frame.revalidate();
                frame.repaint();

                // C. MENÜ LENYITÁSA
                JMenu gameMenu = bar.getMenu(0);

                // Csak akkor nyitjuk le, ha épp most léptünk be a szünetbe
                if (isPaused) {
                    gameMenu.setSelected(true);
                    // Egy pici késleltetés néha kellhet, hogy a revalidate lefusson,
                    // de általában működik enélkül is.
                    gameMenu.setPopupMenuVisible(true);
                } else {
                    gameMenu.setPopupMenuVisible(false);
                    gameMenu.setSelected(false);
                }
            }
        }

        // 3. Fókusz visszaadása a játéknak
        if (isPaused) {
            view.requestFocusInWindow();
        }
    }

    public void requestMovement(int speedX, int speedY) {
        model.tryToJump(speedX, speedY);
    }

    public void setImagePlayer(int x){
        model.playImgindex(x);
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