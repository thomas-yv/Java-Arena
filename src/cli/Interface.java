package cli;

import java.util.List;
import java.util.Scanner;

public class Interface {

    public class Data {

        public static int width = 100;
        public static Scanner sc;
    }

    public static void InitScanner() {
        Scanner sc = new Scanner(System.in);
        Data.sc = sc;
    }

    public static void Clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static String Center(String text) {
        int len = text.length();
        if (len >= Data.width)
            return text;

        int padding = (Data.width - len) / 2;

        return " ".repeat(padding) + text;
    }

    public static void printTable(
            List<String> lines,
            int padding,
            boolean centerText,
            boolean centerTable) {
        int maxLen = 0;

        // Find longest line
        for (String s : lines) {
            if (s.length() > maxLen)
                maxLen = s.length();
        }

        int contentWidth = maxLen + padding * 2;

        // the hack is to remove 3 from the width for perfect centering (lol)
        String offset = centerTable
                ? " ".repeat(((Data.width - contentWidth) - 3) / 2)
                : "";

        // Top border
        System.out.println(offset + "╭" + "─".repeat(contentWidth) + "╮");

        // Content lines
        for (String s : lines) {
            int spaceLeft, spaceRight;

            if (centerText) {
                int total = contentWidth - s.length();
                spaceLeft = total / 2;
                spaceRight = total - spaceLeft;
            } else {
                spaceLeft = padding;
                spaceRight = contentWidth - s.length() - padding;
            }

            System.out.println(
                    offset +
                            "│" +
                            " ".repeat(spaceLeft) +
                            s +
                            " ".repeat(spaceRight) +
                            "│");
        }

        // Bottom border
        System.out.println(offset + "╰" + "─".repeat(contentWidth) + "╯");
    }

    public static void InitPrompt() {
        // Scanner sc = new Scanner(System.in);
        // String data = sc.nextLine();
    }
}
