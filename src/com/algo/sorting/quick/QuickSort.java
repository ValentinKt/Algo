package com.algo.sorting.quick;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe QuickSort implémente l'algorithme de tri rapide.
 */
public class QuickSort {

    /**
     * Méthode de partitionnement pour le tri rapide.
     * @param array le tableau d'entiers à partitionner.
     * @param lowIndex l'index le plus bas du segment à partitionner.
     * @param highIndex l'index le plus élevé du segment à partitionner.
     * @return l'index du pivot après partitionnement.
     */
    private int partition(int[] array, int lowIndex, int highIndex) {
        var pivotValue = array[highIndex];
        System.out.println(colorize("\nPartitionnement avec le pivot : %d (index %d)".formatted(pivotValue, highIndex), ANSI_PURPLE));
        System.out.println("  Segment actuel : %s".formatted(Arrays.toString(Arrays.copyOfRange(array, lowIndex, highIndex + 1))));

        var smallerElementIndex = (lowIndex - 1);

        for (var currentIndex = lowIndex; currentIndex < highIndex; currentIndex++) {
            System.out.println(colorize("  Comparaison de %d avec le pivot %d".formatted(array[currentIndex], pivotValue), ANSI_CYAN));
            if (array[currentIndex] <= pivotValue) {
                smallerElementIndex++;
                System.out.println(colorize("    -> %d est plus petit ou égal au pivot. Échange avec %d (index %d)".formatted(array[currentIndex], array[smallerElementIndex], smallerElementIndex), ANSI_YELLOW));
                var temporaryValue = array[smallerElementIndex];
                array[smallerElementIndex] = array[currentIndex];
                array[currentIndex] = temporaryValue;
                System.out.println("    Tableau après échange : %s".formatted(Arrays.toString(Arrays.copyOfRange(array, lowIndex, highIndex + 1))));
            }
        }

        System.out.println(colorize("  Placement final du pivot : Échange de %d (index %d) avec %d (index %d)".formatted(array[smallerElementIndex + 1], smallerElementIndex + 1, array[highIndex], highIndex), ANSI_RED));
        var temporaryValue = array[smallerElementIndex + 1];
        array[smallerElementIndex + 1] = array[highIndex];
        array[highIndex] = temporaryValue;

        System.out.println(colorize("  Segment après partitionnement : %s".formatted(Arrays.toString(Arrays.copyOfRange(array, lowIndex, highIndex + 1))), ANSI_GREEN));
        return smallerElementIndex + 1;
    }

    /**
     * Méthode récursive pour trier le tableau.
     * @param array le tableau d'entiers à trier.
     * @param lowIndex l'index le plus bas.
     * @param highIndex l'index le plus élevé.
     */
    public void sort(int[] array, int lowIndex, int highIndex) {
        if (lowIndex < highIndex) {
            var pivotIndex = partition(array, lowIndex, highIndex);

            System.out.println(colorize("Appel récursif pour la partie gauche (index %d à %d)".formatted(lowIndex, pivotIndex - 1), ANSI_BLUE));
            sort(array, lowIndex, pivotIndex - 1);
            System.out.println(colorize("Appel récursif pour la partie droite (index %d à %d)".formatted(pivotIndex + 1, highIndex), ANSI_BLUE));
            sort(array, pivotIndex + 1, highIndex);
        }
    }

    public static void main(String[] args) {
        var quickSorter = new QuickSort();
        var numbers = new int[]{10, 7, 8, 9, 1, 5};
        System.out.println("Tableau initial : " + Arrays.toString(numbers));

        quickSorter.sort(numbers, 0, numbers.length - 1);

        System.out.println("\nTableau trié : " + Arrays.toString(numbers));
    }
}
