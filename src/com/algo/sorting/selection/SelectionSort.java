package com.algo.sorting.selection;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe SelectionSort implémente l'algorithme de tri par sélection.
 * Le principe est de trouver l'élément minimum dans la partie non triée
 * et de l'échanger avec l'élément au début de cette partie.
 */
public class SelectionSort {

    /**
     * Méthode pour trier un tableau en utilisant le tri par sélection.
     * Complexité temporelle : O(n²) dans tous les cas.
     * 
     * @param array le tableau d'entiers à trier.
     */
    public void sort(int[] array) {
        var length = array.length;
        System.out.println(colorize("Début du tri par sélection sur : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // On parcourt tout le tableau sauf le dernier élément (qui sera forcément trié)
        for (var currentIndex = 0; currentIndex < length - 1; currentIndex++) {
            // Trouver le minimum dans la partie non triée [currentIndex...length-1]
            var minElementIndex = currentIndex;
            System.out.println(colorize("\nRecherche du minimum à partir de l'index %d (valeur: %d)".formatted(currentIndex, array[currentIndex]), ANSI_PURPLE));

            for (var comparisonIndex = currentIndex + 1; comparisonIndex < length; comparisonIndex++) {
                System.out.println("  Comparaison avec l'index %d (valeur: %d)".formatted(comparisonIndex, array[comparisonIndex]));
                if (array[comparisonIndex] < array[minElementIndex]) {
                    minElementIndex = comparisonIndex;
                    System.out.println(colorize("    -> Nouveau minimum trouvé à l'index %d".formatted(minElementIndex), ANSI_CYAN));
                }
            }

            // Échanger le minimum trouvé avec l'élément à l'index actuel (si différent)
            if (minElementIndex != currentIndex) {
                System.out.println(colorize("  Échange de %d (index %d) avec %d (index %d)".formatted(array[currentIndex], currentIndex, array[minElementIndex], minElementIndex), ANSI_RED));
                var temporaryValue = array[minElementIndex];
                array[minElementIndex] = array[currentIndex];
                array[currentIndex] = temporaryValue;
            } else {
                System.out.println("  Le minimum est déjà à sa place.");
            }
            System.out.println("  État actuel : %s".formatted(Arrays.toString(array)));
        }
        System.out.println(colorize("\nTri par sélection terminé : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var numbers = new int[]{64, 25, 12, 22, 11};
        var selectionSorter = new SelectionSort();
        selectionSorter.sort(numbers);
    }
}
