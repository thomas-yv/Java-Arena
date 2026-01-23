package structures;

class ItemType {

    static final String Consumable = "CONSUMABLE";
    static final String Book = "BOOK";
    static final String Tool = "TOOL";
}

public class Item {

    public String Name;
    public ItemType Type;
    public Boolean IsUseableOnPlayer;
    public Boolean IsUseableOnMonster;
    public Boolean CanCaptureMonsters;

    private Item(
        String name,
        ItemType type,
        Boolean isUseableOnPlayer,
        Boolean isUseableOnMonster,
        Boolean canCaptureMonsters
    ) {
        this.Name = name;
        this.Type = type;
        this.IsUseableOnPlayer = isUseableOnPlayer;
        this.IsUseableOnMonster = isUseableOnMonster;
        this.CanCaptureMonsters = canCaptureMonsters;
    }
}
