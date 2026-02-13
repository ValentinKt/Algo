package com.algo.sorting.quick;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

public class QuickSort {

    /**
     * Méthode principale pour trier un tableau en utilisant l'algorithme QuickSort.
     */
    void quickSort(int[] arr, int low, int high) {
        System.out.println(ANSI_BLUE + "Appel de quickSort sur le sous-tableau de " + low + " à " + high + ANSI_RESET);

        if (low < high) {
            // Partitionner le tableau et obtenir l'indice du pivot
            System.out.println(ANSI_YELLOW + "Partitionnement du sous-tableau de " + low + " à " + high + ANSI_RESET);
            int pi = partition(arr, low, high);
            System.out.println(ANSI_GREEN + "Pivot positionné à l'indice: " + pi + ANSI_RESET);

            // Afficher le tableau après partitionnement
            System.out.print(ANSI_CYAN + "Tableau après partitionnement: " + ANSI_RESET);
            printArray(arr);

            // Trier récursivement les sous-tableaux
            System.out.println(ANSI_PURPLE + "Tri du sous-tableau gauche de " + low + " à " + (pi - 1) + ANSI_RESET);
            quickSort(arr, low, pi - 1);

            System.out.println(ANSI_PURPLE + "Tri du sous-tableau droit de " + (pi + 1) + " à " + high + ANSI_RESET);
            quickSort(arr, pi + 1, high);
        } else {
            System.out.println(ANSI_GREEN + "Sous-tableau de " + low + " à " + high + " déjà trié." + ANSI_RESET);
        }
    }

    /**
     * Méthode pour partitionner le tableau autour d'un pivot.
     */
    int partition(int[] arr, int low, int high) {
        // Choisir le dernier élément comme pivot
        int pivot = arr[high];
        System.out.println(ANSI_YELLOW + "Pivot choisi: " + pivot + ANSI_RESET);

        // Index du plus petit élément
        int i = low - 1;

        for (int j = low; j < high; j++) {
            System.out.println(ANSI_CYAN + "Comparaison de arr[" + j + "] = " + arr[j] + " avec pivot " + pivot + ANSI_RESET);

            // Si l'élément actuel est plus petit que le pivot
            if (arr[j] < pivot) {
                i++;
                System.out.println(ANSI_RED + "Échange de arr[" + i + "] = " + arr[i] + " avec arr[" + j + "] = " + arr[j] + ANSI_RESET);
                swap(arr, i, j);
                System.out.print(ANSI_CYAN + "Tableau après échange: " + ANSI_RESET);
                printArray(arr);
            }
        }

        // Placer le pivot à la bonne position
        System.out.println(ANSI_GREEN + "Placement du pivot à l'indice " + (i + 1) + ANSI_RESET);
        swap(arr, i + 1, high);
        System.out.print(ANSI_CYAN + "Tableau après placement du pivot: " + ANSI_RESET);
        printArray(arr);

        return i + 1;
    }

    /**
     * Échange deux éléments dans le tableau.
     */
    private void swap(int[] array, int i, int j) {
        // Math.clamp garantit que les indices restent dans les bornes du tableau
        int idx1 = Math.clamp(i, 0, array.length - 1);
        int idx2 = Math.clamp(j, 0, array.length - 1);

        System.out.println(ANSI_RED + "Échange des éléments aux indices " + idx1 + " et " + idx2 + ANSI_RESET);

        int temp = array[idx1];
        array[idx1] = array[idx2];
        array[idx2] = temp;
    }

    /**
     * Méthode utilitaire pour imprimer le tableau.
     */
    private void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    /**
     * Méthode publique pour démarrer le tri.
     */
    public void sort(int[] array) {
        if (array == null || array.length <= 1) {
            System.out.println(ANSI_GREEN + "Tableau vide ou déjà trié." + ANSI_RESET);
            return;
        }
        System.out.println(ANSI_BLUE + "Début du tri QuickSort:" + ANSI_RESET);
        quickSort(array, 0, array.length - 1);
        System.out.println(ANSI_BLUE + "Fin du tri QuickSort." + ANSI_RESET);
    }

    public static void main(String[] args) {
        QuickSort sorter = new QuickSort();
        int[] data = {12, 7, 14, 9, 10, 11, 6};
        System.out.println("Tableau initial : " + Arrays.toString(data));
        sorter.sort(data);
        System.out.println("Tableau trié : " + Arrays.toString(data));
    }
}
