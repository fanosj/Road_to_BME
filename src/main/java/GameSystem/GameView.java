package GameSystem;

import Objects.GameObject;
import Objects.Road;

import javax.swing.*;
import java.awt.*;

// Csak a megjelenítésért felel. Ismeri a Modelt, hogy lekérdezze az adatokat.
public class GameView extends JPanel {

    private GameModel model;
    public GameView(GameModel model) {
        this.model = model;
        this.setBackground(Color.DARK_GRAY);
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        if (this.model != null) {
            setupPanelSize();
        }
    }

    public void setModel(GameModel model) {
        this.model = model;
        setupPanelSize();
    }

    private void setupPanelSize() {
        if (this.model != null) {
            this.setPreferredSize(new Dimension(model.screenWidth, model.screenHeight));
            this.revalidate();
        }
    }

    @Override
    protected synchronized void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (model == null || model.getPlayer() == null) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        for(Road road : model.getRoads()) {
            if(road.getImg() != null) System.out.println("jjjaj guszti");
            g2.drawImage(road.getImg(), road.getX(), road.getY(), model.tileSize * 8, model.tileSize, null);
        }

        for(GameObject go : model.getGameObjects()) {
            if (go.getImg() != null) {
                g2.drawImage(go.getImg(), go.getX(), go.getY(), go.getWidth(), go.getHeight(), null);
            }
        }
        if (model.getPlayer().getImg() != null) {
            g2.drawImage(model.getPlayer().getImg(), model.getPlayer().getX(), model.getPlayer().getY(), model.tileSize, model.tileSize, null);
        }
        drawScore(g2);
        g2.dispose();
    }
    private void drawScore(Graphics2D g2) {
        // Betűtípus beállítása: Arial, Félkövér, 30-as méret
        g2.setFont(new Font("Arial", Font.BOLD, 30));
        g2.setColor(Color.WHITE); // Fehér szín

        String text = "Pontszám: " + model.getScore();

        // Kiszámoljuk a szöveg szélességét, hogy mindig a jobb szélhez igazodjon
        FontMetrics metrics = g2.getFontMetrics();
        int textWidth = metrics.stringWidth(text);

        // Koordináták:
        // X = Képernyő széle - Szöveg szélessége - 20 pixel margó
        int x = model.screenWidth - textWidth - 20;
        // Y = 40 pixel fentről
        int y = 40;

        // Opcionális: Árnyék a szöveg mögé, hogy jobban olvasható legyen világos háttérnél is
        g2.setColor(Color.BLACK);
        g2.drawString(text, x + 2, y + 2); // Kicsit elcsúsztatva feketével

        // A tényleges fehér szöveg
        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);
    }
}