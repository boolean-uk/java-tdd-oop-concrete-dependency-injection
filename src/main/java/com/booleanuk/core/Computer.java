package com.booleanuk.core;

import java.util.ArrayList;

public class Computer {
    private PowerSupply psu;
    private Game game;
    public ArrayList<Game> installedGames = new ArrayList<>();

    public Computer(PowerSupply psu) {
        this.psu = psu;
    }

    public Computer (PowerSupply psu, ArrayList<Game> installedGames) {
        this.psu = psu;
        this.installedGames = installedGames;
    }

    public Computer(PowerSupply psu, Game game) {
        this.psu = psu;
        this.game = game;
    }

    public void turnOn() {
        this.psu.turnOn();
    }

    public void installGame(Game game) {;
        this.installedGames.add(game);
    }

    public String playGame(Game game) {
        for (Game g : this.installedGames) {
            if (g.name.equals(game.getName())) {
                return g.start();
            }
        }

        return "Game not installed";
    }
}