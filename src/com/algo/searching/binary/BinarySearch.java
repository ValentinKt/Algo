package com.algo.searching.binary;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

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
        var l = 0;
        var r = arr.length - 1;
        System.out.println(colorize("Début de la recherche binaire pour l'élément %d dans le tableau : %s".formatted(x, Arrays.toString(arr)), ANSI_BLUE));

        while (l <= r) {
            var m = l + (r - l) / 2;
            System.out.println(colorize("\nIntervalle de recherche : de l'index %d à %d".formatted(l, r), ANSI_YELLOW));
            System.out.println("  Point milieu à l'index %d, valeur = %d".formatted(m, arr[m]));

            if (arr[m] == x) {
                System.out.println(colorize("  Élément trouvé à l'index %d".formatted(m), ANSI_GREEN));
                return m;
            }

            if (arr[m] < x) {
                System.out.println(colorize("  %d est plus grand que %d. On ignore la moitié gauche.".formatted(x, arr[m]), ANSI_CYAN));
                l = m + 1;
            } else {
                System.out.println(colorize("  %d est plus petit que %d. On ignore la moitié droite.".formatted(x, arr[m]), ANSI_CYAN));
                r = m - 1;
            }
        }

        System.out.println(colorize("\nL'élément %d n'a pas été trouvé dans le tableau.".formatted(x), ANSI_RED));
        return -1;
    }

    public static void main(String[] args) {
        var ob = new BinarySearch();
        var arr = new int[]{2, 3, 4, 10, 40}; // Le tableau doit être trié
        var x = 10;
        var result = ob.binarySearch(arr, x);
        
        if (result == -1) {
            System.out.println(colorize("L'élément n'est pas présent dans le tableau", ANSI_RED));
        } else {
            System.out.println(colorize("L'élément est présent à l'index %d".formatted(result), ANSI_GREEN));
        }

        x = 5;
        result = ob.binarySearch(arr, x);
        if (result == -1) {
            System.out.println(colorize("L'élément n'est pas présent dans le tableau", ANSI_RED));
        } else {
            System.out.println(colorize("L'élément est présent à l'index %d".formatted(result), ANSI_GREEN));
        }
    }
}
