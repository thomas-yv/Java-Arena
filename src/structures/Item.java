class ItemType {

    static final String Consumable = "consumable";
    static final String Book = "book";
    static final String Tool = "tool";
}

public class Item {

    String Name;
    ItemType Type;
    Boolean IsUseableOnPlayer;
    Boolean IsUseableOnMonster;
    Boolean CanCaptureMonsters;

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
