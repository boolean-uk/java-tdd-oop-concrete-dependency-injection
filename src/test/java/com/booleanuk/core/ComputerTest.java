package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class ComputerTest {
    @Test
    public void shouldTurnOn() {
        PowerSupply myPsu = new PowerSupply();
        Computer myPc = new Computer(myPsu);
        myPc.turnOn();

        Assertions.assertTrue(myPsu.isOn);
    }

    @Test
    public void shouldInstallGames() {
        PowerSupply myPsu = new PowerSupply();
        Game game = new Game("Final Fantasy XI");
        Computer myPc = new Computer(myPsu, game);

        myPc.installGame(game);

        Assertions.assertEquals(1, myPc.installedGames.size());
        Assertions.assertEquals("Final Fantasy XI", myPc.installedGames.get(0).name);
    }

    @Test
    public void shouldPlayGames() {
        PowerSupply myPsu = new PowerSupply();
        Game game1 = new Game("Duck Game");
        Game game2 = new Game("Dragon's Dogma: Dark Arisen");
        Game game3 = new Game("Morrowind");
        Computer myPc = new Computer(myPsu);

        myPc.installGame(game1);
        myPc.installGame(game2);

        Assertions.assertEquals("Playing Duck Game", myPc.playGame(game1));
        Assertions.assertEquals("Playing Dragon's Dogma: Dark Arisen", myPc.playGame(game2));
        Assertions.assertEquals("Game not installed", myPc.playGame(game3));
    }

    @Test
    public void canPreinstallGames() {
        PowerSupply myPsu = new PowerSupply();
        ArrayList<Game> preInstalled = new ArrayList<>(){{
            add(new Game("Dwarf Fortress"));
            add(new Game("Baldur's Gate"));
        }};

        Computer myPc = new Computer(myPsu, preInstalled);

        Assertions.assertEquals(2, myPc.installedGames.size());
        Assertions.assertEquals("Dwarf Fortress", myPc.installedGames.get(0).name);
        Assertions.assertEquals("Baldur's Gate", myPc.installedGames.get(1).name);
    }
}
