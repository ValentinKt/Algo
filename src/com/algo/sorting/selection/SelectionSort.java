package com.algo.sorting.selection;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe SelectionSort implémente l'algorithme de tri par sélection.
 */
public class SelectionSort {

    public void sort(int[] arr) {
        var n = arr.length;
        System.out.println(colorize("Début du tri par sélection sur : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));

        for (var i = 0; i < n - 1; i++) {
            var minIdx = i;
            System.out.println(colorize("\nRecherche du minimum pour la position %d (valeur actuelle : %d)".formatted(i, arr[i]), ANSI_PURPLE));

            for (var j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }

            if (minIdx != i) {
                System.out.println(colorize("  Minimum trouvé : %d (index %d). Échange avec %d".formatted(arr[minIdx], minIdx, arr[i]), ANSI_RED));
                var temp = arr[minIdx];
                arr[minIdx] = arr[i];
                arr[i] = temp;
            } else {
                System.out.println(colorize("  L'élément à la position %d est déjà le minimum.".formatted(i), ANSI_GREEN));
            }
            System.out.println("  État actuel : %s".formatted(Arrays.toString(arr)));
        }
        System.out.println(colorize("\nTri par sélection terminé : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var arr = new int[]{64, 25, 12, 22, 11};
        new SelectionSort().sort(arr);
    }
}
