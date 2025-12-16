package com.finocio.principios.solid;

public class Game {

    private int currentLevel;
    private DifficultyLevel difficultyLevel;

    public int levelsLeft() {
        return difficultyLevel.numberOfLevels() - currentLevel;
    }

    }


