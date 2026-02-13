package com.algo.searching.linear;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe LinearSearch implémente l'algorithme de recherche linéaire.
 */
public class LinearSearch {

    /**
     * Méthode pour effectuer une recherche linéaire dans un tableau.
     * @param array le tableau d'entiers.
     * @param targetValue la valeur à rechercher.
     * @return l'index de la valeur recherchée, ou -1 si elle n'est pas présente.
     */
    public int search(int[] array, int targetValue) {
        System.out.println(colorize("Début de la recherche linéaire pour %d dans : %s".formatted(targetValue, Arrays.toString(array)), ANSI_BLUE));

        for (var currentIndex = 0; currentIndex < array.length; currentIndex++) {
            System.out.println("Vérification de l'index %d (valeur: %d)".formatted(currentIndex, array[currentIndex]));
            if (array[currentIndex] == targetValue) {
                System.out.println(colorize("-> Valeur trouvée à l'index %d !".formatted(currentIndex), ANSI_GREEN));
                return currentIndex;
            }
        }

        System.out.println(colorize("Valeur %d non trouvée dans le tableau.".formatted(targetValue), ANSI_RED));
        return -1;
    }

    public static void main(String[] args) {
        var linearSearcher = new LinearSearch();
        var numbers = new int[]{2, 3, 4, 10, 40};
        var target = 10;
        linearSearcher.search(numbers, target);
    }
}
