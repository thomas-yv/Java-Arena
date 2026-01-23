package cli;

import game.Game;
import game.GameSave;
import java.util.List;
import structures.Save;

public class Menu {

    public static void NewPlayer() {
        Interface.printTable(List.of("Hi, what is your name ?"), 1, true, true);
    }

    public static int LoadASave(
        List<String> listOfSaveNames,
        String pastErrorMsg
    ) {
        Interface.printTable(List.of("JAVA ARENA"), 1, true, true);
        System.out.println();
        System.out.println(Interface.Center("Load a save"));
        System.out.println();
        Interface.printTable(listOfSaveNames, 1, true, true);

        if (Data.sc == null) {
            Interface.InitScanner();
        }

        if (pastErrorMsg != null) {
            System.out.println();
            System.out.println(Interface.Center(pastErrorMsg));
            System.out.println();
        }

        try {
            String input = Data.sc.nextLine();
            int i = Integer.parseInt(input);
            if (i < 0) {
                Interface.Clear();
                return LoadASave(
                    listOfSaveNames,
                    "Input is invalid (cannot be negative)"
                );
            }

            return i;
        } catch (Exception e) {
            Interface.Clear();
            return LoadASave(
                listOfSaveNames,
                "Input is invalid (must be Integer)"
            );
        }
    }

    private static void displayStartupSelectionMenu(String pastErrorMsg) {
        if (pastErrorMsg != null) {
            Interface.printTable(List.of("JAVA ARENA"), 1, true, true);
        }

        List<Save> saves = GameSave.GetSaves();

        Interface.printTable(
            List.of(
                "Menu",
                "",
                "1. %s".formatted(
                    saves.isEmpty() ? "New game" : "Continue game"
                ),
                "2. Exit"
            ),
            1,
            false,
            true
        );

        if (Data.sc == null) {
            Interface.InitScanner();
        }

        if (pastErrorMsg != null) {
            System.out.println();
            System.out.println(Interface.Center(pastErrorMsg));
            System.out.println();
        }

        try {
            String input = Data.sc.nextLine();
            int i = Integer.parseInt(input);

            switch (i) {
                case 1:
                    Interface.Clear();

                    Game.StartNewGame();

                    /*
                    if (saves.isEmpty()) {
                        Game.StartNewGame();
                    } else {
                        GameSave.LoadSave(saves);
                    }
                    */
                    break;
                case 2:
                    Interface.Clear();
                    System.out.println(
                        """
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
                        """
                    );
                    System.out.println("Thank you for playing, goodbye!");
                    System.exit(0);
                    break;
                default:
                    Interface.Clear();
                    displayStartupSelectionMenu(
                        "Input is invalid (out of scope)"
                    );
                    break;
            }
        } catch (Exception e) {
            Interface.Clear();
            displayStartupSelectionMenu("Input is invalid (must be Integer)");
            return;
        }
    }

    public static void Startup() {
        Interface.Clear();
        Interface.printTable(List.of("JAVA ARENA"), 1, true, true);
        System.out.println();
        System.out.println(Interface.Center("Welcome to Java Arena !"));
        System.out.println(
            Interface.Center("The best Arena Game in the world!!!")
        );
        System.out.println();

        displayStartupSelectionMenu(null);
    }
}
