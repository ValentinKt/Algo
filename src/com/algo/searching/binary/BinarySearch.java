package com.algo.searching.binary;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe BinarySearch implémente l'algorithme de recherche binaire.
 */
public class BinarySearch {

    /**
     * Méthode pour effectuer une recherche binaire dans un tableau trié.
     * @param sortedArray le tableau d'entiers triés.
     * @param targetValue la valeur à rechercher.
     * @return l'index de la valeur recherchée, ou -1 si elle n'est pas présente.
     */
    public int search(int[] sortedArray, int targetValue) {
        var leftIndex = 0;
        var rightIndex = sortedArray.length - 1;

        System.out.println(colorize("Début de la recherche binaire pour %d dans : %s".formatted(targetValue, Arrays.toString(sortedArray)), ANSI_BLUE));

        while (leftIndex <= rightIndex) {
            var middleIndex = leftIndex + (rightIndex - leftIndex) / 2;
            var middleValue = sortedArray[middleIndex];

            System.out.println(colorize("\nRecherche entre l'index %d et %d".formatted(leftIndex, rightIndex), ANSI_PURPLE));
            System.out.println("  Index du milieu : %d (valeur: %d)".formatted(middleIndex, middleValue));

            if (middleValue == targetValue) {
                System.out.println(colorize("  -> Valeur trouvée à l'index %d !".formatted(middleIndex), ANSI_GREEN));
                return middleIndex;
            }

            if (middleValue < targetValue) {
                System.out.println(colorize("  -> %d est plus petit que %d. On cherche dans la moitié droite.".formatted(middleValue, targetValue), ANSI_CYAN));
                leftIndex = middleIndex + 1;
            } else {
                System.out.println(colorize("  -> %d est plus grand que %d. On cherche dans la moitié gauche.".formatted(middleValue, targetValue), ANSI_CYAN));
                rightIndex = middleIndex - 1;
            }
        }

        System.out.println(colorize("\nValeur %d non trouvée dans le tableau.".formatted(targetValue), ANSI_RED));
        return -1;
    }

    public static void main(String[] args) {
        var binarySearcher = new BinarySearch();
        var sortedNumbers = new int[]{2, 3, 4, 10, 40};
        var target = 10;
        binarySearcher.search(sortedNumbers, target);
    }
}
