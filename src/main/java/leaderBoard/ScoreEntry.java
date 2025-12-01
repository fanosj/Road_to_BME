package leaderBoard;

public class ScoreEntry implements Comparable<ScoreEntry> {
    public String name;
    public int score;
    public String difficulty;

    public ScoreEntry(String name, int score, String difficulty) {
        this.name = name;
        this.score = score;
        this.difficulty = difficulty;
    }

    @Override
    public int compareTo(ScoreEntry o) {
        return o.score - this.score; // Csökkenő sorrend
    }
}
