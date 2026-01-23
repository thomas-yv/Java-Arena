package cli.menu;

import java.util.List;

import cli.Interface;

public class SavesMenu {
    public static int LoadASave(List<String> listOfSaveNames, String pastErrorMsg) {
        Interface.printTable(List.of("JAVA ARENA"), 1, true, true);
        System.out.println();
        System.out.println(Interface.Center("Load a save"));
        System.out.println();
        Interface.printTable(listOfSaveNames, 1, true, true);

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
            if (i < 0) {
                Interface.Clear();
                return LoadASave(listOfSaveNames, "Input is invalid (cannot be negative)");
            }

            return i;
        } catch (Exception e) {
            Interface.Clear();
            return LoadASave(listOfSaveNames, "Input is invalid (must be Integer)");
        }
    }
}
