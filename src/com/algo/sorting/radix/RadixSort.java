package com.algo.sorting.radix;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe RadixSort implémente l'algorithme de tri radix.
 */
public class RadixSort {

    private static int getMax(int[] arr, int n) {
        var mx = arr[0];
        for (var i = 1; i < n; i++)
            if (arr[i] > mx) mx = arr[i];
        return mx;
    }

    private void countSort(int[] arr, int n, int exp) {
        var output = new int[n];
        var count = new int[10];

        System.out.println(colorize("\nTri par comptage pour le chiffre à la position %d".formatted(exp), ANSI_PURPLE));
        System.out.println("Tableau actuel : %s".formatted(Arrays.toString(arr)));

        for (var i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }
        System.out.println(colorize("  Tableau de comptage des chiffres : ", ANSI_CYAN) + Arrays.toString(count));

        for (var i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        System.out.println(colorize("  Tableau de comptage cumulatif : ", ANSI_CYAN) + Arrays.toString(count));

        for (var i = n - 1; i >= 0; i--) {
            var digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }
        System.out.println(colorize("  Tableau de sortie après tri sur ce chiffre : ", ANSI_GREEN) + Arrays.toString(output));

        System.arraycopy(output, 0, arr, 0, n);
    }

    public void radixSort(int[] arr) {
        var n = arr.length;
        if (n == 0) return;
        
        System.out.println(colorize("Début du tri Radix sur le tableau : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));
        var m = getMax(arr, n);
        System.out.println("Le nombre maximum est %d".formatted(m));

        for (var exp = 1; m / exp > 0; exp *= 10) {
            countSort(arr, n, exp);
        }
        System.out.println(colorize("\nTri Radix terminé. Tableau trié : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var ob = new RadixSort();
        var arr = new int[]{170, 45, 75, 90, 802, 24, 2, 66};
        ob.radixSort(arr);
    }
}
