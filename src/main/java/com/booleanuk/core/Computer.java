package com.booleanuk.core;

import java.util.ArrayList;

public class Computer {
    public ArrayList<Game> installedGames = new ArrayList<>();
    private PowerSupply powerSupply;

    public Computer(PowerSupply powerSupply) {
        this.powerSupply = powerSupply;
    }

    public Computer(PowerSupply powerSupply, ArrayList<Game> preInstalled) {
        this.powerSupply = powerSupply;
        this.installedGames = preInstalled;
    }

    public void turnOn() {
        this.powerSupply.isOn = true;
    }

    public void installGame(String name) {
        Game game = new Game(name);
        this.installedGames.add(game);
    }

    public String playGame(String name) {
        for (Game g : this.installedGames) {
            if (g.name.equals(name)) {
                return g.start();
            }
        }
        return "Game not installed";
    }
}
