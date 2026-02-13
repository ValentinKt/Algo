package com.algo.sorting.radix;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe RadixSort implémente l'algorithme de tri par base (Radix Sort).
 */
public class RadixSort {

    /**
     * Une fonction utilitaire pour obtenir la valeur maximale dans le tableau.
     * @param array le tableau d'entiers.
     * @return la valeur maximale.
     */
    private int getMaxValue(int[] array) {
        var maxValue = array[0];
        for (var currentIndex = 1; currentIndex < array.length; currentIndex++) {
            if (array[currentIndex] > maxValue) {
                maxValue = array[currentIndex];
            }
        }
        return maxValue;
    }

    /**
     * Une fonction pour effectuer le tri par comptage sur le tableau selon le chiffre représenté par l'exposant.
     * @param array le tableau d'entiers.
     * @param exponent l'exposant (1, 10, 100, ...).
     */
    private void countingSortByDigit(int[] array, int exponent) {
        var length = array.length;
        var outputArray = new int[length];
        var countArray = new int[10];
        Arrays.fill(countArray, 0);

        System.out.println(colorize("\nTri par comptage pour l'exposant %d (chiffre des %d)".formatted(exponent, exponent), ANSI_PURPLE));

        for (var currentIndex = 0; currentIndex < length; currentIndex++) {
            var digitValue = (array[currentIndex] / exponent) % 10;
            countArray[digitValue]++;
        }
        System.out.println("  Tableau de comptage initial : %s".formatted(Arrays.toString(countArray)));

        for (var digitIndex = 1; digitIndex < 10; digitIndex++) {
            countArray[digitIndex] += countArray[digitIndex - 1];
        }
        System.out.println("  Tableau de comptage cumulé : %s".formatted(Arrays.toString(countArray)));

        for (var currentIndex = length - 1; currentIndex >= 0; currentIndex--) {
            var digitValue = (array[currentIndex] / exponent) % 10;
            outputArray[countArray[digitValue] - 1] = array[currentIndex];
            countArray[digitValue]--;
        }

        System.arraycopy(outputArray, 0, array, 0, length);
        System.out.println(colorize("  Tableau après tri pour cet exposant : %s".formatted(Arrays.toString(array)), ANSI_GREEN));
    }

    /**
     * La fonction principale qui trie le tableau en utilisant le tri par base.
     * @param array le tableau d'entiers à trier.
     */
    public void sort(int[] array) {
        if (array == null || array.length == 0) return;

        System.out.println(colorize("Début du tri par base sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        var maxValue = getMaxValue(array);
        System.out.println("Valeur maximale trouvée : %d".formatted(maxValue));

        for (var exponent = 1; maxValue / exponent > 0; exponent *= 10) {
            countingSortByDigit(array, exponent);
        }

        System.out.println(colorize("\nTri par base terminé. Tableau trié : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var radixSorter = new RadixSort();
        var numbers = new int[]{170, 45, 75, 90, 802, 24, 2, 66};
        radixSorter.sort(numbers);
    }
}
