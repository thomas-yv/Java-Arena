package cli.menu;

import java.util.List;

import cli.Interface;
import game.Game;

public class Inventory {
    public static int Open() {
        if (Game.GameData.Player.Inventory.Size() == 0) {
            System.out.println(Interface.Center("Inventaire (%d/%d)".formatted(Game.GameData.Player.Inventory.Size(),
                    Game.GameData.Player.Inventory.Capacity)));
            Interface.printTable(List.of("Vide."), 1, true, true);

            try {
                Thread.sleep(2000);
            } catch (Exception e) {
            }

            return -1;
        }

        return 0;
    }
}
