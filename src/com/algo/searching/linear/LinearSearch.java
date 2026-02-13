package com.algo.searching.linear;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe LinearSearch implémente l'algorithme de recherche linéaire.
 */
public class LinearSearch {

    public int search(int[] arr, int x) {
        System.out.println(colorize("Début de la recherche linéaire de %d dans : %s".formatted(x, Arrays.toString(arr)), ANSI_BLUE));

        for (var i = 0; i < arr.length; i++) {
            System.out.println(colorize("  Vérification de l'index %d (valeur : %d)".formatted(i, arr[i]), ANSI_YELLOW));
            if (arr[i] == x) {
                System.out.println(colorize("  Élément trouvé à l'index %d !".formatted(i), ANSI_GREEN));
                return i;
            }
        }
        System.out.println(colorize("  Élément non trouvé dans le tableau.", ANSI_RED));
        return -1;
    }

    public static void main(String[] args) {
        var arr = new int[]{10, 20, 80, 30, 60, 50, 110, 100, 130, 170};
        var x = 110;
        new LinearSearch().search(arr, x);
    }
}
