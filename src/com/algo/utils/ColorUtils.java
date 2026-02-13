package com.algo.utils;

/**
 * Classe utilitaire pour stocker les codes de couleur ANSI pour la sortie console.
 * Utilise des constantes scellées ou des interfaces si nécessaire, mais ici une classe simple suffit.
 */
public final class ColorUtils {
    private ColorUtils() {} // Empêcher l'instanciation

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";

    /**
     * Formate un message avec une couleur donnée.
     */
    public static String colorize(String message, String color) {
        return "%s%s%s".formatted(color, message, ANSI_RESET);
    }
}
