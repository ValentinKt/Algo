package com.algo.sorting.heap;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe HeapSort implémente l'algorithme de tri par tas.
 */
public class HeapSort {

    /**
     * La méthode principale pour trier un tableau en utilisant le tri par tas.
     * @param array le tableau à trier.
     */
    public void sort(int[] array) {
        var length = array.length;
        System.out.println(colorize("Début du tri par tas sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        System.out.println(colorize("\nConstruction du tas initial :", ANSI_YELLOW));
        for (var parentIndex = length / 2 - 1; parentIndex >= 0; parentIndex--) {
            heapify(array, length, parentIndex);
        }
        System.out.println(colorize("Tas initial construit : %s".formatted(Arrays.toString(array)), ANSI_GREEN));

        System.out.println(colorize("\nExtraction des éléments du tas :", ANSI_YELLOW));
        for (var lastElementIndex = length - 1; lastElementIndex > 0; lastElementIndex--) {
            System.out.println(colorize("\nItération %d:".formatted(length - lastElementIndex), ANSI_PURPLE));
            
            System.out.println(colorize("  Échange de la racine %d avec le dernier élément %d".formatted(array[0], array[lastElementIndex]), ANSI_RED));
            var temporaryValue = array[0];
            array[0] = array[lastElementIndex];
            array[lastElementIndex] = temporaryValue;
            
            System.out.println("  Tableau après échange : %s".formatted(Arrays.toString(array)));
            System.out.println(colorize("  L'élément %d est maintenant à sa place triée.".formatted(array[lastElementIndex]), ANSI_GREEN));

            System.out.println(colorize("  Réorganisation du tas réduit (taille %d)".formatted(lastElementIndex), ANSI_CYAN));
            heapify(array, lastElementIndex, 0);
            System.out.println("  Tas réorganisé : %s".formatted(Arrays.toString(Arrays.copyOf(array, lastElementIndex))));
        }
        System.out.println(colorize("\nTri par tas terminé. Tableau trié : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    private void heapify(int[] array, int heapSize, int rootIndex) {
        System.out.println("    heapify sur le sous-arbre racine à l'index %d -> %d".formatted(rootIndex, array[rootIndex]));
        var largestIndex = rootIndex;
        var leftChildIndex = 2 * rootIndex + 1;
        var rightChildIndex = 2 * rootIndex + 2;

        if (leftChildIndex < heapSize) {
            System.out.println("      Comparaison de la racine %d avec l'enfant gauche %d".formatted(array[largestIndex], array[leftChildIndex]));
            if (array[leftChildIndex] > array[largestIndex]) {
                System.out.println("        -> L'enfant gauche est plus grand.");
                largestIndex = leftChildIndex;
            }
        }

        if (rightChildIndex < heapSize) {
            System.out.println("      Comparaison de la racine/plus grand %d avec l'enfant droit %d".formatted(array[largestIndex], array[rightChildIndex]));
            if (array[rightChildIndex] > array[largestIndex]) {
                System.out.println("        -> L'enfant droit est plus grand.");
                largestIndex = rightChildIndex;
            }
        }

        if (largestIndex != rootIndex) {
            System.out.println(colorize("      Le plus grand élément n'est pas la racine. Échange de %d et %d".formatted(array[rootIndex], array[largestIndex]), ANSI_RED));
            var temporaryValue = array[rootIndex];
            array[rootIndex] = array[largestIndex];
            array[largestIndex] = temporaryValue;
            System.out.println("      Sous-arbre après échange : %s".formatted(Arrays.toString(array)));

            heapify(array, heapSize, largestIndex);
        } else {
            System.out.println("      La racine est le plus grand élément. Aucune modification nécessaire.");
        }
    }

    public static void main(String[] args) {
        var numbers = new int[]{12, 11, 13, 5, 6, 7};
        var heapSorter = new HeapSort();
        heapSorter.sort(numbers);
    }
}
