
import Objects.Car;
import Objects.GameObject;
import Objects.Player;

import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.image.BufferedImage;

public class GamePanel extends JPanel implements Runnable , KeyListener{

    final int tileSize = 100;
    final int maxScreenCol = 16;
    final int maxScreenRow = 12;
    final int screenWidth = tileSize * maxScreenCol;
    final int screenHeight = tileSize * maxScreenRow;
    private boolean jump = false;
    private boolean scrollDown = false;
    private List<GameObject> gameObjects = new ArrayList<>();
    private Player player;

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.DARK_GRAY);
        this.setDoubleBuffered(true);
        BufferedImage carImg = loadImage("/car1.png");
        BufferedImage playerImg = loadImage("/player3.png");
        BufferedImage testImg = loadImage("/test.png");
        this.addKeyListener(this);
        this.setFocusable(true);
        gameObjects.add(new Car(0 * tileSize , 0 *tileSize , tileSize, tileSize,1,carImg));
        gameObjects.add(new Car(0*tileSize , 1 *tileSize, tileSize, tileSize,2,carImg));
        gameObjects.add(new Car(0*tileSize , 2*tileSize , tileSize, tileSize,3,carImg));
        player = new Player(5 * tileSize, 5 * tileSize, tileSize, playerImg);
        Thread gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        for(GameObject go : gameObjects) {
            g2.drawImage(go.getImg(), go.getX(), go.getY(), tileSize, tileSize, null);
        }
        g2.drawImage(player.getImg(), player.getX(), player.getY(), tileSize,tileSize, null);
        g2.dispose();
    }
    @Override
    public void run() {
        boolean collision;
        int counter = 0;
        int jumpCounter = 0;
        int scrollCounter = 0;
        while (true) {
            counter++;
            if(player.getY() < screenHeight / 4 && !jump && !scrollDown) scrollDown = true;
            scrollCounter = scrollCounterUpdate(scrollCounter);
            collision = isCollision();
            jumpCounter = jumpCounterUpdate(jumpCounter);
            counter = moveDownUpdate(counter);
            repaint();
            if(collision) break;
            try {
                Thread.sleep(16); // kb. 60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private int moveDownUpdate(int counter) {
        if(counter == 10){
            for(GameObject go : gameObjects) {
                go.cameraMove(1);
            }
            player.cameraMove();
            counter = 0;
        }
        return counter;
    }

    private boolean isCollision() {
        boolean collision = false;
        for(GameObject go : gameObjects) {
            if(player.hasCollided(go)) collision = true;
            go.move();
        }
        return collision;
    }

    private int jumpCounterUpdate(int jumpCounter) {
        if(jump) {
            if(jumpCounter < 5){
                player.move();
            }
            else {
                player.setSpeedX(0);
                player.setSpeedY(0);
                jump = false;
                jumpCounter = -1;
            }
            jumpCounter++;
        }
        return jumpCounter;
    }

    private int scrollCounterUpdate(int scrollCounter) {
        if(scrollDown) {
            player.setSpeedY(20);
            player.move();
            for(GameObject go : gameObjects) {
                go.cameraMove(tileSize / 5);
            }
            if(scrollCounter == 5) {
                scrollDown = false;
                scrollCounter = -1;
                player.setSpeedY(0);
            }
            scrollCounter++;
        }
        return scrollCounter;
    }

    //does nothing
    @Override
    public void keyTyped(java.awt.event.KeyEvent e) {}
    @Override
    public void keyPressed(java.awt.event.KeyEvent e) {
        if(!jump && !scrollDown) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_W:
                    player.setSpeedY(-20);
                    jump = true;
                    break;
                case KeyEvent.VK_S:
                    player.setSpeedY(20);
                    jump = true;
                    break;
                case KeyEvent.VK_A:
                    if(!player.isOutOfBounds(screenWidth, -100)) {
                        player.setSpeedX(-20);
                        jump = true;
                    }
                    break;
                case KeyEvent.VK_D:
                    if(!player.isOutOfBounds(screenWidth, 100)) {
                        player.setSpeedX(20);
                        jump = true;
                    }
                    break;
            }
        }
    }
    //does nothing
    @Override
    public void keyReleased(java.awt.event.KeyEvent e) {}
    public BufferedImage loadImage(String path) {
        BufferedImage img = null;
        try {
            img = ImageIO.read(getClass().getResource(path));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return img;
    }
}
