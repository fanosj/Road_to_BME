package leaderBoard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HighScoreDialog extends JDialog {

    public HighScoreDialog(JFrame parent, ScoreManager scoreManager) {
        super(parent, "LeaderBoard", true);
        setSize(500, 400);
        setLocationRelativeTo(parent);
        String[] columnNames = {"Name", "Score", "Difficulty"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        var scores = scoreManager.getScores();
        for (var entry : scores) {
            Object[] row = {entry.name, entry.score, entry.difficulty};
            tableModel.addRow(row);
        }
        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        this.add(scrollPane, BorderLayout.CENTER);
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        this.add(buttonPanel, BorderLayout.SOUTH);
    }
}
