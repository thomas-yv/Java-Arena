package cli.menu;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import cli.Interface;
import game.Game.GameData;
import structures.Item;

public class Attic {
    public static Item SearchItem() {
        Item item = null;

        for (int i = 0; i < 1; i++) { // TODO: PUT BACK TO 100 IN PROD
            try {
                Interface.Clear();
                System.out.println(Interface.Center("Vous cherchez dans le grenier et vous tombez sur..."));
                item = GetRandomItem();

                Interface.printTable(List.of(item.Name), 1, false, true);

                if (i >= 80) {
                    Thread.sleep(300);
                } else {
                    Thread.sleep(i * 2);
                }

            } catch (Exception e) {
            }
        }

        return item;

    }

    private static Item GetRandomItem() {
        if (GameData.ItemsData == null || GameData.ItemsData.isEmpty()) {
            try {
                FileReader reader = new FileReader("./src/data/items.json");

                Gson gson = new Gson();
                Type itemListType = new TypeToken<List<Item>>() {
                }.getType();

                List<Item> items = gson.fromJson(reader, itemListType);
                GameData.ItemsData = items;
            } catch (Exception e) {
                System.out.println(e);
                System.out.println("An error occurred while trying to access items data, verify your files.");
                System.exit(0);
            }
        }

        Item item = null;

        double rdm = Math.floor(Math.random() * GameData.ItemsData.size());
        int index = (int) rdm;
        Item foundItem = GameData.ItemsData.get(index);

        try {
            // This will add only correct data for the item, if there it is false or
            // malformed data, it will just exit
            item = new Item(foundItem.Name, foundItem.Type, foundItem.IsUseableOnPlayer, foundItem.IsUseableOnMonster,
                    foundItem.CanCaptureMonsters);
        } catch (Exception e) {
            System.out.println("Incorrect data found in Items.json! Verify files.");
            System.exit(0);
        }

        return item;
    }
}
