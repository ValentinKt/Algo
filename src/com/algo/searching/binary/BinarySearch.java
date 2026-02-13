package com.algo.searching.binary;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe BinarySearch implémente l'algorithme de recherche binaire.
 */
public class BinarySearch {

    /**
     * Méthode pour effectuer une recherche binaire sur un tableau trié.
     * @param arr le tableau trié dans lequel chercher.
     * @param x l'élément à chercher.
     * @return l'index de x dans le tableau, ou -1 s'il n'est pas trouvé.
     */
    public int binarySearch(int[] arr, int x) {
        int l = 0, r = arr.length - 1;
        System.out.println(ANSI_BLUE + "Début de la recherche binaire pour l'élément " + x + " dans le tableau : " + ANSI_RESET + Arrays.toString(arr));

        while (l <= r) {
            int m = l + (r - l) / 2;
            System.out.println(ANSI_YELLOW + "\nIntervalle de recherche : de l'index " + l + " à " + r + ANSI_RESET);
            System.out.println("  Point milieu à l'index " + m + ", valeur = " + arr[m]);

            // Vérifier si x est présent au milieu
            if (arr[m] == x) {
                System.out.println(ANSI_GREEN + "  Élément trouvé à l'index " + m + ANSI_RESET);
                return m;
            }

            // Si x est plus grand, ignorer la moitié gauche
            if (arr[m] < x) {
                System.out.println(ANSI_CYAN + "  " + x + " est plus grand que " + arr[m] + ". On ignore la moitié gauche." + ANSI_RESET);
                l = m + 1;
            }
            // Si x est plus petit, ignorer la moitié droite
            else {
                System.out.println(ANSI_CYAN + "  " + x + " est plus petit que " + arr[m] + ". On ignore la moitié droite." + ANSI_RESET);
                r = m - 1;
            }
        }

        // si on arrive ici, alors l'élément n'était pas présent
        System.out.println(ANSI_RED + "\nL'élément " + x + " n'a pas été trouvé dans le tableau." + ANSI_RESET);
        return -1;
    }

    /**
     * Méthode principale pour tester l'implémentation de la recherche binaire.
     * @param args arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        BinarySearch ob = new BinarySearch();
        int[] arr = {2, 3, 4, 10, 40}; // Le tableau doit être trié
        int x = 10;
        int result = ob.binarySearch(arr, x);
        if (result == -1)
            System.out.println(ANSI_RED + "L'élément n'est pas présent dans le tableau" + ANSI_RESET);
        else
            System.out.println(ANSI_GREEN + "L'élément est présent à l'index " + result + ANSI_RESET);

        x = 5;
        result = ob.binarySearch(arr, x);
        if (result == -1)
            System.out.println(ANSI_RED + "L'élément n'est pas présent dans le tableau" + ANSI_RESET);
        else
            System.out.println(ANSI_GREEN + "L'élément est présent à l'index " + result + ANSI_RESET);
    }
}
