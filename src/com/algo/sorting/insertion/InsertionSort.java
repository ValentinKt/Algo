package com.algo.sorting.insertion;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe InsertionSort implémente l'algorithme de tri par insertion.
 * Le tri par insertion construit le tableau final un élément à la fois,
 * en insérant chaque nouvel élément à sa position correcte parmi les
 * éléments déjà triés. C'est très efficace pour les petits ensembles de données.
 */
public class InsertionSort {

    /**
     * Méthode pour trier un tableau en utilisant le tri par insertion.
     * 
     * @param array le tableau d'entiers à trier.
     */
    public void sort(int[] array) {
        var length = array.length;
        System.out.println(colorize("Début du tri par insertion sur : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // On commence à partir du deuxième élément (index 1)
        for (var currentIndex = 1; currentIndex < length; ++currentIndex) {
            var currentValue = array[currentIndex];
            var comparisonIndex = currentIndex - 1;

            System.out.println(colorize("\nÉlément à insérer : %d (index %d)".formatted(currentValue, currentIndex), ANSI_PURPLE));

            /* 
             * Déplacer les éléments de array[0..currentIndex-1] qui sont
             * plus grands que currentValue vers une position en avant
             * de leur position actuelle.
             */
            while (comparisonIndex >= 0 && array[comparisonIndex] > currentValue) {
                System.out.println(colorize("  Déplacement de %d vers l'index %d".formatted(array[comparisonIndex], comparisonIndex + 1), ANSI_CYAN));
                array[comparisonIndex + 1] = array[comparisonIndex];
                comparisonIndex = comparisonIndex - 1;
            }
            
            // Insérer currentValue à sa position correcte
            array[comparisonIndex + 1] = currentValue;
            System.out.println(colorize("  Insertion finale de %d à l'index %d".formatted(currentValue, comparisonIndex + 1), ANSI_GREEN));
            System.out.println("  État actuel du tableau : %s".formatted(Arrays.toString(array)));
        }
        System.out.println(colorize("\nTri par insertion terminé. Résultat : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    /**
     * Point d'entrée pour tester l'algorithme de tri par insertion.
     */
    public static void main(String[] args) {
        var numbers = new int[]{12, 11, 13, 5, 6};
        var insertionSorter = new InsertionSort();
        insertionSorter.sort(numbers);
    }
}
