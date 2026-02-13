package com.algo.utils;

import com.algo.utils.IO;

import com.algo.utils.IO;

/// Utilitaire pour la coloration de la console à l'aide des codes ANSI.
/// Cette classe fournit des constantes et des méthodes pour formater
/// le texte affiché dans le terminal.
public class ColorUtils {
    /// Constructeur privé pour empêcher l'instanciation de cette classe utilitaire.
    private ColorUtils() {
        throw new UnsupportedOperationException("Utility class");
    }

    // Codes ANSI pour les couleurs de la console
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";

    /// Colorie un texte avec une couleur ANSI donnée.
    /// Cette méthode entoure le texte du code de couleur et le réinitialise à la fin.
    /// 
    /// @param text le texte à colorier.
    /// @param color le code ANSI de la couleur souhaitée.
    /// @return le texte formaté prêt pour l'affichage console.
    public static String colorize(String text, String color) {
        return "%s%s%s".formatted(color, text, ANSI_RESET);
    }
}
