package cli.menu;

import game.Game;
import game.GameSave;
import game.Game.GameData;

import java.util.List;
import cli.Interface;
import structures.Item;
import structures.Save;

public class Menu {

    public static void WhatToDo(String pastErrorMsg) {
        System.out.println(Interface.Center("%s, que souhaites-tu faire ?".formatted(Game.GameData.Player.Name)));

        Interface.printTable(List.of("1. Combattre", "2. Fouiller le grenier (Coût : 10 crédit)",
                "3. Voir l'inventaire", "4. Sauvegarder"), 1, false, true);

        if (Interface.Data.sc == null) {
            Interface.InitScanner();
        }

        if (pastErrorMsg != null) {
            System.out.println();
            System.out.println(Interface.Center(pastErrorMsg));
            System.out.println();
        }

        try {
            String input = Interface.Data.sc.nextLine();
            int i = Integer.parseInt(input);

            switch (i) {
            case 1:
                Interface.Clear();
                System.out.println("ok");
                break;
            case 2:
                Interface.Clear();

                if (Game.GameData.Player.Balance.getAmount() >= 10) {
                    if (Game.GameData.Player.Inventory.Capacity > Game.GameData.Player.Inventory.Size()) {
                        Game.GameData.Player.Balance.remove(10);

                        Item item = Attic.SearchItem();
                        Game.GameData.Player.Inventory.AddItem(item);

                        try {
                            Thread.sleep(2000);
                        } catch (Exception e) {
                        }

                        Interface.Clear();
                        WhatToDo(null);
                    } else {
                        Interface.Clear();
                        WhatToDo("Il n'y a plus de place dans votre inventaire.");
                    }
                } else {
                    Interface.Clear();
                    WhatToDo("Crédit insuffisant.");
                }

                break;
            case 3:
                Interface.Clear();
                Inventory.Open();
                Interface.Clear();

                WhatToDo(pastErrorMsg);
                break;
            case 4:
                Interface.Clear();
                String saveName = GameSave.SaveGame(GameData.currentSaveName, false);

                Interface.Clear();
                WhatToDo("Le jeu a été sauvegardé avec le nom %s".formatted(saveName));
                break;
            default:
                Interface.Clear();
                WhatToDo("Entrée invalide");
                break;
            }
        } catch (Exception e) {
            Interface.Clear();

            System.out.println(e);
            WhatToDo("Entrée invalide (numéro seulement)");
            return;
        }
    }

    private static void DisplayStartupSelectionMenu(String pastErrorMsg) {
        if (pastErrorMsg != null) {
            Interface.printTable(List.of("JAVA ARENA"), 1, true, true);
        }

        List<Save> saves = GameSave.GetSaves();

        Interface.printTable(List.of("1. %s".formatted(saves.isEmpty() ? "New game" : "Continue game"), "2. Exit"), 1,
                false, true);

        if (Interface.Data.sc == null) {
            Interface.InitScanner();
        }

        if (pastErrorMsg != null) {
            System.out.println();
            System.out.println(Interface.Center(pastErrorMsg));
            System.out.println();
        }

        try {
            String input = Interface.Data.sc.nextLine();
            int i = Integer.parseInt(input);

            switch (i) {
            case 1:
                Interface.Clear();

                if (saves.isEmpty()) {
                    Game.StartNewGame();
                } else {
                    int response = GameSave.LoadSave();

                    switch (response) {
                    case -1:
                        Interface.Clear();
                        Game.StartNewGame();
                        break;

                    case 1:
                        Interface.Clear();
                        WhatToDo(null);
                        break;
                    case 0:
                        Interface.Clear();
                        DisplayStartupSelectionMenu(
                                "Impossible de charger cette sauvegarde, la sauvegarde contient une erreur.");
                        break;
                    default:
                        Interface.Clear();
                        // Startup();
                        break;
                    }
                }
                break;
            case 2:
                Interface.Clear();
                System.out.println("""
                        ⠡⣿⡟⢻⢿⡇⠀⠀⡐⢀⠃⠈⠉⣿⡄⣿⡄⢻⣧⠀⢄⠙⣿⣦⡙⢻⡿⢢⡈⠢⣸⠀⠀⠠⠓⠈⣀⣤⣤⣤⣤⢄⡈⠑⢤⠂⢣⡇⢀⠎⠀⢸⣿⡀⠦⠽⠀⣹⣿⠀⡃⢁⢈⠀⡧⠁⣀⡤⠋⢰⣿⠏⠀⢀⠔⠁⠀
                        ⠂⠿⣽⣻⠟⡹⡌⢀⠃⠘⡔⢂⠀⢿⣇⢺⣷⠈⢿⣧⡀⠢⡈⢻⡿⠀⠀⠑⢕⣂⣀⡤⠂⢁⣴⣾⣿⢿⣿⣿⡟⢀⠋⣶⡀⢱⡽⢁⠎⢠⠀⠸⣿⣷⡆⢤⣾⣿⠟⠀⠃⠐⠘⢀⡷⣍⠖⠁⢀⣀⣑⠄⢀⠎⠀⢀⠀
                        ⠀⠀⠒⠒⠈⡐⣹⣼⠀⠆⠐⠀⠃⣾⣿⠘⣿⡦⠈⠛⠉⠉⠛⠢⣄⠑⢄⣴⣿⠃⡔⠁⣴⣿⡿⠟⠛⠛⠛⠛⢧⠈⢆⠙⠿⠋⡠⠊⢀⣼⣦⡀⠈⠛⡇⢸⠋⢁⡠⢎⠸⠜⢀⡜⢿⣷⠀⣴⡙⢗⠒⠚⠻⣄⠉⠁⠀
                        ⠀⠀⠀⠀⠀⡀⣯⣏⠣⡈⠢⡓⡄⢛⢻⢠⠋⠀⡤⠒⡍⢉⡒⢄⠈⣶⣿⣿⠏⠈⢀⣾⣿⠋⠀⣀⣤⣤⣤⠀⠀⣧⣄⣉⣀⣉⡤⢴⠋⡟⢋⡉⢳⣶⡇⢸⢲⠉⢸⢈⣀⣴⡎⢁⠈⣿⣾⣿⡇⢸⡷⣄⠀⠀⠑⠄⡀
                        ⠂⢄⡀⠀⠀⠐⢝⠿⣷⡳⢄⠡⣼⡈⢾⠆⠀⠜⡄⣀⡞⠀⣈⡿⢀⣾⣿⠋⠀⢠⣿⡟⠁⢀⣼⣿⠟⠉⠙⠀⠄⠟⠁⠀⢸⠁⡇⠸⠀⡇⠘⢦⣼⠟⢀⡜⡘⠀⠸⠠⡿⢏⠃⡈⢀⡏⢿⣿⣇⢸⢁⠄⠷⣄⡀⠀⠈
                        ⠀⠀⠈⠒⠤⣀⠀⠑⠒⠒⠊⠡⡈⢷⡌⠇⠀⢏⠉⣿⣷⣤⣀⣤⣾⠟⠁⠈⡠⠟⢻⠠⠁⣞⣛⡻⠧⢀⣠⡠⠊⠀⡊⢀⡏⠘⢀⠆⡼⠑⢤⠄⢤⢴⡋⠔⠀⠀⠁⡜⠂⠅⠈⢀⣾⡷⢉⡄⢠⣉⠣⡌⠔⡡⡹⠢⣀
                        ⠗⠂⣄⠀⠀⠈⡑⡢⠤⡠⢖⠒⠛⠦⡹⣘⣄⠈⠓⠈⠿⠿⠟⠛⠁⠀⡡⠚⢀⠨⡟⠀⢰⣇⡀⠀⠁⡂⠈⠑⠢⡅⠀⡝⠠⠃⠌⢰⢯⠂⢠⠀⠄⡢⠂⠐⠒⠡⣾⣦⣤⠴⠞⣙⡛⢻⣜⣛⣿⣿⠆⢹⠈⡀⢠⠊⣴
                        ⠀⠐⠀⠉⣶⣥⣮⣦⣵⠗⣄⠀⢄⠀⠘⡀⠙⡗⠦⢤⣀⣄⣠⣤⡴⠊⢠⢂⠥⢒⣷⢠⠘⣧⣤⣍⣐⠀⠁⠠⡀⢨⠟⡐⢁⠄⣠⣿⢎⡇⠀⠀⡜⠀⣠⣴⣶⡀⠈⣧⣂⡁⢐⠂⠉⠻⡀⣿⣿⣿⢸⠈⢠⠁⡃⠸⠁
                        ⠂⣒⠒⢺⣿⣿⣿⣿⠏⠀⠟⢱⢠⣑⠀⠀⡉⠀⠀⠀⠈⠛⠿⡿⠁⡐⢁⢂⣴⡿⢿⣌⣆⠘⠿⣿⣿⣿⣦⡤⠘⡁⢊⠀⢁⡴⠳⠒⠊⠀⠌⠐⢣⠀⠹⣟⡾⠇⠀⣼⣿⣿⠄⢣⠈⠂⢱⣿⣿⣿⡏⢰⠘⡄⡅⢃⠠
                        ⠀⢹⠃⢠⣿⣿⣿⣯⠀⡄⣮⠒⠚⢡⣽⢢⣤⠁⠂⠀⣤⢠⣤⠃⢰⠁⣶⠋⡌⠐⡅⠙⣤⡟⣦⠀⠈⠁⠀⠀⠁⠀⠁⡔⢻⠀⠀⠀⠐⠁⠈⠀⣧⠁⠀⠀⠀⠀⢪⣾⣿⡟⠀⣼⢠⠒⠒⠛⣿⣿⠀⣾⠀⠐⠈⣬⢣
                        ⠒⠁⠀⠾⠿⣷⣾⡿⣿⠍⢀⣔⡶⡄⠘⠼⠋⡏⢹⡖⣢⣤⠎⠠⠃⡼⡐⢂⠜⢀⠜⢢⠊⢣⠋⣣⡀⠐⠂⣁⣠⣔⠉⠀⠀⣗⠒⢒⠈⠔⣠⣴⡟⢷⠦⣤⡏⢀⣀⠈⠻⡅⢠⢛⠀⢴⣩⡶⠜⣁⠞⣿⣧⣄⠀⠂⠩
                        ⡖⠀⢀⣤⣄⡀⠹⣶⡿⠀⡾⣍⣦⣀⡜⠐⡄⡇⠈⠀⡸⠃⡠⠃⢸⠗⠙⡠⠪⡀⠑⣄⠝⡄⠛⡼⣿⢿⡿⠿⢿⣻⠀⠀⠀⡏⢹⣿⣿⣿⣿⣧⡀⠀⠰⣿⡇⢺⠛⠹⡄⠸⠁⠀⡓⢤⢤⢴⣾⠉⣾⣿⣛⠄⡹⠑⢒
                        ⡇⠀⠏⠀⢹⢳⠀⡛⢸⡀⠡⠻⣿⣷⣧⣄⣠⣥⡢⠊⢀⠈⡀⠀⣼⣉⢦⠔⢄⠐⠖⠈⠆⠨⢎⢰⣿⣽⣚⣳⣳⠏⠀⡄⢠⠃⢸⢛⠿⠈⠁⡿⠧⠟⠛⠉⢳⡈⢧⠖⢳⠀⡆⠔⢀⠞⠌⢸⡿⠀⠿⣟⡯⣃⠁⠀⣸
                        ⣿⣤⣀⠤⢊⢾⠃⡇⡆⠱⠀⠀⠂⠈⡉⠉⢉⠀⠔⢀⡠⠊⣀⠾⢅⠣⣤⠓⣅⠱⢈⡡⢊⠱⡀⠞⠉⣻⢡⡵⠋⢀⠎⢀⠎⢀⠿⣬⠼⠢⠋⠉⠒⠦⡤⠔⠊⠑⣄⠱⣼⠀⣇⠴⢃⠜⢀⠞⢁⡜⢀⣜⣜⡼⠀⠀⣿
                        ⣿⡿⠋⡰⠃⠂⡠⠹⡇⠀⠈⣷⠤⣀⠀⢀⠀⠒⣈⡁⢴⣎⠹⣧⡀⠠⡈⠓⡤⣟⣢⣔⡦⠊⠀⡠⠖⠉⠣⣀⠔⠁⡠⠂⢀⠖⡼⠁⣠⠎⠉⠉⠲⣄⠈⢢⠄⠒⠉⢳⠏⢀⡛⠓⠛⢉⣀⠴⠆⠀⠫⢊⢌⢣⠀⢠⣿
                        ⠁⠀⠊⡎⠠⠊⡠⠞⠓⣄⠀⣿⠀⣿⠈⣿⠉⣿⡀⢀⠀⢻⣆⠹⠷⠀⡠⠋⣠⣿⣿⡿⢓⣶⠉⠠⣶⡆⢀⡵⡔⠊⢀⠔⠉⡹⣇⠀⣧⣤⣀⣀⣀⣨⣧⠀⢳⠚⢉⠝⢀⡾⠊⠀⠉⢠⠋⣦⡌⡄⡐⠁⢠⠈⣇⠼⠛
                        ⠀⠀⠀⢀⡠⠊⢀⡠⠖⠉⠢⡎⠀⠿⠀⢿⡄⢹⡇⠈⡄⣨⢽⣤⢤⡋⣠⣾⣿⣿⠟⡔⡡⠊⣙⢆⡨⠴⠑⠀⡈⣆⠁⣠⣎⡁⠘⣆⠈⠳⢤⣀⣀⠀⣀⡇⠸⡞⠁⡠⠁⠀⠀⢀⡴⠋⡄⢿⠇⠐⠑⠒⡅⠀⢓⠂⠀
                        ⢈⣤⡶⠁⡀⠖⠁⠀⠀⢀⠔⠁⡍⠓⠢⢼⠤⣤⣧⠊⠀⠀⢀⡀⠑⡜⣿⣿⣿⢏⠊⠎⠠⢊⡠⠊⠝⣆⢂⡢⠊⠈⢿⣿⣿⣿⠟⢩⠓⠦⣀⡀⠉⠉⠉⡐⢸⠖⠁⡠⠀⢀⡴⢋⣶⣷⢸⢀⣄⠀⡠⢲⠁⠀⢸⠄⠐
                        ⡁⡏⢀⠊⡀⠂⠀⠀⣠⡎⠌⡴⠌⢈⠵⡜⡄⠹⡇⠀⠻⡀⢠⠃⠀⠠⡽⢫⡏⠄⡎⠀⡰⠃⢀⠔⠁⣠⣽⣦⡀⠀⡠⢻⣿⠏⡊⢘⠒⠂⠀⠀⠀⠉⢠⠇⡜⠊⣁⡤⠚⠹⠀⠘⠟⠃⡸⣮⣿⠏⠅⠜⠀⠀⢸⢹⠙
                        ⠁⢹⢁⠊⠀⢀⣴⢏⢢⡰⡐⠈⠒⠉⢁⠴⡘⡀⠙⡀⠀⠙⠋⠀⢀⠷⠗⠚⡇⢸⠀⠘⠀⢠⠊⢠⣾⣿⣿⠇⠀⠗⢎⡀⠘⠆⢁⢰⣦⣤⣤⣤⣤⡴⢃⣼⣿⡏⠀⡀⠀⡗⠀⢀⠀⠫⣻⢟⠁⠀⠀⣰⣿⡆⡼⠼⢀
                        ⠆⠸⡡⢀⣴⢩⣼⠆⠀⠈⡎⣖⣦⡤⣶⣾⠙⣌⠢⠀⠁⠒⠲⠮⠥⠔⠒⠊⢱⡸⡀⠄⠀⢸⠀⣾⣿⡿⠛⠢⡌⢀⠎⢸⢢⠼⡊⠦⢙⡻⠿⠟⢉⣴⣾⣿⠟⠀⡴⠁⡼⠁⡠⠋⠂⡜⠀⡕⣕⣤⠀⢿⠟⢀⡇⠀⡨
                        ⡀⠀⢧⠋⣴⣷⣾⠂⢀⠃⢇⠹⡿⣻⣛⡟⠀⢈⠑⢦⣀⠐⠂⠠⠤⠤⢤⠛⢎⢱⣧⠰⡀⠸⡀⠹⣿⣇⠀⡆⢸⡌⠀⡸⣄⠑⠠⠬⢁⠀⠉⠉⠳⡌⢿⣿⡤⠊⢀⠞⠀⠫⣢⣂⠎⠀⢮⠊⠀⢠⢀⠂⠀⡼⠖⠂⢱
                        ⢣⠀⠘⣿⣿⣿⣿⣜⣌⡀⠢⠢⢀⠀⢀⠠⠊⢀⡳⢜⣛⣛⣛⢳⣷⠾⠛⠀⠈⠛⠻⢷⣔⣄⡙⣄⡈⠉⠉⢀⣼⡉⠙⢄⣼⣭⣙⣡⡓⡌⢂⠀⢀⢇⣯⣎⣠⠖⠁⠀⡿⠃⠔⡹⢦⠊⠸⣄⠔⢁⠀⠀⡜⣧⠘⡄⠀
                        ⠀⢃⠀⣹⠟⠉⠀⠀⠠⠈⠑⡀⠈⢠⡍⠀⡴⡩⠊⠀⠣⠐⠄⡉⠢⣄⠀⠀⠀⠀⢴⠛⠛⠛⠿⣿⣿⣿⣿⣿⣿⣿⣄⠘⣏⣉⣀⣤⣽⡇⡞⠀⡎⢼⣿⣏⡀⠀⠀⣠⠔⠁⡃⢀⠜⠀⠬⡢⣔⠁⢀⡼⣰⠏⣆⠈⡀
                        ⠄⢀⡟⠁⡠⢶⣷⣶⣄⠈⠂⢸⡬⠭⣤⡼⢰⠁⠀⠀⠀⠈⠢⢄⠀⡛⠀⣰⠶⣄⡈⣶⣶⣦⡀⠀⠙⣿⣿⡟⠋⠁⠈⠙⢿⠉⠛⠛⣻⠰⠀⠀⠘⠌⠓⠻⠿⠿⠛⠤⠤⢎⠉⠠⠊⠀⡠⠊⠔⠊⡏⠀⡏⢰⢈⢣⠐
                        ⡈⡎⠀⣼⡥⠬⣽⣿⣿⠀⠀⢸⡇⠓⣶⡇⢸⠀⠀⢰⢅⠒⢤⠀⠀⠑⠉⠏⠆⡆⢹⣿⣿⣿⣿⡄⢂⠸⣿⡃⠠⠛⡝⡆⠀⠻⣿⣿⣧⠠⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠢⡘⢆⠔⠁⠀⣅⢀⣠⡧⢦⠁⡎⠈⠸⣳
                        ⣿⡅⠀⠘⠂⠀⣸⠈⢻⠀⠀⣸⠁⢠⣿⡿⢠⠀⠀⠤⡒⡝⠈⠀⠀⢀⠜⡸⠀⢧⠈⠻⣿⣿⣽⡇⢸⠀⣿⡿⠒⠒⢡⠃⠀⡴⢄⡀⠀⠱⣬⣀⣀⣠⠤⠤⠬⡐⢄⠀⠀⠀⢱⢘⣀⡴⢋⣻⣿⣿⣿⠾⠀⡇⠀⡇⣿
                        ⣿⣷⣤⣤⠤⡊⠈⢢⡟⠀⢠⣧⣀⣿⡿⠣⢊⢐⡼⣵⣮⠀⠀⡠⠂⣡⣾⣇⠀⠈⠳⣄⡀⠭⢭⠇⡸⠀⡯⠔⣠⠜⠁⠀⣴⣷⣤⡀⠁⠒⠤⣉⠛⢛⠋⣽⣿⣾⡄⠆⠀⠀⠸⠘⠋⡉⢀⡏⢏⠩⠑⣾⡇⢃⠀⠇⢹
                        ⠙⢿⣿⣿⣷⢄⣰⠎⠀⣰⠯⣀⡽⣡⠊⠀⢾⢟⢜⢮⡷⡂⢰⢠⣾⡿⠋⠉⡳⣄⠀⠄⣉⡹⠋⢠⠃⡸⠉⡉⠄⢀⡠⣾⣦⡉⠻⢿⣷⣦⠀⠀⢨⠇⣸⣿⠿⠟⢃⡠⠀⠀⠈⠀⢠⠃⡼⠀⡎⡰⢁⣧⣽⡄⡀⠈⠄
                        ⠃⢄⣀⣀⡤⠟⠀⢀⡼⠃⡀⢸⠀⠃⠀⠀⢘⢟⠿⣟⡠⠃⢸⢸⠟⠀⠀⠜⠀⢸⠛⣤⠜⠀⡠⠃⣠⢛⣀⡠⠤⣿⣄⠘⢿⣿⣄⠀⠘⠃⠣⢤⠃⠸⡿⡀⠠⡘⠃⠀⠀⠀⠀⠀⡟⢠⡇⢣⠧⡜⠻⡘⢿⡘⡜⢄⠀
                        ⢀⣀⣀⣀⣀⡤⡴⣛⠿⣷⣤⣽⠀⡀⠀⢀⢏⠪⡩⠀⠀⠀⢸⢸⠤⠤⠮⠤⠐⠒⠉⣀⠄⠊⣠⠜⣿⡇⠸⣿⡄⠘⣿⣦⡀⠙⢿⢇⠀⠀⡤⢋⣴⣁⢹⣽⢲⢌⡐⢄⠀⠀⠀⠰⢀⡆⢸⣟⡡⢃⠐⠊⠂⢑⠋⠑⠤
                        ⠀⡃⢰⠪⡛⠷⡵⠛⠚⠓⢽⡻⣆⠑⢤⢼⡣⠭⠁⠀⠀⡠⢃⠖⠀⠀⠀⠐⠀⠈⣁⡠⠔⢺⣿⠀⣿⣇⠀⢻⣷⡀⠈⠿⢗⠀⠀⢀⠵⡊⣠⢎⢈⠑⠀⢈⡿⣾⡝⡦⣌⠂⢤⠃⣜⢡⡏⠉⠲⡁⠀⠀⡠⡎⠘⡀⢀
                        ⢀⡁⠘⠦⣄⠎⠀⢀⣜⠳⠆⠹⡜⡷⡾⣑⡝⠇⠀⠀⣊⣤⣿⣶⣶⣶⠲⣶⣮⣉⢁⠃⠀⢸⠛⠀⠿⡿⠀⠘⠛⡃⠀⠀⣈⡦⠒⢁⣤⢛⢌⡈⠘⠀⡰⠋⢈⠄⣹⠳⣧⢻⠦⡴⡈⡼⠈⢄⠀⠘⡄⢈⣠⠻⠀⠁⠀
                        ⠀⠁⡦⡠⠚⠀⠀⣾⣾⠂⠀⠀⣿⡜⢵⣞⡌⢻⣿⡿⠁⢻⣿⣿⣿⡇⠀⠙⢿⡏⢉⠐⢲⣼⣤⣤⠤⡥⠤⠤⠄⠓⢂⣉⠤⣶⣊⠉⠀⠀⠈⡈⠀⡼⠃⣩⡉⢺⣿⡄⠘⠿⠾⣵⣼⠀⡆⠐⠀⠀⣿⡿⠁⠀⠇⠀⠁
                        ⠀⠪⡀⢄⣀⣣⡀⠛⠇⠀⢀⠜⣧⢍⣎⡎⢷⠀⠻⠇⣰⡄⠹⣿⡿⠀⡼⢧⡈⠀⢸⢳⡄⠙⢿⣿⠀⡷⣶⡒⢾⣿⠟⠹⣄⠐⢄⠉⢲⣤⡀⠀⡜⡇⢸⣴⠃⢸⡿⢿⣦⣤⣤⣾⠏⠀⠁⠐⠀⠀⡿⠃⢀⠈⠦⠀⢠
                        ⣑⢦⢄⣐⠀⠠⢈⣁⠖⢒⡉⣹⢓⠈⢶⡤⠈⣳⡀⢠⣓⠻⣄⠘⠃⢸⣅⠀⠹⣆⡟⠄⠹⣦⡀⠻⠀⢃⠈⠣⡘⠁⠄⢀⠜⣦⠀⢂⠀⠱⡻⢶⣡⡇⢸⠃⡰⣿⣤⣴⣿⡿⠟⠋⡠⠀⠐⠁⠀⡠⢷⢀⡀⠁⠨⠀⢀
                        ⠁⡡⠊⠀⠑⠢⡔⠁⠠⢡⣮⢣⡏⡞⣜⠋⠀⠛⠻⠟⢃⣜⠛⢆⢀⣏⠛⢷⣦⣌⠑⠨⢆⠘⢻⢦⡀⢸⣷⡄⠉⠆⣠⢊⡴⢞⣆⠈⠆⠀⢣⣾⣿⠇⢸⢜⣖⠒⠒⡂⠤⡄⠀⡀⠀⢀⠐⢀⠔⠁⡸⠀⠨⡈⠀⡄⠙
                        ⠜⠀⠀⠀⠀⡘⠀⠀⢃⠸⡎⠟⣼⢱⣳⡿⠗⠒⡠⣾⣍⠻⣷⣌⠞⠻⣷⣤⠝⠉⣉⡉⠒⢬⣋⠤⠓⣞⠉⠩⠭⠍⢑⠛⠦⡠⢚⡄⠘⠀⠈⡿⢁⣤⠼⠊⠚⠤⣄⠀⡀⠈⠣⡔⢊⡡⠐⠁⠀⣰⣧⣤⣈⣠⠊⠀⢀
                        ⠀⢀⣢⣔⡢⠁⠀⠀⠁⠦⣑⣀⢀⣉⣁⣤⢰⣎⠑⡈⢿⣦⡈⠻⣷⣄⢨⠃⢀⢀⣙⢔⣢⠈⡆⠂⢉⠀⠀⠀⠠⠄⣀⠈⠒⢌⠻⣧⠀⡆⠞⢀⣾⠃⠔⣶⢶⣦⡀⠑⡉⡅⢠⠸⡥⢀⡈⠄⢊⠇⣿⣿⡟⠁⠀⡠⠋
                        """);
                System.out.println("Merci d'avoir joué, bisous");
                System.exit(0);
                break;
            default:
                Interface.Clear();
                DisplayStartupSelectionMenu("Entrée invalide");
                break;
            }
        } catch (Exception e) {
            Interface.Clear();
            DisplayStartupSelectionMenu("Entrée invalide (numéro seulement)");
            return;
        }

        return;
    }

    public static void Startup() {
        Interface.Clear();
        Interface.printTable(List.of("JAVA ARENA"), 1, true, true);
        System.out.println();
        System.out.println(Interface.Center("Welcome to Java Arena !"));
        System.out.println(Interface.Center("The best Arena Game in the world!!!"));
        System.out.println();

        DisplayStartupSelectionMenu(null);
    }
}
