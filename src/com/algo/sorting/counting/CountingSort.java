package com.algo.sorting.counting;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe CountingSort implémente l'algorithme de tri par comptage.
 */
public class CountingSort {

    /**
     * Méthode pour trier un tableau en utilisant le tri par comptage.
     * @param arr le tableau d'entiers à trier.
     */
    public void countingSort(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }

        System.out.println(ANSI_BLUE + "Début du tri par comptage sur le tableau : " + ANSI_RESET + Arrays.toString(arr));

        // Trouver la valeur maximale dans le tableau pour déterminer la taille du tableau de comptage
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("La valeur maximale dans le tableau est : " + max);

        // Créer le tableau de comptage pour stocker le nombre de chaque élément
        int[] count = new int[max + 1];
        System.out.println("Création d'un tableau de comptage de taille " + (max + 1));

        // Stocker le comptage de chaque caractère
        System.out.println(ANSI_YELLOW + "\nRemplissage du tableau de comptage :" + ANSI_RESET);
        for (int num : arr) {
            count[num]++;
            System.out.println("  L'élément " + num + " est trouvé. Tableau de comptage : " + Arrays.toString(count));
        }

        // Modifier le tableau de comptage pour que chaque élément à chaque index
        // stocke la somme des comptages précédents.
        System.out.println(ANSI_YELLOW + "\nModification du tableau de comptage pour avoir les positions cumulées :" + ANSI_RESET);
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
            System.out.println("  Position cumulative pour les éléments <= " + i + " : " + count[i]);
        }
        System.out.println("Tableau de comptage modifié : " + Arrays.toString(count));

        // Créer le tableau de sortie
        int[] output = new int[arr.length];
        System.out.println(ANSI_YELLOW + "\nConstruction du tableau de sortie :" + ANSI_RESET);

        // Construire le tableau de sortie en plaçant les éléments à leur bonne position
        for (int i = arr.length - 1; i >= 0; i--) {
            int num = arr[i];
            System.out.println(ANSI_CYAN + "  Traitement de l'élément " + num + " du tableau original (de la fin vers le début)." + ANSI_RESET);
            System.out.println("    La position de " + num + " dans le tableau de sortie est " + (count[num] - 1));
            output[count[num] - 1] = num;
            count[num]--; // décrémenter le comptage pour les éléments dupliqués
            System.out.println(ANSI_GREEN + "    Tableau de sortie après placement : " + ANSI_RESET + Arrays.toString(output));
            System.out.println("    Tableau de comptage après décrémentation : " + Arrays.toString(count));
        }

        // Copier le tableau de sortie dans le tableau original
        System.out.println(ANSI_YELLOW + "\nCopie du tableau de sortie dans le tableau original." + ANSI_RESET);
        for (int i = 0; i < arr.length; i++) {
            arr[i] = output[i];
        }

        System.out.println(ANSI_BLUE + "\nTri par comptage terminé. Tableau trié : " + ANSI_RESET + Arrays.toString(arr));
    }

    /**
     * Méthode principale pour tester l'implémentation du tri par comptage.
     * @param args arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        CountingSort ob = new CountingSort();
        int[] arr = {4, 2, 2, 8, 3, 3, 1};
        ob.countingSort(arr);
    }
}
