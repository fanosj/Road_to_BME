package GameSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class GameMenuBar extends JMenuBar {

    public static final String CMD_NEW_GAME = "CMD_NEW_GAME";
    public static final String CMD_EXIT = "CMD_EXIT";
    public static final String CMD_SHOW_HIGHSCORE = "CMD_SHOW_HIGHSCORE";
    public static final String CMD_DIFF_EASY = "CMD_DIFF_EASY";
    public static final String CMD_DIFF_MEDIUM = "CMD_DIFF_MEDIUM";
    public static final String CMD_DIFF_HARD = "CMD_DIFF_HARD";

    public GameMenuBar(ActionListener controller) {
        Font bigFont = new Font("SansSerif", Font.BOLD, 24);
        Font subFont = new Font("SansSerif", Font.PLAIN, 20);

        JMenu gameMenu = new JMenu("Game Menu");
        gameMenu.setFont(bigFont);
        gameMenu.setMnemonic(KeyEvent.VK_J);
        JMenuItem newGameItem = createMenuItem("Start a new game", CMD_NEW_GAME, controller, bigFont);
        JMenuItem exitItem = createMenuItem("Exit game", CMD_EXIT, controller, bigFont);
        JMenuItem scoreItem = createMenuItem("LeaderBoard", CMD_SHOW_HIGHSCORE, controller, bigFont);
        gameMenu.add(newGameItem);
        gameMenu.addSeparator();
        gameMenu.add(scoreItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);
        JMenu diffMenu = new JMenu("Difficulty");
        diffMenu.setFont(bigFont);
        ButtonGroup group = new ButtonGroup();
        JRadioButtonMenuItem easyItem = createRadioItem("Easy", CMD_DIFF_EASY, controller, subFont);
        easyItem.setSelected(true);
        JRadioButtonMenuItem mediumItem = createRadioItem("Medium", CMD_DIFF_MEDIUM, controller, subFont);
        JRadioButtonMenuItem hardItem = createRadioItem("Hard", CMD_DIFF_HARD, controller, subFont);
        group.add(easyItem);
        group.add(mediumItem);
        group.add(hardItem);
        diffMenu.add(easyItem);
        diffMenu.add(mediumItem);
        diffMenu.add(hardItem);
        this.add(gameMenu);
        this.add(diffMenu);
    }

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