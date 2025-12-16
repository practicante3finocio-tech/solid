package com.finocio.principios.solid;

public class Player {

    private String playerName;
    private int playerHealth;
    private int playerStamina;

    public boolean isDead(){
        return playerHealth <= 0;
    }

    public void printInfo() {
        System.out.println("Name: " + playerName);
        System.out.println("Health: " + playerHealth + "/100");
        System.out.println("Stamina: " + playerStamina + "/100");
    }

}
