package com.booleanuk.core;

import java.util.ArrayList;
import java.util.List;

public class Computer {

    private PowerSupply powerSupply;
    public ArrayList<Game> installedGames = new ArrayList<>();


    public Computer(PowerSupply powerSupply){
        this.powerSupply = powerSupply;
    }
    public Computer(PowerSupply powerSupply, ArrayList<Game> installedGames){
        this.powerSupply = powerSupply;
        this.installedGames = installedGames;
    }


    public void turnOn() {
        this.powerSupply.turnOn();
    }

    public void installGame(String title) {
        Game game = new Game(title);
        this.installedGames.add(game);
    }

    public String playGame(String game) {
        for (Game g : this.installedGames) {
            if (g.name.equals(game)) {
                return g.start();
            }
        }

        return "Game not installed";
    }
}
