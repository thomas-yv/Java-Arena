package game;

import java.util.List;
import cli.Interface;
import cli.menu.Menu;
import cli.menu.PlayerMenu;
import cli.menu.Squad;
import structures.Item;
import structures.Monster;
import structures.Player;

public class Game {

    public class GameData {

        public static Player Player;
        public static List<Monster> MonstersData;
        public static List<Item> ItemsData;
        public static String currentSaveName;
    }

    public static void StartNewGame() {
        Interface.Clear();
        String playerName = PlayerMenu.NameYourPlayer(null);
        String equipName = PlayerMenu.NameYourSquad(null);

        GameData.Player = new Player(playerName, 100, equipName);
        GameData.Player.Squad.set(Squad.Pick());

        try {
            Thread.sleep(2000);

            String saveName = GameSave.SaveGame("Auto", true);
            GameData.currentSaveName = saveName;

            Interface.Clear();
            Menu.WhatToDo(null);
            return;
        } catch (Exception e) {
        }

    }
}
