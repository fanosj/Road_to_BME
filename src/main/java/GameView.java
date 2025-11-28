import Objects.GameObject;
import javax.swing.*;
import java.awt.*;

// Csak a megjelenítésért felel. Ismeri a Modelt, hogy lekérdezze az adatokat.
public class GameView extends JPanel {

    private GameModel model;

    // A konstruktor most már "biztonságos", fogadja a null-t is.
    public GameView(GameModel model) {
        this.model = model;
        this.setBackground(Color.DARK_GRAY);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        // HA a model nem null indításkor (jelenleg null), akkor beállítjuk a méretet.
        if (this.model != null) {
            setupPanelSize();
        }
    }

    // Ez a metódus hívódik meg később a Controllerből, amikor a Model elkészült.
    public void setModel(GameModel model) {
        this.model = model;
        // MOST, hogy már biztosan van modellünk, beállíthatjuk a panel méretét a model adatai alapján.
        setupPanelSize();
    }

    // Segédfüggvény a méret beállítására
    private void setupPanelSize() {
        if (this.model != null) {
            this.setPreferredSize(new Dimension(model.screenWidth, model.screenHeight));
            // Újra kell érvényesíteni a komponenst, hogy a keretrendszer tudja, változott a preferált méret
            this.revalidate();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // ÉLETMENTŐ sor: Ha még nincs model (pl. az első pillanatban), ne rajzoljunk semmit.
        // Ezzel elkerüljük a NullPointerException-t rajzolás közben.
        if (model == null || model.getPlayer() == null) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Adatok lekérése a Modeltől és kirajzolás
        for(GameObject go : model.getGameObjects()) {
            if (go.getImg() != null) {
                g2.drawImage(go.getImg(), go.getX(), go.getY(), model.tileSize, model.tileSize, null);
            }
        }
        if (model.getPlayer().getImg() != null) {
            g2.drawImage(model.getPlayer().getImg(), model.getPlayer().getX(), model.getPlayer().getY(), model.tileSize, model.tileSize, null);
        }

        g2.dispose();
    }
}