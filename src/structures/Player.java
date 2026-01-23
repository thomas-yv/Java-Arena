package structures;

import java.util.List;

public class Player {

    public String Name;
    public int Balance;
    public Inventory Inventory;
    public List<Monster> Monsters;

    public Player(int balance, Inventory inventory, List<Monster> monsters) {
        this.Balance = balance;
        this.Inventory = inventory;
        this.Monsters = monsters;
    }
}
