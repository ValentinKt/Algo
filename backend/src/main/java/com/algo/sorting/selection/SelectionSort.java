package com.algo.sorting.selection;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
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
    public String getPseudoCode() {
        return """
            function selectionSort(array):
                n = length(array)
                for i = 0 to n - 2:
                    min = i
                    for j = i + 1 to n - 1:
                        if array[j] < array[min]:
                            min = j
                    if min != i:
                        swap(array[i], array[min])
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(n²)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(1)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B[For i = 0 to n-2]
                B --> C[Set min = i]
                C --> D[For j = i+1 to n-1]
                D --> E{array[j] < array[min]?}
                E -- Yes --> F[min = j]
                E -- No --> D
                F --> D
                D -- End Loop --> G{min != i?}
                G -- Yes --> H[Swap array[i] and array[min]]
                G -- No --> B
                H --> B
                B -- End Loop --> I[End]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var input = (int[]) params.get("input");
        if (input == null) return null;
        var result = input.clone();
        sort(result, stepListener);
        return result;
    }

    /// Méthode pour trier un tableau en utilisant le tri par sélection.
    /// 
    /// ### Complexité
    /// - **Temporelle** : `O(n²)`
    /// - **Spatiale** : `O(1)`
    /// 
    /// @param array le tableau d'entiers à trier.
    /// @param stepListener listener pour la visualisation.
    public void sort(int[] array, Consumer<AlgorithmStep> stepListener) {
        var length = array.length;
        var stepCount = 0;
        IO.println(colorize("Début du tri par sélection sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // État initial
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", array.clone()), "ARRAY"
        ));

        // On parcourt tout le tableau sauf le dernier élément (qui sera forcément trié)
        for (var currentIndex = 0; currentIndex < length - 1; currentIndex++) {
            IO.println(colorize("\nPassage %d (recherche du minimum à partir de l'index %d)".formatted(currentIndex + 1, currentIndex), ANSI_PURPLE));
            // Trouver le minimum dans la partie non triée [currentIndex...length-1]
            var minElementIndex = currentIndex;
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Recherche du minimum à partir de l'index %d".formatted(currentIndex), 
                Map.of("array", array.clone(), "current", currentIndex, "min", minElementIndex), "ARRAY"
            ));

            for (var comparisonIndex = currentIndex + 1; comparisonIndex < length; comparisonIndex++) {
                IO.println(colorize("  Comparaison de %d (min actuel) et %d".formatted(array[minElementIndex], array[comparisonIndex]), ANSI_CYAN));
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Comparaison avec l'index %d".formatted(comparisonIndex), 
                    Map.of("array", array.clone(), "comparing", new int[]{comparisonIndex, minElementIndex}, "current", currentIndex), "ARRAY"
                ));
                
                if (array[comparisonIndex] < array[minElementIndex]) {
                    IO.println(colorize("    -> Nouveau minimum trouvé : %d".formatted(array[comparisonIndex]), ANSI_YELLOW));
                    minElementIndex = comparisonIndex;
                    stepListener.accept(new AlgorithmStep(
                        getId(), ++stepCount, "Nouveau minimum trouvé à l'index %d".formatted(minElementIndex), 
                        Map.of("array", array.clone(), "current", currentIndex, "min", minElementIndex), "ARRAY"
                    ));
                }
            }

            // Échanger le minimum trouvé avec l'élément à l'index actuel (si différent)
            if (minElementIndex != currentIndex) {
                IO.println(colorize("  Échange de %d et %d".formatted(array[currentIndex], array[minElementIndex]), ANSI_RED));
                var temporaryValue = array[minElementIndex];
                array[minElementIndex] = array[currentIndex];
                array[currentIndex] = temporaryValue;
                
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Échange du minimum", 
                    Map.of("array", array.clone(), "swapping", new int[]{currentIndex, minElementIndex}), "ARRAY"
                ));
            } else {
                IO.println(colorize("  L'élément à l'index %d est déjà le minimum".formatted(currentIndex), ANSI_GREEN));
            }
        }
        IO.println(colorize("\nTri par sélection terminé. Tableau trié : %s".formatted(Arrays.toString(array)), ANSI_GREEN));
        
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Tri terminé", 
            Map.of("array", array.clone()), "ARRAY"
        ));
    }

    void main() {
        var numbers = new int[]{64, 25, 12, 22, 11};
        var selectionSort = new SelectionSort();
        selectionSort.execute(Map.of("input", numbers), step -> {});
    }
}
