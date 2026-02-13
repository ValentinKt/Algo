package com.algo.searching.jump;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe JumpSearch implémente l'algorithme de recherche par saut.
 */
public class JumpSearch {

    /**
     * Méthode pour effectuer une recherche par saut dans un tableau trié.
     * @param sortedArray le tableau d'entiers triés.
     * @param targetValue la valeur à rechercher.
     * @return l'index de la valeur recherchée, ou -1 si elle n'est pas présente.
     */
    public int search(int[] sortedArray, int targetValue) {
        var length = sortedArray.length;
        var jumpStep = (int) Math.floor(Math.sqrt(length));
        var previousIndex = 0;

        System.out.println(colorize("Début de la recherche par saut pour %d dans : %s".formatted(targetValue, Arrays.toString(sortedArray)), ANSI_BLUE));
        System.out.println("Taille du saut calculée : %d".formatted(jumpStep));

        while (sortedArray[Math.min(jumpStep, length) - 1] < targetValue) {
            System.out.println(colorize("Saut vers l'index %d (valeur: %d)".formatted(Math.min(jumpStep, length) - 1, sortedArray[Math.min(jumpStep, length) - 1]), ANSI_PURPLE));
            previousIndex = jumpStep;
            jumpStep += (int) Math.floor(Math.sqrt(length));
            if (previousIndex >= length) {
                System.out.println(colorize("La fin du tableau a été atteinte sans trouver la zone de la valeur.", ANSI_RED));
                return -1;
            }
        }

        System.out.println(colorize("\nValeur potentielle dans le bloc entre l'index %d et %d".formatted(previousIndex, Math.min(jumpStep, length) - 1), ANSI_CYAN));
        System.out.println("Début de la recherche linéaire dans ce bloc...");

        while (sortedArray[previousIndex] < targetValue) {
            System.out.println("  Vérification de l'index %d (valeur: %d)".formatted(previousIndex, sortedArray[previousIndex]));
            previousIndex++;
            if (previousIndex == Math.min(jumpStep, length)) {
                System.out.println(colorize("Valeur non trouvée après recherche linéaire dans le bloc.", ANSI_RED));
                return -1;
            }
        }

        if (sortedArray[previousIndex] == targetValue) {
            System.out.println(colorize("-> Valeur trouvée à l'index %d !".formatted(previousIndex), ANSI_GREEN));
            return previousIndex;
        }

        System.out.println(colorize("Valeur %d non trouvée dans le tableau.".formatted(targetValue), ANSI_RED));
        return -1;
    }

    public static void main(String[] args) {
        var jumpSearcher = new JumpSearch();
        var sortedNumbers = new int[]{0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610};
        var target = 55;
        jumpSearcher.search(sortedNumbers, target);
    }
}
