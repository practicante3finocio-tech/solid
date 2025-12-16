package com.finocio.principios.solid;

public class Game {

    private int currentLevel;
    private DifficultyLevel difficultyLevel;
    private String playerName;
    private int playerHealth;
    private int playerStamina;

    public int levelsLeft() {
        return difficultyLevel.numberOfLevels() - currentLevel;
    }

    public boolean isPlayerDead(){
        return playerHealth <= 0;
    }

    public void printPlayer(){
        System.out.println("Name: " + playerName);
        System.out.println("Health: " + playerHealth + "/100");
        System.out.println("Stamina: " + playerStamina + "/100");
    }

}
