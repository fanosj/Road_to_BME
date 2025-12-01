package GameSystem;

import javax.swing.*;
import java.awt.*; // Fontos az új import a Font és Dimension miatt
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class GameMenuBar extends JMenuBar {

    public static final String CMD_NEW_GAME = "CMD_NEW_GAME";
    public static final String CMD_EXIT = "CMD_EXIT";
    public static final String CMD_SHOW_HIGHSCORE = "CMD_SHOW_HIGHSCORE";

    public GameMenuBar(ActionListener controller) {
        // --- STÍLUS BEÁLLÍTÁSOK ---
        // Létrehozunk egy szép nagy betűtípust
        Font bigFont = new Font("SansSerif", Font.BOLD, 24);

        // Játék Főmenü (Ami a csíkon látszik)
        JMenu gameMenu = new JMenu("JÁTÉK MENÜ");
        gameMenu.setFont(bigFont);
        gameMenu.setMnemonic(KeyEvent.VK_J);

        // --- MENÜPONTOK ---

        // Új Játék
        JMenuItem newGameItem = new JMenuItem("Új Játék Indítása");
        newGameItem.setFont(bigFont); // Nagy betű
        newGameItem.setPreferredSize(new Dimension(300, 50)); // Kényszerített méret (szélesség, magasság)
        newGameItem.setActionCommand(CMD_NEW_GAME);
        newGameItem.addActionListener(controller);

        // Kilépés
        JMenuItem exitItem = new JMenuItem("Kilépés a Windowsba");
        exitItem.setFont(bigFont);
        exitItem.setPreferredSize(new Dimension(300, 50));
        exitItem.setActionCommand(CMD_EXIT);
        exitItem.addActionListener(controller);

        JMenuItem scoreItem = new JMenuItem("Toplista Megtekintése");
        scoreItem.setFont(bigFont);
        scoreItem.setPreferredSize(new Dimension(250, 40));
        scoreItem.setActionCommand(CMD_SHOW_HIGHSCORE);
        scoreItem.addActionListener(controller);

        // Összepakolás
        gameMenu.add(newGameItem);
        gameMenu.addSeparator(); // A vonal is igazodik majd
        gameMenu.add(exitItem);
        gameMenu.addSeparator();
        gameMenu.add(scoreItem);

        this.add(gameMenu);
    }
}