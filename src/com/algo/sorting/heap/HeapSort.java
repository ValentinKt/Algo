package com.algo.sorting.heap;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe HeapSort implémente l'algorithme de tri par tas.
 */
public class HeapSort {

    /**
     * La méthode principale pour trier un tableau en utilisant le tri par tas.
     * @param arr le tableau à trier.
     */
    public void sort(int[] arr) {
        var n = arr.length;
        System.out.println(colorize("Début du tri par tas sur le tableau : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));

        System.out.println(colorize("\nConstruction du tas initial :", ANSI_YELLOW));
        for (var i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        System.out.println(colorize("Tas initial construit : %s".formatted(Arrays.toString(arr)), ANSI_GREEN));

        System.out.println(colorize("\nExtraction des éléments du tas :", ANSI_YELLOW));
        for (var i = n - 1; i > 0; i--) {
            System.out.println(colorize("\nItération %d:".formatted(n - i), ANSI_PURPLE));
            
            System.out.println(colorize("  Échange de la racine %d avec le dernier élément %d".formatted(arr[0], arr[i]), ANSI_RED));
            var temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            
            System.out.println("  Tableau après échange : %s".formatted(Arrays.toString(arr)));
            System.out.println(colorize("  L'élément %d est maintenant à sa place triée.".formatted(arr[i]), ANSI_GREEN));

            System.out.println(colorize("  Réorganisation du tas réduit (taille %d)".formatted(i), ANSI_CYAN));
            heapify(arr, i, 0);
            System.out.println("  Tas réorganisé : %s".formatted(Arrays.toString(Arrays.copyOf(arr, i))));
        }
        System.out.println(colorize("\nTri par tas terminé. Tableau trié : %s".formatted(Arrays.toString(arr)), ANSI_BLUE));
    }

    private void heapify(int[] arr, int n, int i) {
        System.out.println("    heapify sur le sous-arbre racine à l'index %d -> %d".formatted(i, arr[i]));
        var largest = i;
        var l = 2 * i + 1;
        var r = 2 * i + 2;

        if (l < n) {
            System.out.println("      Comparaison de la racine %d avec l'enfant gauche %d".formatted(arr[largest], arr[l]));
            if (arr[l] > arr[largest]) {
                System.out.println("        -> L'enfant gauche est plus grand.");
                largest = l;
            }
        }

        if (r < n) {
            System.out.println("      Comparaison de la racine/plus grand %d avec l'enfant droit %d".formatted(arr[largest], arr[r]));
            if (arr[r] > arr[largest]) {
                System.out.println("        -> L'enfant droit est plus grand.");
                largest = r;
            }
        }

        if (largest != i) {
            System.out.println(colorize("      Le plus grand élément n'est pas la racine. Échange de %d et %d".formatted(arr[i], arr[largest]), ANSI_RED));
            var swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            System.out.println("      Sous-arbre après échange : %s".formatted(Arrays.toString(arr)));

            heapify(arr, n, largest);
        } else {
            System.out.println("      La racine est le plus grand élément. Aucune modification nécessaire.");
        }
    }

    public static void main(String[] args) {
        var arr = new int[]{12, 11, 13, 5, 6, 7};
        var ob = new HeapSort();
        ob.sort(arr);
    }
}
