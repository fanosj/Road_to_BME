package GameSystem;

import Objects.GameObject;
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