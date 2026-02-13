package com.algo.searching.binary;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import org.springframework.stereotype.Component;

/// La classe BinarySearch implémente l'algorithme de recherche binaire.
/// Cet algorithme fonctionne sur un tableau TRIÉ en divisant répétitivement 
/// l'intervalle de recherche par deux.
@Component
public class BinarySearch implements Algorithm {

    @Override
    public String getId() {
        return "binary-search";
    }

    @Override
    public String getName() {
        return "Recherche Binaire";
    }

    @Override
    public String getDescription() {
        return "Recherche un élément dans un tableau trié en divisant répétitivement l'intervalle de recherche par deux.";
    }

    @Override
    public String getCategory() {
        return "SEARCHING";
    }

    @Override
    public Object execute(Map<String, Object> params) {
        int[] input = (int[]) params.get("input");
        int target = (int) params.getOrDefault("target", 0);
        return search(input, target);
    }

    /// # BinarySearch
///
/// La classe BinarySearch implémente l'algorithme de recherche binaire.
/// Cet algorithme recherche un élément dans un tableau **trié** en divisant
/// répétitivement l'intervalle de recherche par deux.
///
/// ### Complexité
/// - **Temporelle** : `O(log n)`
///
/// - **param** `sortedArray` le tableau d'entiers triés.
/// - **param** `targetValue` la valeur à rechercher.
/// - **return** l'index de la valeur recherchée, ou `-1` si elle n'est pas présente.
public int search(int[] sortedArray, int targetValue) {
        var leftIndex = 0;
        var rightIndex = sortedArray.length - 1;

        IO.println(colorize("Début de la recherche binaire pour %d dans : %s".formatted(targetValue, Arrays.toString(sortedArray)), ANSI_BLUE));

        // Tant que l'intervalle n'est pas vide
        while (leftIndex <= rightIndex) {
            // Calculer l'index du milieu (évite le dépassement d'entier par rapport à (left+right)/2)
            var middleIndex = leftIndex + (rightIndex - leftIndex) / 2;
            var middleValue = sortedArray[middleIndex];

            IO.println(colorize("\nRecherche entre l'index %d et %d".formatted(leftIndex, rightIndex), ANSI_PURPLE));
            IO.println("  Index du milieu : %d (valeur: %d)".formatted(middleIndex, middleValue));

            // Cas 1 : La valeur est au milieu
            if (middleValue == targetValue) {
                IO.println(colorize("  -> Valeur trouvée à l'index %d !".formatted(middleIndex), ANSI_GREEN));
                return middleIndex;
            }

            // Cas 2 : La valeur recherchée est plus grande, on ignore la moitié gauche
            if (middleValue < targetValue) {
                IO.println(colorize("  -> %d est plus petit que %d. On cherche dans la moitié droite.".formatted(middleValue, targetValue), ANSI_CYAN));
                leftIndex = middleIndex + 1;
            } 
            // Cas 3 : La valeur recherchée est plus petite, on ignore la moitié droite
            else {
                IO.println(colorize("  -> %d est plus grand que %d. On cherche dans la moitié gauche.".formatted(middleValue, targetValue), ANSI_CYAN));
                rightIndex = middleIndex - 1;
            }
        }

        // Valeur non présente
        IO.println(colorize("\nValeur %d non trouvée dans le tableau.".formatted(targetValue), ANSI_RED));
        return -1;
    }

    void main() {
        var binarySearcher = new BinarySearch();
        var sortedNumbers = new int[]{2, 3, 4, 10, 40};
        var target = 10;
        var result = binarySearcher.search(sortedNumbers, target);
        IO.println(colorize("\nRésultat de la recherche binaire : %d".formatted(result), ANSI_YELLOW));
    }
}
