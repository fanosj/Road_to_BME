package leaderBoard;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ScoreManager {
    private static final String FILE_NAME = "leaderboard.json";
    private List<ScoreEntry> scores;

    public ScoreManager() {
        scores = new ArrayList<>();
        loadScores();
    }

    public void addScore(String name, int score, String difficulty) {
        name = name.replace("\"", "").replace(",", "");

        scores.add(new ScoreEntry(name, score, difficulty));
        Collections.sort(scores);
        saveScores();
    }

    public List<ScoreEntry> getScores() {
        return scores;
    }

    private void saveScores() {
        StringBuilder json = new StringBuilder();
        json.append("[\n");

        for (int i = 0; i < scores.size(); i++) {
            ScoreEntry s = scores.get(i);
            json.append("  {\n");
            json.append("    \"name\": \"").append(s.name).append("\",\n");
            json.append("    \"score\": ").append(s.score).append(",\n");
            json.append("    \"difficulty\": \"").append(s.difficulty).append("\"\n");
            json.append("  }");
            if (i < scores.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("]");

        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(FILE_NAME), StandardCharsets.UTF_8))) {
            writer.write(json.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void loadScores() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;

        try {
            String content = Files.readString(Paths.get(FILE_NAME), StandardCharsets.UTF_8);
            content = content.trim();
            if (content.startsWith("[")) content = content.substring(1);
            if (content.endsWith("]")) content = content.substring(0, content.length() - 1);
            if (content.trim().isEmpty()) return;
            String[] objects = content.split("},");
            for (String obj : objects) {
                obj = obj.replace("{", "").replace("}", "").trim();

                String name = "";
                int score = 0;
                String difficulty = "Easy";
                String[] fields = obj.split(",");

                for (String field : fields) {
                    String[] parts = field.split(":");
                    if (parts.length < 2) continue;

                    String key = parts[0].trim().replace("\"", "");
                    String value = parts[1].trim().replace("\"", "");

                    if (key.equals("name")) name = value;
                    else if (key.equals("score")) score = Integer.parseInt(value);
                    else if (key.equals("difficulty")) difficulty = value;
                }

                if (!name.isEmpty()) {
                    scores.add(new ScoreEntry(name, score, difficulty));
                }
            }
            Collections.sort(scores);

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Cannot load the JSON leaderboard file.");
        }
    }
}