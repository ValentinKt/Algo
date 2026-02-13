package com.algo.sorting.shell;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe ShellSort implémente l'algorithme de tri Shell.
 * C'est une amélioration du tri par insertion qui permet l'échange d'éléments
 * éloignés grâce à un concept d'écart (gap).
 */
public class ShellSort {

    /**
     * Méthode pour trier un tableau en utilisant le tri Shell.
     * Le tableau est trié par étapes avec des écarts décroissants (séquence de Knuth ou autre).
     * Ici on utilise la séquence simple : length/2, length/4, ..., 1.
     * 
     * @param array le tableau d'entiers à trier.
     */
    public void sort(int[] array) {
        var length = array.length;
        System.out.println(colorize("Début du tri Shell sur : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // Commencer avec un grand écart (gap) et le réduire de moitié à chaque itération
        for (var gapSize = length / 2; gapSize > 0; gapSize /= 2) {
            System.out.println(colorize("\n--- Utilisation d'un écart (gap) de %d ---".formatted(gapSize), ANSI_PURPLE));
            
            // Effectuer un tri par insertion "gapped" pour cet écart
            for (var currentIndex = gapSize; currentIndex < length; currentIndex++) {
                var currentValue = array[currentIndex];
                var comparisonIndex = currentIndex;

                System.out.println(colorize("  Comparaison de %d (index %d)".formatted(currentValue, currentIndex), ANSI_CYAN));

                // Décaler les éléments précédemment triés jusqu'à trouver la bonne position pour currentValue
                while (comparisonIndex >= gapSize && array[comparisonIndex - gapSize] > currentValue) {
                    System.out.println("    -> %d est plus grand que %d. Déplacement de %d vers la droite.".formatted(array[comparisonIndex - gapSize], currentValue, array[comparisonIndex - gapSize]));
                    array[comparisonIndex] = array[comparisonIndex - gapSize];
                    comparisonIndex -= gapSize;
                }
                
                // Placer currentValue à sa position correcte
                array[comparisonIndex] = currentValue;
                if (comparisonIndex != currentIndex) {
                    System.out.println(colorize("    Insertion de %d à l'index %d".formatted(currentValue, comparisonIndex), ANSI_GREEN));
                }
                System.out.println("  État actuel : %s".formatted(Arrays.toString(array)));
            }
        }
        System.out.println(colorize("\nTri Shell terminé : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var numbers = new int[]{12, 34, 54, 2, 3};
        var shellSorter = new ShellSort();
        shellSorter.sort(numbers);
    }
}
