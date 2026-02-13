package com.algo.sorting.quick;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

public class QuickSort {

    /**
     * Méthode principale pour trier un tableau en utilisant l'algorithme QuickSort.
     */
    private void quickSort(int[] arr, int low, int high) {
        System.out.println(colorize("Appel de quickSort sur le sous-tableau de %d à %d".formatted(low, high), ANSI_BLUE));

        if (low < high) {
            System.out.println(colorize("Partitionnement du sous-tableau de %d à %d".formatted(low, high), ANSI_YELLOW));
            var pi = partition(arr, low, high);
            System.out.println(colorize("Pivot positionné à l'indice: %d".formatted(pi), ANSI_GREEN));

            System.out.print(colorize("Tableau après partitionnement: ", ANSI_CYAN));
            printArray(arr);

            System.out.println(colorize("Tri du sous-tableau gauche de %d à %d".formatted(low, pi - 1), ANSI_PURPLE));
            quickSort(arr, low, pi - 1);

            System.out.println(colorize("Tri du sous-tableau droit de %d à %d".formatted(pi + 1, high), ANSI_PURPLE));
            quickSort(arr, pi + 1, high);
        } else {
            System.out.println(colorize("Sous-tableau de %d à %d déjà trié.".formatted(low, high), ANSI_GREEN));
        }
    }

    private int partition(int[] arr, int low, int high) {
        var pivot = arr[high];
        System.out.println(colorize("Pivot choisi: %d".formatted(pivot), ANSI_YELLOW));

        var i = low - 1;

        for (var j = low; j < high; j++) {
            System.out.println(colorize("Comparaison de arr[%d] = %d avec pivot %d".formatted(j, arr[j], pivot), ANSI_CYAN));

            if (arr[j] < pivot) {
                i++;
                System.out.println(colorize("Échange de arr[%d] = %d avec arr[%d] = %d".formatted(i, arr[i], j, arr[j]), ANSI_RED));
                swap(arr, i, j);
                System.out.print(colorize("Tableau après échange: ", ANSI_CYAN));
                printArray(arr);
            }
        }

        System.out.println(colorize("Placement du pivot à l'indice %d".formatted(i + 1), ANSI_GREEN));
        swap(arr, i + 1, high);
        System.out.print(colorize("Tableau après placement du pivot: ", ANSI_CYAN));
        printArray(arr);

        return i + 1;
    }

    private void swap(int[] array, int i, int j) {
        var idx1 = Math.clamp(i, 0, array.length - 1);
        var idx2 = Math.clamp(j, 0, array.length - 1);

        System.out.println(colorize("Échange des éléments aux indices %d et %d".formatted(idx1, idx2), ANSI_RED));

        var temp = array[idx1];
        array[idx1] = array[idx2];
        array[idx2] = temp;
    }

    private void printArray(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    public void sort(int[] array) {
        if (array == null || array.length <= 1) {
            System.out.println(colorize("Tableau vide ou déjà trié.", ANSI_GREEN));
            return;
        }
        System.out.println(colorize("Début du tri QuickSort:", ANSI_BLUE));
        quickSort(array, 0, array.length - 1);
        System.out.println(colorize("Fin du tri QuickSort.", ANSI_BLUE));
    }

    public static void main(String[] args) {
        var sorter = new QuickSort();
        var data = new int[]{12, 7, 14, 9, 10, 11, 6};
        System.out.println("Tableau initial : " + Arrays.toString(data));
        sorter.sort(data);
        System.out.println("Tableau trié : " + Arrays.toString(data));
    }
}
