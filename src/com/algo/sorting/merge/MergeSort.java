package com.algo.sorting.merge;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe MergeSort implémente l'algorithme de tri fusion.
 */
public class MergeSort {

    void merge(int[] arr, int l, int m, int r) {
        var n1 = m - l + 1;
        var n2 = r - m;

        System.out.println(colorize("\nFusion des sous-tableaux : %s et %s".formatted(
                Arrays.toString(Arrays.copyOfRange(arr, l, m + 1)),
                Arrays.toString(Arrays.copyOfRange(arr, m + 1, r + 1))), ANSI_YELLOW));

        var leftArray = new int[n1];
        var rightArray = new int[n2];

        System.arraycopy(arr, l, leftArray, 0, n1);
        System.arraycopy(arr, m + 1, rightArray, 0, n2);

        System.out.println(colorize("  Sous-tableau gauche : %s".formatted(Arrays.toString(leftArray)), ANSI_CYAN));
        System.out.println(colorize("  Sous-tableau droit : %s".formatted(Arrays.toString(rightArray)), ANSI_CYAN));

        var i = 0;
        var j = 0;
        var k = l;

        while (i < n1 && j < n2) {
            System.out.println(colorize("  Comparaison de %d (gauche) et %d (droit)".formatted(leftArray[i], rightArray[j]), ANSI_PURPLE));
            if (leftArray[i] <= rightArray[j]) {
                System.out.println("    -> %d est plus petit ou égal, on l'ajoute au tableau fusionné.".formatted(leftArray[i]));
                arr[k] = leftArray[i++];
            } else {
                System.out.println("    -> %d est plus petit, on l'ajoute au tableau fusionné.".formatted(rightArray[j]));
                arr[k] = rightArray[j++];
            }
            k++;
            System.out.println(colorize("  État actuel du tableau fusionné (partiel) : %s".formatted(Arrays.toString(Arrays.copyOfRange(arr, l, k))), ANSI_GREEN));
        }

        while (i < n1) {
            arr[k++] = leftArray[i++];
        }

        while (j < n2) {
            arr[k++] = rightArray[j++];
        }
        System.out.println(colorize("Sous-tableaux fusionnés : %s".formatted(Arrays.toString(Arrays.copyOfRange(arr, l, r + 1))), ANSI_GREEN));
    }

    public void sort(int[] arr, int l, int r) {
        if (l < r) {
            var m = l + (r - l) / 2;

            System.out.println(colorize("Division du tableau : %s en deux moitiés à l'index %d".formatted(
                    Arrays.toString(Arrays.copyOfRange(arr, l, r + 1)), m), ANSI_BLUE));

            sort(arr, l, m);
            sort(arr, m + 1, r);

            merge(arr, l, m, r);
        }
    }

    public static void main(String[] args) {
        var arr = new int[]{12, 11, 13, 5, 6, 7};
        System.out.println("Tableau initial : " + Arrays.toString(arr));

        var ob = new MergeSort();
        ob.sort(arr, 0, arr.length - 1);

        System.out.println("\nTableau trié : " + Arrays.toString(arr));
    }
}
