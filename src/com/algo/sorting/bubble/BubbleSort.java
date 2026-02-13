package com.algo.sorting.bubble;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe BubbleSort implémente l'algorithme de tri à bulles.
 * Le tri à bulles compare chaque paire d'éléments adjacents et les échange
 * s'ils sont dans le mauvais ordre. Ce processus est répété jusqu'à ce que
 * le tableau soit trié.
 */
public class BubbleSort {

    /**
     * Méthode principale pour trier un tableau en utilisant le tri à bulles.
     * 
     * @param array le tableau d'entiers à trier.
     */
    public void bubbleSort(int[] array) {
        var length = array.length;
        System.out.println(colorize("Début du tri à bulles sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
        
        // Parcourir tous les éléments du tableau
        for (var passIndex = 0; passIndex < length - 1; passIndex++) {
            System.out.println(colorize("\nPassage %d:".formatted(passIndex + 1), ANSI_PURPLE));
            // Optimisation : si aucun échange n'est fait, le tableau est déjà trié
            var hasSwapped = false;
            
            // Les derniers passIndex éléments sont déjà à leur place
            for (var elementIndex = 0; elementIndex < length - passIndex - 1; elementIndex++) {
                System.out.println(colorize("  Comparaison de %d et %d".formatted(array[elementIndex], array[elementIndex + 1]), ANSI_CYAN));
                
                // Si l'élément actuel est plus grand que le suivant, on les échange
                if (array[elementIndex] > array[elementIndex + 1]) {
                    System.out.println(colorize("    -> Échange de %d et %d".formatted(array[elementIndex], array[elementIndex + 1]), ANSI_RED));
                    
                    var temporaryValue = array[elementIndex];
                    array[elementIndex] = array[elementIndex + 1];
                    array[elementIndex + 1] = temporaryValue;
                    
                    hasSwapped = true;
                    System.out.println(colorize("    Tableau après échange : %s".formatted(Arrays.toString(array)), ANSI_YELLOW));
                }
            }
            
            // Si aucun élément n'a été échangé par la boucle interne, alors le tableau est trié.
            if (!hasSwapped) {
                System.out.println(colorize("Aucun échange lors de ce passage, le tableau est parfaitement trié.", ANSI_GREEN));
                break;
            }
            System.out.println(colorize("Tableau à la fin du passage %d: %s".formatted(passIndex + 1, Arrays.toString(array)), ANSI_GREEN));
        }
        System.out.println(colorize("\nTri à bulles terminé. Résultat final : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    /**
     * Point d'entrée pour tester l'algorithme de tri à bulles.
     */
    public static void main(String[] args) {
        var bubbleSorter = new BubbleSort();
        var numbers = new int[]{64, 34, 25, 12, 22, 11, 90};
        bubbleSorter.bubbleSort(numbers);
    }
}
