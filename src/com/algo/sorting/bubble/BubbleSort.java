package com.algo.sorting.bubble;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe BubbleSort implémente l'algorithme de tri à bulles.
 */
public class BubbleSort {

    /**
     * Méthode principale pour trier un tableau en utilisant le tri à bulles.
     * @param array le tableau d'entiers à trier.
     */
    public void bubbleSort(int[] array) {
        var length = array.length;
        System.out.println(colorize("Début du tri à bulles sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
        
        for (var passIndex = 0; passIndex < length - 1; passIndex++) {
            System.out.println(colorize("\nItération %d:".formatted(passIndex + 1), ANSI_PURPLE));
            var hasSwapped = false;
            
            for (var elementIndex = 0; elementIndex < length - passIndex - 1; elementIndex++) {
                System.out.println(colorize("  Comparaison de %d et %d".formatted(array[elementIndex], array[elementIndex + 1]), ANSI_CYAN));
                if (array[elementIndex] > array[elementIndex + 1]) {
                    System.out.println(colorize("    -> Échange de %d et %d".formatted(array[elementIndex], array[elementIndex + 1]), ANSI_RED));
                    var temporaryValue = array[elementIndex];
                    array[elementIndex] = array[elementIndex + 1];
                    array[elementIndex + 1] = temporaryValue;
                    hasSwapped = true;
                    System.out.println(colorize("    Tableau après échange : %s".formatted(Arrays.toString(array)), ANSI_YELLOW));
                }
            }
            
            if (!hasSwapped) {
                System.out.println(colorize("Aucun échange lors de cette itération, le tableau est trié.", ANSI_GREEN));
                break;
            }
            System.out.println(colorize("Tableau à la fin de l'itération %d: %s".formatted(passIndex + 1, Arrays.toString(array)), ANSI_GREEN));
        }
        System.out.println(colorize("\nTri à bulles terminé. Tableau trié : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var bubbleSorter = new BubbleSort();
        var numbers = new int[]{64, 34, 25, 12, 22, 11, 90};
        bubbleSorter.bubbleSort(numbers);
    }
}
