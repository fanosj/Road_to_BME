package leaderBoard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List; // Vigyázz, ez java.util, nem awt!

public class HighScoreDialog extends JDialog {

    public HighScoreDialog(JFrame parent, ScoreManager scoreManager) {
        super(parent, "Toplista", true); // true = MODAL (blokkolja a főablakot)
        setSize(500, 400);
        setLocationRelativeTo(parent);

        // Oszlopok nevei
        String[] columnNames = {"Név", "Pontszám", "Nehézség"};

        // Modell létrehozása (ez tárolja az adatokat a táblázatnak)
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Ne lehessen átírni az eredményeket
            }
        };

        // Adatok feltöltése a Managerből
        // Itt kell a Controlling csomagban lévő ScoreEntry-t importálni vagy castolni
        // (A példa kedvéért feltételezem, hogy elérjük a listát)
        var scores = scoreManager.getScores();
        for (var entry : scores) {
            // Reflexióval vagy getterekkel szedjük ki az adatot
            // Mivel a ScoreEntry package-private volt a fenti kódban,
            // a ScoreManager-be kellene getter, vagy public-ká tenni az osztályt.
            // Itt most feltételezzük, hogy public az osztály és a mezők.
            Object[] row = {entry.name, entry.score, entry.difficulty};
            tableModel.addRow(row);
        }

        // JTable létrehozása
        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);

        // Formázás (opcionális)
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setRowHeight(25);

        // Görgetősávba tesszük (JScrollPane), enélkül nem látszik a fejléc!
        JScrollPane scrollPane = new JScrollPane(table);

        this.add(scrollPane, BorderLayout.CENTER);

        // Bezárás gomb
        JButton closeButton = new JButton("Bezárás");
        closeButton.addActionListener(e -> dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
}
