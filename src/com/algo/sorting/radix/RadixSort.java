package com.algo.sorting.radix;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe RadixSort implémente l'algorithme de tri radix.
 */
public class RadixSort {

    // Une méthode pour obtenir la valeur maximale dans arr[]
    static int getMax(int[] arr, int n) {
        int mx = arr[0];
        for (int i = 1; i < n; i++)
            if (arr[i] > mx)
                mx = arr[i];
        return mx;
    }

    // Une fonction pour faire le tri par comptage de arr[] selon le chiffre représenté par exp.
    void countSort(int[] arr, int n, int exp) {
        int[] output = new int[n]; // tableau de sortie
        int i;
        int[] count = new int[10];
        Arrays.fill(count, 0);

        System.out.println(ANSI_PURPLE + "\nTri par comptage pour le chiffre à la position " + exp + ANSI_RESET);
        System.out.println("Tableau actuel : " + Arrays.toString(arr));

        // Stocker le comptage des occurrences dans count[]
        for (i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }
        System.out.println(ANSI_CYAN + "  Tableau de comptage des chiffres : " + ANSI_RESET + Arrays.toString(count));


        // Changer count[i] pour qu'il contienne la position réelle de ce chiffre dans output[]
        for (i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        System.out.println(ANSI_CYAN + "  Tableau de comptage cumulatif : " + ANSI_RESET + Arrays.toString(count));

        // Construire le tableau de sortie
        for (i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }
        System.out.println(ANSI_GREEN + "  Tableau de sortie après tri sur ce chiffre : " + ANSI_RESET + Arrays.toString(output));


        // Copier le tableau de sortie dans arr[], pour que arr[] contienne maintenant les nombres triés selon le chiffre actuel
        for (i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    /**
     * La fonction principale pour trier arr[] de taille n en utilisant le tri Radix.
     * @param arr le tableau à trier.
     */
    public void radixSort(int[] arr) {
        int n = arr.length;
        System.out.println(ANSI_BLUE + "Début du tri Radix sur le tableau : " + ANSI_RESET + Arrays.toString(arr));
        // Trouver le nombre maximum pour connaître le nombre de chiffres
        int m = getMax(arr, n);
        System.out.println("Le nombre maximum est " + m);

        // Faire le tri par comptage pour chaque chiffre. Notez qu'au lieu de passer le numéro de chiffre, exp est passé.
        // exp est 10^i où i est le numéro de chiffre actuel.
        for (int exp = 1; m / exp > 0; exp *= 10) {
            countSort(arr, n, exp);
        }
        System.out.println(ANSI_BLUE + "\nTri Radix terminé. Tableau trié : " + ANSI_RESET + Arrays.toString(arr));
    }

    /**
     * Méthode principale pour tester l'implémentation du tri Radix.
     * @param args arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        RadixSort ob = new RadixSort();
        int[] arr = {170, 45, 75, 90, 802, 24, 2, 66};
        ob.radixSort(arr);
    }
}
