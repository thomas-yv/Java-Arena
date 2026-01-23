package game;

import java.io.FileReader;
import java.lang.reflect.Type;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import cli.Interface;
import cli.menu.Menu;
import cli.menu.PlayerMenu;
import structures.Monster;
import structures.Player;

public class Game {

    public class GameData {

        public static Player Player;
        public static List<Monster> MonstersData;
    }

    public static void StartNewGame() {
        Interface.Clear();
        String playerName = PlayerMenu.NewPlayer(null);
        String equipName = PlayerMenu.NameYourEquip(null);

        GameData.Player = new Player(playerName, 100, equipName);
        List<Monster> monsters;

        for (int i = 0; i < 1; i++) { // PUT BACK TO 100 IN PROD
            try {
                Interface.Clear();
                monsters = GenerateRandomMonsters(3, true);

                System.out.println(Interface.Center("%s, voici ton équipe".formatted(playerName)));

                Interface.printTable(Stream
                        .concat(Stream.of("%s :".formatted(equipName)), monsters.stream().map(monster -> monster.Name))
                        .toList(), 1, false, true);

                if (i >= 80) {
                    Thread.sleep(300);
                } else {
                    Thread.sleep(i * 2);
                }

            } catch (Exception e) {
            }
        }

        try {
            Thread.sleep(2000);

            Interface.Clear();
            Menu.WhatToDo(null);
            return;
        } catch (Exception e) {
        }

    }

    private static List<Monster> GenerateRandomMonsters(int numberToGenerate, boolean checkForDuplicate) {
        if (GameData.MonstersData == null || GameData.MonstersData.isEmpty()) {
            try {
                FileReader reader = new FileReader("./src/data/monsters.json");

                Gson gson = new Gson();
                Type monsterListType = new TypeToken<List<Monster>>() {
                }.getType();

                List<Monster> monsters = gson.fromJson(reader, monsterListType);
                GameData.MonstersData = monsters;
            } catch (Exception e) {
                System.out.println("An error occurred while trying to access monsters data, verify your files.");
                System.exit(0);
            }
        }

        if (numberToGenerate <= 0) {
            numberToGenerate = 1;
        }

        if (numberToGenerate > GameData.MonstersData.size()) {
            numberToGenerate = GameData.MonstersData.size();
        }

        List<Monster> monsters = new ArrayList<>();

        for (int i = 0; i < numberToGenerate; i++) {
            double rdm = Math.floor(Math.random() * GameData.MonstersData.size());
            int index = (int) rdm;
            Monster monster = GameData.MonstersData.get(index);

            if (checkForDuplicate) {
                Optional<Monster> monsterFound = monsters.stream().filter(mnst -> mnst.Name.equals(monster.Name))
                        .findFirst();

                if (monsterFound.isEmpty()) {
                    monsters.add(GameData.MonstersData.get(index));
                } else {
                    i--;
                }
            }

        }

        return monsters;
    }
}
