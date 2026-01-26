package game;

import cli.menu.SavesMenu;
import game.Game.GameData;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import com.google.gson.Gson;
import structures.Save;

public class GameSave {

    private static class SaveData {
        public static String DateTimeFormat = "ddMMyyyy-HHmm";
    }

    public static void LoadSave(List<Save> saves) {
        if (saves == null) {
            Game.StartNewGame();
        }

        List<String> listOfSaveNames = new ArrayList<>();

        for (int i = 0; i < saves.size(); i++) {
            Save save = saves.get(i);
            listOfSaveNames.add("%d. %s - %s".formatted(i + 1, save.Name, save.SavedWhen));
        }

        int saveToLoad = SavesMenu.LoadASave(listOfSaveNames, null);
        System.out.println(saveToLoad);
    }

    public static List<Save> GetSaves() {
        List<Save> saves = new ArrayList<>();

        try {
            File folder = new File("./saves");
            File[] listOfFiles = folder.listFiles();

            if (listOfFiles == null || listOfFiles.length == 0) {
                System.out.println("No files found in the directory.");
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

                        saves.add(new Save(saveName, "./saves/%s".formatted(String.join("", fileName, ".csv")),
                                "%s/%s/%s %s:%s".formatted(day, month, year, hour, minute)));
                    } catch (DateTimeParseException e) {
                    }
                }
            }
        } catch (Exception e) {
        }

        return saves;
    }

    public static String SaveGame(String saveName) {
        List<String> headers = List.of("PlayerName", "PlayerBalance", "SquadName", "SquadData", "InventoryCapacity",
                "InventoryItems");
        List<List<String>> data = new ArrayList<>();

        Gson gson = new Gson();
        String SquadData = gson.toJson(GameData.Player.Squad);
        String InventoryItems = gson.toJson(GameData.Player.Inventory);

        // Data
        int playerBalance = GameData.Player.Balance.getAmount();

        // Encoded data
        String encodedSquadData = Base64.getEncoder().encodeToString(SquadData.toString().getBytes());
        String encodedInventoryItems = Base64.getEncoder().encodeToString(InventoryItems.toString().getBytes());

        data.add(List.of(GameData.Player.Name, String.valueOf(playerBalance), GameData.Player.SquadName,
                encodedSquadData, String.valueOf(GameData.Player.Inventory.Capacity), encodedInventoryItems));

        // Get current Date & Time with save format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(SaveData.DateTimeFormat);
        String currentDate = LocalDateTime.now().format(formatter);

        saveName = "%d-%s".formatted(saveName, currentDate);
        SaveCSV(saveName, headers, data, false);
        return "";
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
