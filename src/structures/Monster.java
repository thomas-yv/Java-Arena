package structures;

class MonsterType {

    static final String Fire = "FIRE";
    static final String Water = "WATER";
    static final String Plant = "PLANT";
}

public class Monster {

    public String Name;
    public MonsterType Type;
    public MonsterType Weakness;
    public int Pv;
    public int MaxPv;
    public int AttackPower;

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
