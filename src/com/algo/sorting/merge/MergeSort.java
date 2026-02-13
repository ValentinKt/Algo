package com.algo.sorting.merge;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe MergeSort implémente l'algorithme de tri fusion.
 */
public class MergeSort {

    /**
     * Méthode principale qui fusionne deux sous-tableaux de arr[].
     * @param arr le tableau à trier.
     * @param l l'index de début.
     * @param m l'index du milieu.
     * @param r l'index de fin.
     */
    void merge(int[] arr, int l, int m, int r) {
        // Trouver les tailles des deux sous-tableaux à fusionner
        int n1 = m - l + 1;
        int n2 = r - m;

        System.out.println(ANSI_YELLOW + "\nFusion des sous-tableaux : " + ANSI_RESET + Arrays.toString(Arrays.copyOfRange(arr, l, m + 1)) + " et " + Arrays.toString(Arrays.copyOfRange(arr, m + 1, r + 1)));

        /* Créer des tableaux temporaires */
        int[] L = new int[n1];
        int[] R = new int[n2];

        /* Copier les données dans les tableaux temporaires */
        for (int i = 0; i < n1; ++i)
            L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j)
            R[j] = arr[m + 1 + j];

        System.out.println(ANSI_CYAN + "  Sous-tableau gauche : " + ANSI_RESET + Arrays.toString(L));
        System.out.println(ANSI_CYAN + "  Sous-tableau droit : " + ANSI_RESET + Arrays.toString(R));

        /* Fusionner les tableaux temporaires */

        // Index initiaux des premier et second sous-tableaux
        int i = 0, j = 0;

        // Index initial du sous-tableau fusionné
        int k = l;
        while (i < n1 && j < n2) {
            System.out.println(ANSI_PURPLE + "  Comparaison de " + L[i] + " (gauche) et " + R[j] + " (droit)" + ANSI_RESET);
            if (L[i] <= R[j]) {
                System.out.println("    -> " + L[i] + " est plus petit ou égal, on l'ajoute au tableau fusionné.");
                arr[k] = L[i];
                i++;
            } else {
                System.out.println("    -> " + R[j] + " est plus petit, on l'ajoute au tableau fusionné.");
                arr[k] = R[j];
                j++;
            }
            k++;
            System.out.println(ANSI_GREEN + "  État actuel du tableau fusionné (partiel) : " + ANSI_RESET + Arrays.toString(Arrays.copyOfRange(arr, l, k)));
        }

        /* Copier les éléments restants de L[] si nécessaire */
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        /* Copier les éléments restants de R[] si nécessaire */
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
        System.out.println(ANSI_GREEN + "Sous-tableaux fusionnés : " + ANSI_RESET + Arrays.toString(Arrays.copyOfRange(arr, l, r + 1)));
    }

    /**
     * La fonction principale qui trie arr[l..r] en utilisant le tri fusion.
     * @param arr le tableau à trier.
     * @param l l'index de début.
     * @param r l'index de fin.
     */
    public void sort(int[] arr, int l, int r) {
        if (l < r) {
            // Trouver le point milieu
            int m = l + (r - l) / 2;

            System.out.println(ANSI_BLUE + "Division du tableau : " + ANSI_RESET + Arrays.toString(Arrays.copyOfRange(arr, l, r + 1)) + " en deux moitiés à l'index " + m);

            // Trier la première et la seconde moitié
            sort(arr, l, m);
            sort(arr, m + 1, r);

            // Fusionner les moitiés triées
            merge(arr, l, m, r);
        }
    }

    /**
     * Méthode principale pour tester l'implémentation du tri fusion.
     * @param args arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        System.out.println("Tableau initial : " + Arrays.toString(arr));

        MergeSort ob = new MergeSort();
        ob.sort(arr, 0, arr.length - 1);

        System.out.println("\nTableau trié : " + Arrays.toString(arr));
    }
}
