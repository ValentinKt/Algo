package com.algo.searching.jump;

import java.util.Arrays;
import static com.algo.utils.ColorUtils.*;

/**
 * La classe JumpSearch implémente l'algorithme de recherche par saut.
 */
public class JumpSearch {

    public int search(int[] arr, int x) {
        var n = arr.length;
        var step = (int) Math.floor(Math.sqrt(n));
        System.out.println(colorize("Début de la recherche par saut de %d dans : %s".formatted(x, Arrays.toString(arr)), ANSI_BLUE));
        System.out.println(colorize("Taille du saut (√n) : %d".formatted(step), ANSI_PURPLE));

        var prev = 0;
        while (arr[Math.min(step, n) - 1] < x) {
            System.out.println(colorize("  Saut vers l'index %d (valeur : %d < %d)".formatted(Math.min(step, n) - 1, arr[Math.min(step, n) - 1], x), ANSI_CYAN));
            prev = step;
            step += (int) Math.floor(Math.sqrt(n));
            if (prev >= n) {
                System.out.println(colorize("  Fin du tableau atteinte.", ANSI_RED));
                return -1;
            }
        }

        System.out.println(colorize("  Élément potentiellement entre l'index %d et %d. Recherche linéaire...".formatted(prev, Math.min(step, n) - 1), ANSI_YELLOW));
        while (arr[prev] < x) {
            System.out.println(colorize("    Vérification index %d (valeur : %d)".formatted(prev, arr[prev]), ANSI_CYAN));
            prev++;
            if (prev == Math.min(step, n)) {
                System.out.println(colorize("    Limite du bloc atteinte.", ANSI_RED));
                return -1;
            }
        }

        if (arr[prev] == x) {
            System.out.println(colorize("  Élément trouvé à l'index %d !".formatted(prev), ANSI_GREEN));
            return prev;
        }

        System.out.println(colorize("  Élément non trouvé.", ANSI_RED));
        return -1;
    }

    public static void main(String[] args) {
        var arr = new int[]{0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610};
        var x = 55;
        new JumpSearch().search(arr, x);
    }
}
