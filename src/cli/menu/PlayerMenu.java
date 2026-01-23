package cli.menu;

import java.util.List;

import cli.Interface;

public class PlayerMenu {
    public static String NewPlayer(String pastErrorMsg) {
        Interface.printTable(List.of("C'est quoi ton nom ?"), 1, true, true);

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
            input = input.trim();

            if (input.isBlank())
                throw new Exception("Nothing in input.");

            return input;
        } catch (Exception e) {
            switch (e.getMessage()) {
            case "Nothing in input.":
                Interface.Clear();
                NewPlayer(e.getMessage());
                break;
            default:
                Interface.Clear();
                NewPlayer("Your input contains errors.");
                break;
            }
        }

        return "Pablo";
    }

    public static String NameYourEquip(String pastErrorMsg) {
        Interface.printTable(List.of("Comment tu veux nommer ton équipe ?"), 1, true, true);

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
            input = input.trim();

            if (input.isBlank())
                throw new Exception("Nothing in input.");

            return input;
        } catch (Exception e) {
            switch (e.getMessage()) {
            case "Nothing in input.":
                Interface.Clear();
                NewPlayer(e.getMessage());
                break;
            default:
                Interface.Clear();
                NewPlayer("Your input contains errors.");
                break;
            }
        }

        return "Mon équipe trop swag";

    }
}
