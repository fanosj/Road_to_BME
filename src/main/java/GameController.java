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
        BufferedImage carImg = loadImage("/car1.png");
        BufferedImage playerImg = loadImage("/player3.png");

        this.model = new GameModel(carImg, playerImg);

        this.view.setModel(model);

        KeyInputHandler inputHandler = new KeyInputHandler(this);
        this.view.addKeyListener(inputHandler);

        this.gameLoop = new GameLoop(model, view);
        this.gameThread = new Thread(gameLoop);
        this.gameThread.start();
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