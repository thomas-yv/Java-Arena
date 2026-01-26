package cli.menu;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import cli.Interface;
import game.Game;
import game.Game.GameData;
import structures.Monster;

public class Squad {
    public static List<Monster> Pick() {
        List<Monster> monsters = new ArrayList<>();

        for (int i = 0; i < 1; i++) { // TODO: PUT BACK TO 100 IN PROD
            try {
                Interface.Clear();
                monsters = GenerateRandomMonsters(3, true);

                System.out.println(Interface.Center("%s, voici ton équipe".formatted(Game.GameData.Player.Name)));

                Interface.printTable(Stream.concat(Stream.of("%s :".formatted(Game.GameData.Player.SquadName)),
                        monsters.stream().map(monster -> monster.Name)).toList(), 1, false, true);

                if (i >= 80) {
                    Thread.sleep(300);
                } else {
                    Thread.sleep(i * 2);
                }

            } catch (Exception e) {
            }
        }

        return monsters;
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
                    // This will add only correct data to the squad, if there it is false or
                    // malformed data, it will just exit
                    try {
                        Monster parsedMonsterData = new Monster(monster.Name, monster.Type, monster.Weakness,
                                monster.Pv, monster.MaxPv, monster.AttackPower);
                        monsters.add(parsedMonsterData);
                    } catch (Exception e) {
                        System.out.println("Incorrect data found in Monsters.json! Verify files.");
                        System.exit(0);
                    }
                } else {
                    i--;
                }
            }

        }

        return monsters;
    }
}
