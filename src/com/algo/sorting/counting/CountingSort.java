package com.algo.sorting.counting;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe CountingSort implémente l'algorithme de tri par comptage.
 */
public class CountingSort {

    /**
     * Méthode pour trier un tableau en utilisant le tri par comptage.
     * @param arr le tableau d'entiers à trier.
     */
    public void countingSort(int[] arr) {
        if (arr == null || arr.length == 0) return;

        System.out.println(colorize("Début du tri par comptage sur le tableau : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));

        var max = Arrays.stream(arr).max().orElse(0);
        System.out.println("La valeur maximale dans le tableau est : %d".formatted(max));

        var count = new int[max + 1];
        System.out.println("Création d'un tableau de comptage de taille %d".formatted(max + 1));

        System.out.println(colorize("\nRemplissage du tableau de comptage :", ANSI_YELLOW));
        for (var num : arr) {
            count[num]++;
            System.out.println("  L'élément %d est trouvé. Tableau de comptage : %s".formatted(num, Arrays.toString(count)));
        }

        System.out.println(colorize("\nModification du tableau de comptage pour avoir les positions cumulées :", ANSI_YELLOW));
        for (var i = 1; i <= max; i++) {
            count[i] += count[i - 1];
            System.out.println("  Position cumulative pour les éléments <= %d : %d".formatted(i, count[i]));
        }
        System.out.println("Tableau de comptage modifié : %s".formatted(Arrays.toString(count)));

        var output = new int[arr.length];
        System.out.println(colorize("\nConstruction du tableau de sortie :", ANSI_YELLOW));

        for (var i = arr.length - 1; i >= 0; i--) {
            var num = arr[i];
            System.out.println(colorize("  Traitement de l'élément %d du tableau original (de la fin vers le début).".formatted(num), ANSI_CYAN));
            System.out.println("    La position de %d dans le tableau de sortie est %d".formatted(num, count[num] - 1));
            output[count[num] - 1] = num;
            count[num]--;
            System.out.println(colorize("    Tableau de sortie après placement : %s".formatted(Arrays.toString(output)), ANSI_GREEN));
            System.out.println("    Tableau de comptage après décrémentation : %s".formatted(Arrays.toString(count)));
        }

        System.arraycopy(output, 0, arr, 0, arr.length);

        System.out.println(colorize("\nTri par comptage terminé. Tableau trié : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));
    }

    public static void main(String[] args) {
        var ob = new CountingSort();
        var arr = new int[]{4, 2, 2, 8, 3, 3, 1};
        ob.countingSort(arr);
    }
}
