package com.algo.sorting.shell;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe ShellSort implémente l'algorithme de tri Shell.
 */
public class ShellSort {

    public void sort(int[] arr) {
        var n = arr.length;
        System.out.println(colorize("Début du tri Shell sur : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));

        for (var gap = n / 2; gap > 0; gap /= 2) {
            System.out.println(colorize("\nUtilisation d'un écart (gap) de %d".formatted(gap), ANSI_PURPLE));
            for (var i = gap; i < n; i += 1) {
                var temp = arr[i];
                var j = i;
                System.out.println(colorize("  Comparaison de l'élément %d (index %d) avec les éléments à distance %d".formatted(temp, i, gap), ANSI_CYAN));
                
                while (j >= gap && arr[j - gap] > temp) {
                    System.out.println(colorize("    Déplacement de %d vers l'index %d".formatted(arr[j - gap], j), ANSI_YELLOW));
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
                System.out.println(colorize("    Placement de %d à l'index %d".formatted(temp, j), ANSI_GREEN));
            }
            System.out.println("  État actuel du tableau : %s".formatted(Arrays.toString(arr)));
        }
        System.out.println(colorize("\nTri Shell terminé : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var arr = new int[]{12, 34, 54, 2, 3};
        new ShellSort().sort(arr);
    }
}
