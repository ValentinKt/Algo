package com.algo.searching.jump;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import org.springframework.stereotype.Component;

/// La classe JumpSearch implémente l'algorithme de recherche par saut (Jump Search).
/// Il fonctionne sur un tableau trié en sautant des blocs de taille fixe pour trouver
/// la zone où se situe la valeur, puis effectue une recherche linéaire dans ce bloc.
@Component
public class JumpSearch implements Algorithm {

    @Override
    public String getId() {
        return "jump-search";
    }

    @Override
    public String getName() {
        return "Recherche par Saut (Jump Search)";
    }

    @Override
    public String getDescription() {
        return "Algorithme de recherche pour tableaux triés qui saute des blocs de taille fixe (√n) pour localiser l'élément.";
    }

    @Override
    public String getCategory() {
        return "SEARCHING";
    }

    @Override
    public Object execute(Map<String, Object> params) {
        int[] input = (int[]) params.get("input");
        int target = (int) params.getOrDefault("target", 0);
        if (input == null) return -1;
        return search(input, target);
    }

    /// # JumpSearch
///
/// La classe JumpSearch implémente l'algorithme de recherche par saut.
/// Cet algorithme réduit le nombre de comparaisons en sautant des blocs
/// de taille fixe dans un tableau **trié**.
///
/// ### Complexité
/// - **Temporelle** : `O(√n)`
///
/// - **param** `sortedArray` le tableau d'entiers triés.
/// - **param** `targetValue` la valeur à rechercher.
/// - **return** l'index de la valeur recherchée, ou `-1` si elle n'est pas présente.
public int search(int[] sortedArray, int targetValue) {
        var length = sortedArray.length;
        // Calcul de la taille du saut (racine carrée de la taille du tableau)
        var jumpStep = (int) Math.floor(Math.sqrt(length));
        var previousIndex = 0;

        IO.println(colorize("Début de la recherche par saut pour %d dans : %s".formatted(targetValue, Arrays.toString(sortedArray)), ANSI_BLUE));
        IO.println("Taille du saut calculée : %d".formatted(jumpStep));

        // Trouver le bloc où la valeur peut être présente
        // On saute tant que la valeur à la fin du bloc est inférieure à la cible
        while (sortedArray[Math.min(jumpStep, length) - 1] < targetValue) {
            IO.println(colorize("Saut vers l'index %d (valeur: %d)".formatted(Math.min(jumpStep, length) - 1, sortedArray[Math.min(jumpStep, length) - 1]), ANSI_PURPLE));
            previousIndex = jumpStep;
            jumpStep += (int) Math.floor(Math.sqrt(length));
            if (previousIndex >= length) {
                IO.println(colorize("La fin du tableau a été atteinte sans trouver la zone de la valeur.", ANSI_RED));
                return -1;
            }
        }

        IO.println(colorize("\nValeur potentielle dans le bloc entre l'index %d et %d".formatted(previousIndex, Math.min(jumpStep, length) - 1), ANSI_CYAN));
        IO.println("Début de la recherche linéaire dans ce bloc...");

        // Recherche linéaire dans le bloc identifié
        while (sortedArray[previousIndex] < targetValue) {
            IO.println("  Vérification de l'index %d (valeur: %d)".formatted(previousIndex, sortedArray[previousIndex]));
            previousIndex++;
            
            // Si on atteint le bloc suivant ou la fin du tableau
            if (previousIndex == Math.min(jumpStep, length)) {
                IO.println(colorize("Valeur non trouvée après recherche linéaire dans le bloc.", ANSI_RED));
                return -1;
            }
        }

        // Si la valeur est trouvée
        if (sortedArray[previousIndex] == targetValue) {
            IO.println(colorize("-> Valeur trouvée à l'index %d !".formatted(previousIndex), ANSI_GREEN));
            return previousIndex;
        }

        IO.println(colorize("Valeur %d non trouvée dans le tableau.".formatted(targetValue), ANSI_RED));
        return -1;
    }

    void main() {
        var jumpSearcher = new JumpSearch();
        var sortedNumbers = new int[]{0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610};
        var target = 55;
        jumpSearcher.search(sortedNumbers, target);
    }
}
