package com.algo.utils;

/**
 * Utilitaire pour la coloration de la console.
 */
public class ColorUtils {
    private ColorUtils() {
        throw new UnsupportedOperationException("Utility class");
    }
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";

    /**
     * Colorie un texte avec une couleur ANSI donnée.
     * @param text le texte à colorier.
     * @param color la couleur ANSI.
     * @return le texte colorié.
     */
    public static String colorize(String text, String color) {
        return "%s%s%s".formatted(color, text, ANSI_RESET);
    }
}
