package structures;

enum MonsterType {
    FIRE, WATER, PLANT;
}

public class Monster {

    public String Name;
    public MonsterType Type;
    public MonsterType Weakness;
    public int Pv;
    public int MaxPv;
    public int AttackPower;

    public Monster(String name, MonsterType type, MonsterType weakness, int pv, int maxPv, int attackPower) {
        this.Name = name;
        this.Type = type;
        this.Weakness = weakness;
        this.Pv = pv;
        this.MaxPv = maxPv;
        this.AttackPower = attackPower;
    }

    public int Attack(Monster enemy) {
        if (enemy.Weakness == this.Type) {
            return this.AttackPower * 2;
        } else {
            return this.AttackPower;
        }
    }
}
