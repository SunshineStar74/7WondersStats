package model;



public class GamePlayer extends Player {
    // Attributes
    private int gameNumber;

    // Game-specific scores
    private int war;
    private int coins;
    private int wonder;
    private int civilian;
    private int commercial;
    private int guilds;
    private int scientific;
    // Total score for the current game
    private int gameTotal;

    // -----------------------------------------------------------------------------------------------------------------------------------------------

    // Constructors
    public GamePlayer(String name, int gameNumber) {
        super(name);
        this.gameNumber = gameNumber;
        this.gameTotal = 0;
    }

    // -----------------------------------------------------------------------------------------------------------------------------------------------

    // Getters
    public int getGameNumber() { return gameNumber; }
    public int getGameTotal() { return gameTotal; }

    // Setters
    public void setGameTotal(int total) { this.gameTotal = total; }
    
}
