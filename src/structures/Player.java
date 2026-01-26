package structures;

import java.util.List;

public class Player extends Inventory {

    public String Name;
    public Balance Balance;
    public Inventory Inventory;
    public String SquadName;
    public Squad Squad;

    public class Balance {
        private int value;

        public Balance(int value) {
            this.value = value;
        }

        public void set(int amount) {
            this.value = amount;
        }

        public void add(int amount) {
            this.value += amount;
        }

        public boolean remove(int amount) {
            if (this.value < amount) {
                return false;
            }

            this.value -= amount;
            return true;
        }

        public int getAmount() {
            return value;
        }
    }

    public class Squad {
        private List<Monster> monsterSquadList;

        public Squad(List<Monster> monsterSquad) {
            this.monsterSquadList = monsterSquad;
        }

        public void set(List<Monster> monsterSquad) {
            this.monsterSquadList = monsterSquad;
        }

        public void add(Monster monster) {
            this.monsterSquadList.add(monster);
        }

        public void remove(int index) {
            this.monsterSquadList.remove(index);
        }

        public List<Monster> get() {
            return this.monsterSquadList;
        }

    }

    public Player(String name, int balanceAmount, String squadName) {
        // Init inventory
        super(30, null);

        this.Name = name;
        this.SquadName = squadName;
        this.Balance = new Balance(balanceAmount);
        this.Squad = new Squad(null);
    }
}
