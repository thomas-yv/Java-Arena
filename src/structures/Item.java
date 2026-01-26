package structures;

enum ItemType {
    CONSUMABLE, BOOK, TOOL;
}

public class Item {

    public String Name;
    public ItemType Type;
    public Boolean IsUseableOnPlayer;
    public Boolean IsUseableOnMonster;
    public Boolean CanCaptureMonsters;

    public Item(String name, ItemType type, Boolean isUseableOnPlayer, Boolean isUseableOnMonster,
            Boolean canCaptureMonsters) {
        this.Name = name;
        this.Type = type;
        this.IsUseableOnPlayer = isUseableOnPlayer;
        this.IsUseableOnMonster = isUseableOnMonster;
        this.CanCaptureMonsters = canCaptureMonsters;
    }
}
