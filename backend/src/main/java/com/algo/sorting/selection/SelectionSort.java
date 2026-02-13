package com.algo.sorting.selection;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import org.springframework.stereotype.Component;

/// # SelectionSort
///
/// La classe SelectionSort implémente l'algorithme de tri par sélection.
/// Le principe est de trouver l'élément minimum dans la partie non triée
/// et de l'échanger avec l'élément au début de cette partie.
@Component
public class SelectionSort implements Algorithm {

    @Override
    public String getId() {
        return "selection-sort";
    }

    @Override
    public String getName() {
        return "Tri par Sélection";
    }

    @Override
    public String getDescription() {
        return "Algorithme de tri qui divise le tableau en une partie triée et une non triée, en sélectionnant répétitivement le plus petit élément.";
    }

    @Override
    public String getCategory() {
        return "SORTING";
    }

    @Override
    public Object execute(Map<String, Object> params) {
        int[] input = (int[]) params.get("input");
        if (input == null) return null;
        int[] result = input.clone();
        sort(result);
        return result;
    }

    /// Méthode pour trier un tableau en utilisant le tri par sélection.
    /// 
    /// ### Complexité
    /// - **Temporelle** : `O(n²)` dans tous les cas.
    /// 
    /// - **param** `array` le tableau d'entiers à trier.
    public void sort(int[] array) {
        var length = array.length;
        IO.println(colorize("Début du tri par sélection sur : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // On parcourt tout le tableau sauf le dernier élément (qui sera forcément trié)
        for (var currentIndex = 0; currentIndex < length - 1; currentIndex++) {
            // Trouver le minimum dans la partie non triée [currentIndex...length-1]
            var minElementIndex = currentIndex;
            IO.println(colorize("\nRecherche du minimum à partir de l'index %d (valeur: %d)".formatted(currentIndex, array[currentIndex]), ANSI_PURPLE));

            for (var comparisonIndex = currentIndex + 1; comparisonIndex < length; comparisonIndex++) {
                IO.println("  Comparaison avec l'index %d (valeur: %d)".formatted(comparisonIndex, array[comparisonIndex]));
                if (array[comparisonIndex] < array[minElementIndex]) {
                    minElementIndex = comparisonIndex;
                    IO.println(colorize("    -> Nouveau minimum trouvé à l'index %d".formatted(minElementIndex), ANSI_CYAN));
                }
            }

            // Échanger le minimum trouvé avec l'élément à l'index actuel (si différent)
            if (minElementIndex != currentIndex) {
                IO.println(colorize("  Échange de %d (index %d) avec %d (index %d)".formatted(array[currentIndex], currentIndex, array[minElementIndex], minElementIndex), ANSI_RED));
                var temporaryValue = array[minElementIndex];
                array[minElementIndex] = array[currentIndex];
                array[currentIndex] = temporaryValue;
            } else {
                IO.println("  Le minimum est déjà à sa place.");
            }
            IO.println("  État actuel : %s".formatted(Arrays.toString(array)));
        }
        IO.println(colorize("\nTri par sélection terminé : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    void main() {
        var numbers = new int[]{64, 25, 12, 22, 11};
        var selectionSorter = new SelectionSort();
        selectionSorter.sort(numbers);
    }
}
