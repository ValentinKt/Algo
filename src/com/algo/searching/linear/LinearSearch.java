package com.algo.searching.linear;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/// # LinearSearch
///
/// La classe LinearSearch implémente l'algorithme de recherche linéaire.
/// C'est la méthode de recherche la plus simple : on parcourt le tableau
/// élément par élément jusqu'à trouver la cible.
///
/// ### Complexité
/// - **Temporelle** : `O(n)`
public class LinearSearch {

    /// Effectue une recherche linéaire dans un tableau.
    ///
    /// - **param** `array` le tableau d'entiers (pas nécessairement trié).
    /// - **param** `targetValue` la valeur à rechercher.
    /// - **return** l'index de la valeur recherchée, ou `-1` si elle n'est pas présente.
    public int search(int[] array, int targetValue) {
        System.out.println(colorize("Début de la recherche linéaire pour %d dans : %s".formatted(targetValue, Arrays.toString(array)), ANSI_BLUE));

        // Parcourir chaque élément du tableau
        for (var currentIndex = 0; currentIndex < array.length; currentIndex++) {
            System.out.println("Vérification de l'index %d (valeur: %d)".formatted(currentIndex, array[currentIndex]));
            
            // Si l'élément actuel correspond à la cible
            if (array[currentIndex] == targetValue) {
                System.out.println(colorize("-> Valeur trouvée à l'index %d !".formatted(currentIndex), ANSI_GREEN));
                return currentIndex;
            }
        }

        // Si on sort de la boucle sans avoir trouvé la cible
        System.out.println(colorize("Valeur %d non trouvée dans le tableau.".formatted(targetValue), ANSI_RED));
        return -1;
    }

    void main() {
        var linearSearcher = new LinearSearch();
        var numbers = new int[]{2, 3, 4, 10, 40};
        var target = 10;
        linearSearcher.search(numbers, target);
    }
}
