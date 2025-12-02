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
    private Timer gameTimer;
    private ScoreManager scoreManager;
    private int counter = 0;
    private int jumpCounter = 0;
    private int scrollCounter = 0;
    private boolean isPaused = false;

    public GameController(GameView view) {
        this.view = view;
        this.scoreManager = new ScoreManager();
        initGame();
    }

    private void initGame() {
        if (gameTimer != null && gameTimer.isRunning()) {
            gameTimer.stop();
        }
        List<BufferedImage> images = new java.util.ArrayList<>();
        for(int i = 1; i < 5; i++) images.add(loadImage("/player" + i + ".png"));
        for(int i = 1; i < 6; i++) images.add(loadImage("/car" + i + ".png"));
        for(int i = 1; i < 5; i++) images.add(loadImage("/road" + i + ".png"));
        for(int i = 1; i < 5; i++) images.add(loadImage("/pedastrian" + i +".png"));
        images.add(loadImage("/smoke.png"));
        images.add(loadImage("/coin.png"));
        this.model = new GameModel(images);
        this.view.setModel(model);

        KeyInputHandler inputHandler = new KeyInputHandler(this);
        for (java.awt.event.KeyListener kl : this.view.getKeyListeners()) {
            this.view.removeKeyListener(kl);
        }
        this.view.addKeyListener(inputHandler);
        this.gameTimer = new Timer(16, this);
        this.gameTimer.start();

        view.requestFocusInWindow();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command != null) {
            handleMenuCommands(command);
            return;
        }

        if (!isPaused && model != null) {
            gameStep();
            view.repaint();
        }
    }

    private void gameStep() {
        model.checkScrollCondition();

        if (model.scrollDown) {
            model.addIfScroll(scrollCounter);
            model.performScrollStep();
            scrollCounter++;
            if (scrollCounter >= 5) {
                model.stopScroll();
                scrollCounter = 0;
            }
        }

        if (counter >= 10) {
            model.addIfGlobal();
            model.moveWorldStep();
            counter = 0;
            model.UpdateGlobalOffsetY();
        }
        counter++;

        if (model.jump) {
            if (jumpCounter < 5) {
                model.updatePlayerImgIndex();
                model.performJumpStep();
                jumpCounter++;
            } else {
                model.stopJump();
                jumpCounter = 0;
            }
        }

        boolean collision = model.updatePositionsAndCheckCollision();
        if (collision || model.isPlayerOutOfScreen()) {
            gameTimer.stop();
            handleGameOver();
        }
    }

    private void handleMenuCommands(String command) {
        switch (command) {
            case GameMenuBar.CMD_NEW_GAME:
                initGame();
                break;
            case GameMenuBar.CMD_EXIT:
                System.exit(0);
                break;
            case GameMenuBar.CMD_SHOW_HIGHSCORE:
                showHighScores();
                break;
            case GameMenuBar.CMD_DIFF_EASY:
                if(model != null) model.setDifficulty("Könnyű");
                view.requestFocusInWindow();
                break;
            case GameMenuBar.CMD_DIFF_MEDIUM:
                if(model != null) model.setDifficulty("Közepes");
                view.requestFocusInWindow();
                break;
            case GameMenuBar.CMD_DIFF_HARD:
                if(model != null) model.setDifficulty("Nehéz");
                view.requestFocusInWindow();
                break;
        }
    }

    public void handleGameOver() {
        SwingUtilities.invokeLater(() -> {
            int finalScore = model.getScore();
            String diff = model.getDifficulty();
            String name = JOptionPane.showInputDialog(
                    view, "You Died!\nYour score: " + finalScore + "\nEnter Your Name: ", "Game Over", JOptionPane.PLAIN_MESSAGE
            );
            if (name != null && !name.trim().isEmpty()) {
                scoreManager.addScore(name, finalScore, diff);
                showHighScores();
            }
        });
    }
    public void handleEscape() {
        isPaused = !isPaused;
        java.awt.Window window = javax.swing.SwingUtilities.getWindowAncestor(view);

        if (window instanceof JFrame) {
            JFrame frame = (javax.swing.JFrame) window;
            JMenuBar bar = frame.getJMenuBar();

            if (bar != null && bar.getMenuCount() > 0) {
                bar.setVisible(isPaused);
                frame.revalidate();
                frame.repaint();
                JMenu gameMenu = bar.getMenu(0);
                if (isPaused) {
                    gameMenu.setSelected(true);
                    gameMenu.setPopupMenuVisible(true);
                } else {
                    gameMenu.setPopupMenuVisible(false);
                    gameMenu.setSelected(false);
                }
            }
        }
        if (isPaused) {
            view.requestFocusInWindow();
        }
    }
    private void showHighScores() {
        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(view);
        HighScoreDialog dialog = new HighScoreDialog(parentFrame, scoreManager);
        dialog.setVisible(true);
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