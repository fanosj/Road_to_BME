import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class GameController {

    private GameModel model;
    private GameView view;
    private GameLoop gameLoop;
    private Thread gameThread;

    public GameController(GameView view) {
        this.view = view;
        initGame();
    }

    private void initGame() {
        // Erőforrások betöltése
        BufferedImage carImg = loadImage("/car1.png");
        BufferedImage playerImg = loadImage("/player3.png");

        // 1. Model létrehozása
        this.model = new GameModel(carImg, playerImg);

        // 2. View összekötése a modellel
        this.view.setModel(model);

        // 3. InputHandler létrehozása és hozzáadása a View-hoz
        // A Handler megkapja 'this' (a Controllert), hogy tudjon szólni
        KeyInputHandler inputHandler = new KeyInputHandler(this);
        this.view.addKeyListener(inputHandler);

        // 4. GameLoop létrehozása és indítása
        this.gameLoop = new GameLoop(model, view);
        this.gameThread = new Thread(gameLoop);
        this.gameThread.start();
    }

    // Ezt hívja az InputHandler
    public void requestMovement(int speedX, int speedY) {
        // A kérést továbbítjuk a modelnek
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