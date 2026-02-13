package com.algo.sorting.bubble;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe BubbleSort implémente l'algorithme de tri à bulles.
 */
public class BubbleSort {

    /**
     * Méthode principale pour trier un tableau en utilisant le tri à bulles.
     * @param arr le tableau d'entiers à trier.
     */
    public void bubbleSort(int[] arr) {
        var n = arr.length;
        System.out.println(colorize("Début du tri à bulles sur le tableau : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));
        
        for (var i = 0; i < n - 1; i++) {
            System.out.println(colorize("\nItération %d:".formatted(i + 1), ANSI_PURPLE));
            var swapped = false;
            
            for (var j = 0; j < n - i - 1; j++) {
                System.out.println(colorize("  Comparaison de %d et %d".formatted(arr[j], arr[j + 1]), ANSI_CYAN));
                if (arr[j] > arr[j + 1]) {
                    System.out.println(colorize("    -> Échange de %d et %d".formatted(arr[j], arr[j + 1]), ANSI_RED));
                    var temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                    System.out.println(colorize("    Tableau après échange : %s".formatted(Arrays.toString(arr)), ANSI_YELLOW));
                }
            }
            
            if (!swapped) {
                System.out.println(colorize("Aucun échange lors de cette itération, le tableau est trié.", ANSI_GREEN));
                break;
            }
            System.out.println(colorize("Tableau à la fin de l'itération %d: %s".formatted(i + 1, Arrays.toString(arr)), ANSI_GREEN));
        }
        System.out.println(colorize("\nTri à bulles terminé. Tableau trié : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var ob = new BubbleSort();
        var arr = new int[]{64, 34, 25, 12, 22, 11, 90};
        ob.bubbleSort(arr);
    }
}
