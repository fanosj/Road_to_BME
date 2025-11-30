package GameSystem;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class GameMenuBar extends JMenuBar {

    // Konstansok, hogy a Controller tudja, melyik gombot nyomták meg
    public static final String CMD_NEW_GAME = "CMD_NEW_GAME";
    public static final String CMD_EXIT = "CMD_EXIT";

    // A konstruktorban kérjük el a Controllert (mint ActionListener-t)
    public GameMenuBar(ActionListener controller) {
        JMenu gameMenu = new JMenu("Játék");
        gameMenu.setMnemonic(KeyEvent.VK_J); // Alt+J -vel megnyitható

        // Új játék menüpont
        JMenuItem newGameItem = new JMenuItem("Új Játék");
        newGameItem.setActionCommand(CMD_NEW_GAME);
        newGameItem.addActionListener(controller); // Rákötjük a Controllert

        // Kilépés menüpont
        JMenuItem exitItem = new JMenuItem("Kilépés");
        exitItem.setActionCommand(CMD_EXIT);
        exitItem.addActionListener(controller);

        // Összepakolás
        gameMenu.add(newGameItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);

        this.add(gameMenu);
    }
}