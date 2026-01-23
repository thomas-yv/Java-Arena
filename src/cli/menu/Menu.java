package cli.menu;

import game.Game;
import game.GameSave;
import java.util.List;
import cli.Interface;
import structures.Save;

public class Menu {

    public static void WhatToDo(String pastErrorMsg) {
        System.out.println(Interface.Center("%s, que souhaites-tu faire ?".formatted(Game.GameData.Player.Name)));

        Interface.printTable(List.of("1. Combattre", "2. Fouiller le grenier", "3. Sauvegarder"), 1, false, true);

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
                System.out.println("ok");
                break;
            case 3:
                Interface.Clear();
                System.out.println("ok");
                break;
            default:
                Interface.Clear();
                WhatToDo("Input is invalid (out of scope)");
                break;
            }
        } catch (Exception e) {
            Interface.Clear();
            WhatToDo("Input is invalid (must be Integer)");
            return;
        }
    }

    private static void displayStartupSelectionMenu(String pastErrorMsg) {
        if (pastErrorMsg != null) {
            Interface.printTable(List.of("JAVA ARENA"), 1, true, true);
        }

        List<Save> saves = GameSave.GetSaves();

        Interface.printTable(
                List.of("Menu", "", "1. %s".formatted(saves.isEmpty() ? "New game" : "Continue game"), "2. Exit"), 1,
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

                Game.StartNewGame();

                /*
                 * if (saves.isEmpty()) { Game.StartNewGame(); } else {
                 * GameSave.LoadSave(saves); }
                 */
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
                System.out.println("Thank you for playing, goodbye!");
                System.exit(0);
                break;
            default:
                Interface.Clear();
                displayStartupSelectionMenu("Input is invalid (out of scope)");
                break;
            }
        } catch (Exception e) {
            Interface.Clear();
            displayStartupSelectionMenu("Input is invalid (must be Integer)");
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

        displayStartupSelectionMenu(null);
    }
}
