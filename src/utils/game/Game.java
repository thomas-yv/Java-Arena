package game;

import cli.Interface;
import cli.Menu;
import structures.Player;

class GameData {

    Player player;
}

public class Game {

    public static void StartNewGame() {
        Interface.Clear();
        Menu.NewPlayer();
    }
}
