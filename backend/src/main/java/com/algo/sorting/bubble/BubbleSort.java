package com.algo.sorting.bubble;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # BubbleSort
///
/// La classe BubbleSort implémente l'algorithme de tri à bulles.
/// Le tri à bulles compare chaque paire d'éléments adjacents et les échange
/// s'ils sont dans le mauvais ordre. Ce processus est répétité jusqu'à ce que
/// le tableau soit trié.
@Component
public class BubbleSort implements Algorithm {

    @Override
    public String getId() {
        return "bubble-sort";
    }

    @Override
    public String getName() {
        return "Tri à bulles";
    }

    @Override
    public String getDescription() {
        return "Un algorithme de tri simple qui parcourt plusieurs fois la liste, compare les éléments adjacents et les échange s'ils sont dans le mauvais ordre.";
    }

    @Override
    public String getCategory() {
        return "SORTING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function bubbleSort(array):
                n = length(array)
                do
                    swapped = false
                    for i = 1 to n-1:
                        if array[i-1] > array[i]:
                            swap(array[i-1], array[i])
                            swapped = true
                while swapped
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
                A[Start] --> B[Initialize swapped = false]
                B --> C[Loop i from 0 to n-2]
                C --> D{Is array[i] > array[i+1]?}
                D -- Yes --> E[Swap array[i] and array[i+1]]
                E --> F[Set swapped = true]
                F --> C
                D -- No --> C
                C -- End Loop --> G{Was swapped true?}
                G -- Yes --> B
                G -- No --> H[End]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var input = (int[]) params.get("input");
        if (input == null) return null;
        var result = input.clone();
        bubbleSort(result, stepListener);
        return result;
    }

    /// Méthode principale pour trier un tableau en utilisant le tri à bulles.
    ///
    /// ### Complexité
    /// - **Temporelle** : `O(n²)`
    /// - **Spatiale** : `O(1)`
    ///
    /// @param array le tableau d'entiers à trier.
    /// @param stepListener listener pour la visualisation.
    public void bubbleSort(int[] array, Consumer<AlgorithmStep> stepListener) {
        var length = array.length;
        var stepCount = 0;
        IO.println(colorize("Début du tri à bulles sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
        
        // État initial
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", array.clone(), "comparing", new int[]{-1, -1}), "ARRAY"
        ));

        // Parcourir tous les éléments du tableau
        for (var passIndex = 0; passIndex < length - 1; passIndex++) {
            IO.println(colorize("\nPassage %d:".formatted(passIndex + 1), ANSI_PURPLE));
            var hasSwapped = false;
            
            for (var elementIndex = 0; elementIndex < length - passIndex - 1; elementIndex++) {
                IO.println(colorize("  Comparaison de %d et %d".formatted(array[elementIndex], array[elementIndex + 1]), ANSI_CYAN));
                
                // Signaler la comparaison
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Comparaison de %d et %d".formatted(array[elementIndex], array[elementIndex + 1]), 
                    Map.of("array", array.clone(), "comparing", new int[]{elementIndex, elementIndex + 1}), "ARRAY"
                ));

                if (array[elementIndex] > array[elementIndex + 1]) {
                    IO.println(colorize("    -> Échange de %d et %d".formatted(array[elementIndex], array[elementIndex + 1]), ANSI_RED));
                    
                    var temporaryValue = array[elementIndex];
                    array[elementIndex] = array[elementIndex + 1];
                    array[elementIndex + 1] = temporaryValue;
                    
                    hasSwapped = true;

                    // Signaler l'échange
                    stepListener.accept(new AlgorithmStep(
                        getId(), ++stepCount, "Échange de %d et %d".formatted(array[elementIndex], array[elementIndex + 1]), 
                        Map.of("array", array.clone(), "comparing", new int[]{elementIndex, elementIndex + 1}, "swapped", true), "ARRAY"
                    ));

                    IO.println(colorize("    Tableau après échange : %s".formatted(Arrays.toString(array)), ANSI_YELLOW));
                }
            }
            
            if (!hasSwapped) {
                IO.println(colorize("Aucun échange lors de ce passage, le tableau est parfaitement trié.", ANSI_GREEN));
                break;
            }
        }
        
        // État final
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Tri terminé", 
            Map.of("array", array.clone(), "comparing", new int[]{-1, -1}), "ARRAY"
        ));
        
        IO.println(colorize("\nTri à bulles terminé. Résultat final : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    /// Point d'entrée pour tester l'algorithme de tri à bulles.
    void main() {
        var bubbleSorter = new BubbleSort();
        var numbers = new int[]{64, 34, 25, 12, 22, 11, 90};
        bubbleSorter.bubbleSort(numbers, step -> {});
    }
}
