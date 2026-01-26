package game;

import cli.menu.SavesMenu;
import game.Game.GameData;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import structures.Item;
import structures.Monster;
import structures.Player;
import structures.Save;

class SaveStructure {
    String PlayerName;
    int PlayerBalance;
    String SquadName;
    String SquadDataEncoded;
    SquadSave SquadData;
    String InventoryEncoded;
    InventorySave Inventory;

    public SaveStructure(String playerName, int playerBalance, String squadName, String squadDataEncoded,
            String inventoryEncoded) {
        this.PlayerName = playerName;
        this.PlayerBalance = playerBalance;
        this.SquadName = squadName;
        this.SquadDataEncoded = squadDataEncoded;
        this.InventoryEncoded = inventoryEncoded;
    }
}

// Wrapper for squad list in save
class SquadSave {
    List<Monster> monsterSquadList;
}

// Wrapper for inventory in save
class InventorySave {
    int Capacity;
    List<Item> Items;
}

public class GameSave {

    private static class SaveData {
        public static String DateTimeFormat = "ddMMyyyy-HHmmss";
    }

    public static int LoadSave() {
        List<Save> saves = GetSaves();
        List<String> listOfSaveNames = new ArrayList<>();

        for (int i = 0; i < saves.size(); i++) {
            Save save = saves.get(i);
            listOfSaveNames.add("%d. %s - %s".formatted(i + 1, save.Name, save.SavedWhen));
        }

        listOfSaveNames.add("%d. New game".formatted(saves.size() + 1));

        int saveIndexToLoad = SavesMenu.LoadASave(listOfSaveNames, null);

        // Send -1 if user selected new game
        if (saveIndexToLoad == -1)
            return saveIndexToLoad;

        try {
            Save selectedSave = saves.get(saveIndexToLoad);
            SaveStructure save = GetSaveData(selectedSave.Path);

            Game.GameData.Player = new Player(save.PlayerName, save.PlayerBalance, save.SquadName);
            Game.GameData.Player.Squad.set(save.SquadData.monsterSquadList);
            Game.GameData.Player.Inventory.Capacity = save.Inventory.Capacity;
            Game.GameData.Player.Inventory.SetItems(save.Inventory.Items);
            GameData.currentSaveName = selectedSave.FullName;

            return 1;
        } catch (Exception e) {
            return 0;
        }
    }

    private static SaveStructure GetSaveData(String localSavePath) throws Exception {
        List<String> rows = new ArrayList<>();

        Path file = Paths.get(localSavePath);

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                // split CSV line
                rows.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (rows.size() > 1) {
            return DecodeSaveData(rows.get(1));
        } else {
            throw new Exception("Unable to load save, data is missing.");
        }
    }

    private static SaveStructure DecodeSaveData(String csvLine) throws Exception {
        try {
            String[] parts = csvLine.split(",", -1);

            SaveStructure saveData = new SaveStructure(parts[0], Integer.parseInt(parts[1]), parts[2],
                    new String(Base64.getDecoder().decode(parts[3]), StandardCharsets.UTF_8),
                    new String(Base64.getDecoder().decode(parts[5]), StandardCharsets.UTF_8));

            // Set decoded data into the structure
            saveData.SquadData = Formatters.gson.fromJson(saveData.SquadDataEncoded, SquadSave.class);
            saveData.Inventory = Formatters.gson.fromJson(saveData.InventoryEncoded, InventorySave.class);

            return saveData;
        } catch (Exception e) {
            throw new Exception("An error has occured when trying to parse save data. E: %s".formatted(e.getMessage()));
        }
    }

    public static List<Save> GetSaves() {
        List<Save> saves = new ArrayList<>();

        try {
            File folder = new File("./saves");
            File[] listOfFiles = folder.listFiles();

            if (listOfFiles == null || listOfFiles.length == 0) {
                throw new Exception("No file found.");
            }

            for (File file : listOfFiles) {
                if (file.isFile() && file.getName().endsWith(".csv")) {
                    String[] splittedSaveFile = file.getName().split(".csv");
                    String fileName = splittedSaveFile[0];
                    String[] splittedFileName = fileName.split("-");
                    String saveName = splittedFileName[0], saveDate = splittedFileName[1],
                            saveTime = splittedFileName[2];

                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(SaveData.DateTimeFormat);

                    try {
                        LocalDateTime dateTime = LocalDateTime.parse(String.join("-", saveDate, saveTime), formatter);

                        int day = dateTime.getDayOfMonth();
                        int month = dateTime.getMonthValue();
                        int year = dateTime.getYear();
                        int hour = dateTime.getHour();
                        int minute = dateTime.getMinute();
                        int second = dateTime.getSecond();

                        System.out.println();

                        saves.add(new Save(saveName, splittedSaveFile[0],
                                "./saves/%s".formatted(String.join("", fileName, ".csv")),
                                "%02d/%02d/%d %02d:%02d.%02d".formatted(day, month, year, hour, minute, second)));
                    } catch (DateTimeParseException e) {
                    }
                }
            }
        } catch (Exception e) {
        }

        return saves;
    }

    public static String SaveGame(boolean isNew) {
        List<String> headers = List.of("PlayerName", "PlayerBalance", "SquadName", "SquadData", "InventoryCapacity",
                "InventoryItems");
        List<List<String>> data = new ArrayList<>();

        String SquadData = Formatters.gson.toJson(GameData.Player.Squad);
        String InventoryItems = Formatters.gson.toJson(GameData.Player.Inventory);

        // Data
        int playerBalance = GameData.Player.Balance.getAmount();

        // Encoded data
        String encodedSquadData = Base64.getEncoder().encodeToString(SquadData.toString().getBytes());
        String encodedInventoryItems = Base64.getEncoder().encodeToString(InventoryItems.toString().getBytes());

        data.add(List.of(GameData.Player.Name, String.valueOf(playerBalance), GameData.Player.SquadName,
                encodedSquadData, String.valueOf(GameData.Player.Inventory.Capacity), encodedInventoryItems));

        // Get current Date & Time with save format if it's a new save
        String saveName = "Auto_save";
        if (isNew) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(SaveData.DateTimeFormat);
            String currentDate = LocalDateTime.now().format(formatter);

            saveName = "%s-%s".formatted(saveName, currentDate);
            Game.GameData.currentSaveName = saveName;
        } else {
            if (!Game.GameData.currentSaveName.isBlank() || !Game.GameData.currentSaveName.isEmpty()) {
                saveName = GameData.currentSaveName;
            }
        }

        SaveCSV(saveName, headers, data, false);
        return saveName;
    }

    private static boolean SaveCSV(String fileName, List<String> headers, List<List<String>> data, boolean append) {
        try {
            // Create saves directory if not found
            File dir = new File("./saves");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File file = new File(dir, fileName + ".csv");
            FileWriter writer = new FileWriter(file, append);

            // Write headers (only when not appending)
            if (!append && headers != null) {
                writer.write(String.join(",", headers));
                writer.write("\n");
            }

            // Write rows
            for (List<String> row : data) {
                writer.write(String.join(",", row));
                writer.write("\n");
            }

            writer.flush();
            writer.close();

            return true;
        } catch (IOException e) {
            System.out.println("An error occured when trying to save the game:");
            System.out.println(e);
            return false;
        }
    }

}
