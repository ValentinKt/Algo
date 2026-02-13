package com.algo.sorting.heap;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe HeapSort implémente l'algorithme de tri par tas.
 */
public class HeapSort {

    /**
     * La méthode principale pour trier un tableau de taille n en utilisant le tri par tas.
     * @param arr le tableau à trier.
     */
    public void sort(int[] arr) {
        int n = arr.length;
        System.out.println(ANSI_BLUE + "Début du tri par tas sur le tableau : " + ANSI_RESET + Arrays.toString(arr));

        // Construire le tas (réorganiser le tableau)
        System.out.println(ANSI_YELLOW + "\nConstruction du tas initial :" + ANSI_RESET);
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        System.out.println(ANSI_GREEN + "Tas initial construit : " + ANSI_RESET + Arrays.toString(arr));

        // Extraire un par un les éléments du tas
        System.out.println(ANSI_YELLOW + "\nExtraction des éléments du tas :" + ANSI_RESET);
        for (int i = n - 1; i > 0; i--) {
            System.out.println(ANSI_PURPLE + "\nItération " + (n - i) + ":" + ANSI_RESET);
            // Déplacer la racine actuelle à la fin
            System.out.println(ANSI_RED + "  Échange de la racine " + arr[0] + " avec le dernier élément " + arr[i] + ANSI_RESET);
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            System.out.println("  Tableau après échange : " + Arrays.toString(arr));
            System.out.println(ANSI_GREEN + "  L'élément " + arr[i] + " est maintenant à sa place triée." + ANSI_RESET);

            // appeler max heapify sur le tas réduit
            System.out.println(ANSI_CYAN + "  Réorganisation du tas réduit (taille " + i + ")" + ANSI_RESET);
            heapify(arr, i, 0);
            System.out.println("  Tas réorganisé : " + Arrays.toString(Arrays.copyOf(arr, i)));
        }
        System.out.println(ANSI_BLUE + "\nTri par tas terminé. Tableau trié : " + ANSI_RESET + Arrays.toString(arr));
    }

    /**
     * Pour entasser un sous-arbre avec la racine à l'index i.
     * n est la taille du tas.
     * @param arr le tableau représentant le tas.
     * @param n la taille du tas.
     * @param i l'index de la racine du sous-arbre.
     */
    void heapify(int[] arr, int n, int i) {
        System.out.println("    heapify sur le sous-arbre racine à l'index " + i + " -> " + arr[i]);
        int largest = i; // Initialiser le plus grand comme racine
        int l = 2 * i + 1; // gauche = 2*i + 1
        int r = 2 * i + 2; // droit = 2*i + 2

        // Si l'enfant gauche est plus grand que la racine
        if (l < n) {
            System.out.println("      Comparaison de la racine " + arr[largest] + " avec l'enfant gauche " + arr[l]);
            if (arr[l] > arr[largest]) {
                System.out.println("        -> L'enfant gauche est plus grand.");
                largest = l;
            }
        }

        // Si l'enfant droit est plus grand que le plus grand jusqu'à présent
        if (r < n) {
            System.out.println("      Comparaison de la racine/plus grand " + arr[largest] + " avec l'enfant droit " + arr[r]);
            if (arr[r] > arr[largest]) {
                System.out.println("        -> L'enfant droit est plus grand.");
                largest = r;
            }
        }

        // Si le plus grand n'est pas la racine
        if (largest != i) {
            System.out.println(ANSI_RED + "      Le plus grand élément n'est pas la racine. Échange de " + arr[i] + " et " + arr[largest] + ANSI_RESET);
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            System.out.println("      Sous-arbre après échange : " + Arrays.toString(arr));

            // Entasser récursivement le sous-arbre affecté
            heapify(arr, n, largest);
        } else {
            System.out.println("      La racine est le plus grand élément. Aucune modification nécessaire.");
        }
    }

    /**
     * Méthode principale pour tester l'implémentation du tri par tas.
     * @param args arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        HeapSort ob = new HeapSort();
        ob.sort(arr);
    }
}
