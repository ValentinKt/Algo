package com.algo.sorting.insertion;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe InsertionSort implémente l'algorithme de tri par insertion.
 */
public class InsertionSort {

    /**
     * Méthode pour trier un tableau en utilisant le tri par insertion.
     * @param array le tableau d'entiers à trier.
     */
    public void sort(int[] array) {
        var length = array.length;
        System.out.println(colorize("Début du tri par insertion sur : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        for (var currentIndex = 1; currentIndex < length; ++currentIndex) {
            var currentValue = array[currentIndex];
            var comparisonIndex = currentIndex - 1;

            System.out.println(colorize("\nÉlément clé choisi : %d (index %d)".formatted(currentValue, currentIndex), ANSI_PURPLE));

            while (comparisonIndex >= 0 && array[comparisonIndex] > currentValue) {
                System.out.println(colorize("  Déplacement de %d vers la droite".formatted(array[comparisonIndex]), ANSI_CYAN));
                array[comparisonIndex + 1] = array[comparisonIndex];
                comparisonIndex = comparisonIndex - 1;
            }
            array[comparisonIndex + 1] = currentValue;
            System.out.println(colorize("  Insertion de %d à l'index %d".formatted(currentValue, comparisonIndex + 1), ANSI_GREEN));
            System.out.println("  État actuel : %s".formatted(Arrays.toString(array)));
        }
        System.out.println(colorize("\nTri par insertion terminé : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var numbers = new int[]{12, 11, 13, 5, 6};
        var insertionSorter = new InsertionSort();
        insertionSorter.sort(numbers);
    }
}
