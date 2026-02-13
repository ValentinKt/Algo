package com.algo.sorting.bubble;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe BubbleSort implémente l'algorithme de tri à bulles.
 */
public class BubbleSort {

    /**
     * Méthode principale pour trier un tableau en utilisant le tri à bulles.
     * @param arr le tableau d'entiers à trier.
     */
    public void bubbleSort(int[] arr) {
        int n = arr.length;
        System.out.println(ANSI_BLUE + "Début du tri à bulles sur le tableau : " + ANSI_RESET + Arrays.toString(arr));
        for (int i = 0; i < n - 1; i++) {
            System.out.println(ANSI_PURPLE + "\nItération " + (i + 1) + ":" + ANSI_RESET);
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                System.out.println(ANSI_CYAN + "  Comparaison de " + arr[j] + " et " + arr[j + 1] + ANSI_RESET);
                if (arr[j] > arr[j + 1]) {
                    // Échanger arr[j] et arr[j+1]
                    System.out.println(ANSI_RED + "    -> Échange de " + arr[j] + " et " + arr[j + 1] + ANSI_RESET);
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                    System.out.println(ANSI_YELLOW + "    Tableau après échange : " + ANSI_RESET + Arrays.toString(arr));
                }
            }
            // Si aucun échange n'a été fait dans cette itération, le tableau est déjà trié.
            if (!swapped) {
                System.out.println(ANSI_GREEN + "Aucun échange lors de cette itération, le tableau est trié." + ANSI_RESET);
                break;
            }
            System.out.println(ANSI_GREEN + "Tableau à la fin de l'itération " + (i + 1) + ": " + ANSI_RESET + Arrays.toString(arr));
        }
        System.out.println(ANSI_BLUE + "\nTri à bulles terminé. Tableau trié : " + ANSI_RESET + Arrays.toString(arr));
    }

    /**
     * Méthode principale pour tester l'implémentation du tri à bulles.
     * @param args arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        BubbleSort ob = new BubbleSort();
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        ob.bubbleSort(arr);
    }
}
