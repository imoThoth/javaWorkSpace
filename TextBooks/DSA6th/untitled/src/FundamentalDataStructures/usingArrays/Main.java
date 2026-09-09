package FundamentalDataStructures.usingArrays;

public class Main {
    public static void main(String[] args) {

        GameEntry game1 = new GameEntry("Bob", 5);
        GameEntry game2 = new GameEntry("Bob2", 8);
        GameEntry game3 = new GameEntry("Bob3", 6);
        GameEntry game4 = new GameEntry("Bob4", 20);

        ScoreBoard scoreBoard = new ScoreBoard(3);


    }
}

class GameEntry{
    private String name;
    private int score;

    public GameEntry(String n, int s){
        this.name = n;
        this.score = s;
    }

    public String getName() {
        return name;
    }


    public int getScore() {
        return score;
    }

    public String toString() {
        return "(" + name + ", " + score + ")";
    }
}

class ScoreBoard{
    private int numOfEntries = 0;
    private GameEntry[] scoreBoard;

    public ScoreBoard(int totalEntrySize){
        scoreBoard = new GameEntry[totalEntrySize];
    }
}
