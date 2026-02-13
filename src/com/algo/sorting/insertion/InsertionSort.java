package com.algo.sorting.insertion;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe InsertionSort implémente l'algorithme de tri par insertion.
 */
public class InsertionSort {

    public void sort(int[] arr) {
        var n = arr.length;
        System.out.println(colorize("Début du tri par insertion sur : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));

        for (var i = 1; i < n; ++i) {
            var key = arr[i];
            var j = i - 1;

            System.out.println(colorize("\nÉlément clé choisi : %d (index %d)".formatted(key, i), ANSI_PURPLE));

            while (j >= 0 && arr[j] > key) {
                System.out.println(colorize("  Déplacement de %d vers la droite".formatted(arr[j]), ANSI_CYAN));
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
            System.out.println(colorize("  Insertion de %d à l'index %d".formatted(key, j + 1), ANSI_GREEN));
            System.out.println("  État actuel : %s".formatted(Arrays.toString(arr)));
        }
        System.out.println(colorize("\nTri par insertion terminé : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var arr = new int[]{12, 11, 13, 5, 6};
        new InsertionSort().sort(arr);
    }
}
