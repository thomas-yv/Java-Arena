package game;

import cli.Interface;
import cli.Menu;
import game.Game;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import structures.Save;

public class GameSave {

    public static void LoadSave(List<Save> saves) {
        if (saves == null) {
            Game.StartNewGame();
        }

        List<String> listOfSaveNames = new ArrayList<>();

        for (int i = 0; i < saves.size(); i++) {
            listOfSaveNames.add(
                "%d. %s - %s".formatted(
                    i + 1,
                    saves.get(i).Name,
                    saves.get(i).SavedWhen
                )
            );
        }

        int saveToLoad = Menu.LoadASave(listOfSaveNames, null);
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
                    String saveName = splittedFileName[0],
                        saveDate = splittedFileName[1],
                        saveTime = splittedFileName[2];

                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                        "ddMMyyyy-HHmm"
                    );

                    try {
                        LocalDateTime dateTime = LocalDateTime.parse(
                            String.join("-", saveDate, saveTime),
                            formatter
                        );

                        int day = dateTime.getDayOfMonth();
                        int month = dateTime.getMonthValue();
                        int year = dateTime.getYear();
                        int hour = dateTime.getHour();
                        int minute = dateTime.getMinute();

                        saves.add(
                            new Save(
                                saveName,
                                "./saves/%s".formatted(
                                    String.join("", fileName, ".csv")
                                ),
                                "%s/%s/%s %s:%s".formatted(
                                    day,
                                    month,
                                    year,
                                    hour,
                                    minute
                                )
                            )
                        );
                    } catch (DateTimeParseException e) {}
                }
            }
        } catch (Exception e) {}

        return saves;
    }
}
