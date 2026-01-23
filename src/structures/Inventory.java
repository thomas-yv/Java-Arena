package structures;

import java.util.List;

public class Inventory {

    public int Capacity;
    public List<Item> Items;

    public Inventory(int capacity, List<Item> items) {
        this.Capacity = capacity;
        this.Items = items;
    }
}
