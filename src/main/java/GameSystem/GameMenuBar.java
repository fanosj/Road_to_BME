package GameSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class GameMenuBar extends JMenuBar {

    public static final String CMD_NEW_GAME = "CMD_NEW_GAME";
    public static final String CMD_EXIT = "CMD_EXIT";
    public static final String CMD_SHOW_HIGHSCORE = "CMD_SHOW_HIGHSCORE";

    // ÚJ PARANCSOK
    public static final String CMD_DIFF_EASY = "CMD_DIFF_EASY";
    public static final String CMD_DIFF_MEDIUM = "CMD_DIFF_MEDIUM";
    public static final String CMD_DIFF_HARD = "CMD_DIFF_HARD";

    public GameMenuBar(ActionListener controller) {
        Font bigFont = new Font("SansSerif", Font.BOLD, 24);
        Font subFont = new Font("SansSerif", Font.PLAIN, 20); // Kisebb betű az almenünek

        JMenu gameMenu = new JMenu("JÁTÉK MENÜ");
        gameMenu.setFont(bigFont);
        gameMenu.setMnemonic(KeyEvent.VK_J);

        // --- EREDETI MENÜPONTOK ---
        JMenuItem newGameItem = createMenuItem("Új Játék Indítása", CMD_NEW_GAME, controller, bigFont);
        JMenuItem exitItem = createMenuItem("Kilépés", CMD_EXIT, controller, bigFont);
        JMenuItem scoreItem = createMenuItem("Toplista", CMD_SHOW_HIGHSCORE, controller, bigFont);

        gameMenu.add(newGameItem);
        gameMenu.addSeparator();
        gameMenu.add(scoreItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);

        // --- ÚJ: NEHÉZSÉG MENÜ ---
        JMenu diffMenu = new JMenu("NEHÉZSÉG");
        diffMenu.setFont(bigFont);

        // Csoportba rendezzük őket, hogy egyszerre csak egy lehessen aktív
        ButtonGroup group = new ButtonGroup();

        JRadioButtonMenuItem easyItem = createRadioItem("Könnyű (Easy)", CMD_DIFF_EASY, controller, subFont);
        easyItem.setSelected(true); // Alapértelmezett

        JRadioButtonMenuItem mediumItem = createRadioItem("Közepes (Medium)", CMD_DIFF_MEDIUM, controller, subFont);

        JRadioButtonMenuItem hardItem = createRadioItem("Nehéz (Hard)", CMD_DIFF_HARD, controller, subFont);

        group.add(easyItem);
        group.add(mediumItem);
        group.add(hardItem);

        diffMenu.add(easyItem);
        diffMenu.add(mediumItem);
        diffMenu.add(hardItem);

        this.add(gameMenu);
        this.add(diffMenu); // Hozzáadjuk a fősávhoz
    }

    // Segédfüggvény a kód tisztasága érdekében
    private JMenuItem createMenuItem(String text, String cmd, ActionListener listener, Font font) {
        JMenuItem item = new JMenuItem(text);
        item.setFont(font);
        item.setActionCommand(cmd);
        item.addActionListener(listener);
        return item;
    }

    private JRadioButtonMenuItem createRadioItem(String text, String cmd, ActionListener listener, Font font) {
        JRadioButtonMenuItem item = new JRadioButtonMenuItem(text);
        item.setFont(font);
        item.setActionCommand(cmd);
        item.addActionListener(listener);
        return item;
    }
}