class MonsterType {

    static final String Fire = "fire";
    static final String Water = "water";
    static final String Plant = "plant";
}

public class Monster {

    String Name;
    MonsterType Type;
    MonsterType Weakness;
    int Pv;
    int MaxPv;
    int AttackPower;

    private Monster(
        String name,
        MonsterType type,
        MonsterType weakness,
        int pv,
        int maxPv,
        int attackPower
    ) {
        this.Name = name;
        this.Type = type;
        this.Weakness = weakness;
        this.Pv = pv;
        this.MaxPv = maxPv;
        this.AttackPower = attackPower;
    }
}
