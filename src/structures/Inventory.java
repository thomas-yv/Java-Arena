package structures;

import java.util.List;

public class Inventory {

    public int Capacity;
    private List<Item> Items;

    public Inventory(int capacity, List<Item> items) {
        this.Capacity = capacity;
        this.Items = items;
    }

    public int Size() {
        return this.Items.size();
    }

    public void AddItem(Item item) {
        Items.add(item);
    }

    public void RemoveItem(int index) {
        Items.remove(index);
    }

    public void SetItems(List<Item> items) {
        this.Items = items;
    }

    public List<Item> GetContent() {
        return Items;
    }
}
