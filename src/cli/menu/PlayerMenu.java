package cli.menu;

import java.util.List;

import cli.Interface;

public class PlayerMenu {
    public static String NameYourPlayer(String pastErrorMsg) {
        Interface.printTable(List.of("C'est quoi ton nom ?"), 1, true, true);

        if (Interface.Data.sc == null) {
            Interface.InitScanner();
        }

        if (pastErrorMsg != null) {
            System.out.println();
            System.out.println(Interface.Center(pastErrorMsg));
            System.out.println();
        }

        String result = null;

        while (result == null) {
            try {
                String input = Interface.Data.sc.nextLine();
                input = input.trim();

                if (input.isBlank())
                    throw new Exception("Nothing in input.");

                result = input;
            } catch (Exception e) {
                switch (e.getMessage()) {
                case "Nothing in input.":
                    Interface.Clear();
                    result = "";
                    return NameYourPlayer("Tu ne peux mettre un nom vide.");
                default:
                    Interface.Clear();
                    result = "";
                    return NameYourPlayer("Ton nom contient des erreurs.");
                }
            }
        }

        return result;
    }

    public static String NameYourSquad(String pastErrorMsg) {
        Interface.printTable(List.of("Comment tu veux nommer ton équipe ?"), 1, true, true);

        if (Interface.Data.sc == null) {
            Interface.InitScanner();
        }

        if (pastErrorMsg != null) {
            System.out.println();
            System.out.println(Interface.Center(pastErrorMsg));
            System.out.println();
        }

        String result = null;

        while (result == null) {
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
                    result = "";
                    return NameYourSquad("Ton équipe ne peut avoir un nom vide.");
                default:
                    Interface.Clear();
                    result = "";
                    return NameYourSquad("Ton nom d'équipe contient des erreurs.");
                }
            }
        }

        return result;
    }
}
