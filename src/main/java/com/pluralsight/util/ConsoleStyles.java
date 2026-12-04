package com.pluralsight.util;

// ==================================================
//                 CONSOLE STYLING
// ==================================================
// Reusable colors and formatting for PIE-NOMENAL

public class ConsoleStyles {
    // ==================================================
    //                    COLORS
    // ==================================================

    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";

    public static final String RED = "\u001B[31m";
    public static final String BURGUNDY = "\u001B[38;5;124m";
    public static final String GOLD = "\u001B[38;5;220m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // ==================================================
    //                 FORMATTING METHODS
    // ==================================================

    // Displays a decorative restaurant heading
    public static String heading(String title) {
        int width = 44;
        String heading = "🍕 " + title + " 🍷";

        int spaces = (width - heading.length()) / 2;

        return "\n" + GOLD + BOLD
                + "╔════════════════════════════════════════════╗\n"
                + " ".repeat(spaces) + heading + "\n"
                + "╚════════════════════════════════════════════╝"
                + RESET + "\n";
    }

    // Displays a smaller section heading
    public static String section(String title) {
        return "\n" + BURGUNDY + BOLD
                + "─── " + title + " ───"
                + RESET;
    }

    // Displays a successful action
    public static String success(String message) {
        return GREEN + "✓ " + message + RESET;
    }

    // Displays an error message
    public static String error(String message) {
        return RED + "✗ " + message + RESET;
    }

    // Highlights an important amount or message
    public static String highlight(String message) {
        return GOLD + BOLD + message + RESET;
    }
}

