// 7 Wonders Stats
// Player.java
// Aldo Saenz
// Created: Dedember 13, 2025
// Updated: Dedember 21, 2025
// Description: Class representing a player in the 7 Wonders board game for a statistics application.
//              Includes player attributes, constructors, and methods to manage player statistics.
// --------------------------------------------------------------------------------------------------------------------------------------------------
package model;

// Imports
import java.util.HashMap;
import java.util.Map;

public class Player {
    // Attributes
    // Identification
    private String name;
    //              Player's nickname(s), real name
    private HashMap<String, String> names;

    // Statistics
    private int numGames;
    private int wins;
    private int totalPoints;
    private double averageScore;
    private int highestScore;

    // Overall-specific scores
    private int overallWar;
    private int overallCoins;
    private int overallWonder;
    private int overallCivilian;
    private int overallCommercial;
    private int overallGuilds;
    private int overallScientific;
    

    // --------------------------------------------------------------------------------------------------------------------------------------------

    // Constructors
    // Default constructor
    public Player() {
        names = new HashMap<>();

        numGames = 0;
        wins = 0;
        totalPoints = 0;
        averageScore = 0;
        highestScore = 0;

        overallWar = 0;
        overallCoins = 0;
        overallWonder = 0;
        overallCivilian = 0;
        overallCommercial = 0;
        overallGuilds = 0;
        overallScientific = 0;
    }

    // Constructor with name only
    public Player(String n) {
        name = n;
        names = new HashMap<>();
        names.put("default", n);

        numGames = 0;
        wins = 0;
        totalPoints = 0;
        averageScore = 0;
        highestScore = 0;

        overallWar  = 0;
        overallCoins = 0;
        overallWonder = 0;
        overallCivilian = 0;
        overallCommercial = 0;
        overallGuilds = 0;
        overallScientific = 0;
    }

    // Constructor with all score categories
    public Player(String n, int w, int c, int won, int civ, int com, int g, int s) {
        name = n;
        names = new HashMap<>();
        names.put("default", n);

        numGames = 0;
        wins = 0;
        totalPoints = 0;
        averageScore = 0;
        highestScore = 0;

        overallWar = w;
        overallCoins = c;
        overallWonder = won;
        overallCivilian = civ;
        overallCommercial = com;
        overallGuilds = g;
        overallScientific = s;

        System.out.println("Previous High Score: " + highestScore);
        highestScore = 0;  // Initially, first score is highest
        System.out.println("New High Score: " + highestScore);
    }

    // Constructor with nicknames
    public Player(String n, Map<String, String> names) {
        name = n;
        this.names = new HashMap<>(names);

        numGames = 0;
        wins = 0;
        totalPoints = 0;
        averageScore = 0;
        highestScore = 0;
    
        overallWar = 0;
        overallCoins = 0;
        overallWonder = 0;
        overallCivilian = 0;
        overallCommercial = 0;
        overallGuilds = 0;
        overallScientific = 0;

        System.out.println("Previous High Score: " + this.highestScore);
        this.highestScore = 0;  // Initially, first score is highest
        System.out.println("New High Score: " + this.highestScore);
    }

    // --------------------------------------------------------------------------------------------------------------------------------------------

    // Methods
    // Update statistics after playing a game
    public void playedGame(boolean win, int total) {
        numGames++;
        if (win)
            wins++;
        totalPoints += total;
        averageScore =  (double) totalPoints/numGames;
        if (total > highestScore)
            highestScore = total;
    }

    // Getters
    public String getName() { return name; }
    public Map<String, String> getNicknames() { return names; }
    public int getnumberOfGames() { return numGames; }
    public int getWins() { return wins; }
    public int getTotalPoints (){return totalPoints;}
    public double getAverageScore (){return averageScore;}
    public int getHighestScore (){return highestScore;}

    // Setters
    public void addNickname(String nn) { names.put(nn, name); }
    public void changeName(String newName) { name = newName; }
    public void setNicknames(Map<String, String> n) { names = (HashMap<String, String>) n; }
    public void setGameScores(int w, int c, int won, int civ, int com, int g, int s) {
        overallWar = w;
        overallCoins = c;
        overallWonder = won;
        overallCivilian = civ;
        overallCommercial = com;
        overallGuilds = g;
        overallScientific    = s;
    }


    // Print player name
    @Override
    public String toString (){return name;}    
}
