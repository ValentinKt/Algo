package com.algo.sorting.shell;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # ShellSort
///
/// La classe ShellSort implémente l'algorithme de tri Shell.
/// C'est une amélioration du tri par insertion qui permet l'échange d'éléments
/// éloignés grâce à un concept d'écart (**gap**).
@Component
public class ShellSort implements Algorithm {

    private int stepCount = 0;

    @Override
    public String getId() {
        return "shell-sort";
    }

    @Override
    public String getName() {
        return "Tri Shell";
    }

    @Override
    public String getDescription() {
        return "Amélioration du tri par insertion qui permet l'échange d'éléments éloignés grâce à un concept d'écart (gap).";
    }

    @Override
    public String getCategory() {
        return "SORTING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function shellSort(array):
                n = length(array)
                gap = n / 2
                while gap > 0:
                    for i = gap to n-1:
                        temp = array[i]
                        j = i
                        while j >= gap and array[j - gap] > temp:
                            array[j] = array[j - gap]
                            j = j - gap
                        array[j] = temp
                    gap = gap / 2
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(n log² n)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(1)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B[Initialize gap = n/2]
                B --> C{gap > 0?}
                C -- Yes --> D[For i = gap to n-1]
                D --> E[Insertion Sort with gap]
                E --> F[gap = gap / 2]
                F --> C
                C -- No --> G[End]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var input = (int[]) params.get("input");
        if (input == null) return null;
        var result = input.clone();
        this.stepCount = 0;

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", result.clone()), "ARRAY"
        ));
        
        sort(result, stepListener);
        
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Tri terminé", 
            Map.of("array", result.clone()), "ARRAY"
        ));
        
        return result;
    }

    /// Méthode pour trier un tableau en utilisant le tri Shell.
    /// Le tableau est trié par étapes avec des écarts décroissants (séquence de Knuth ou autre).
    /// Ici on utilise la séquence simple : `length/2, length/4, ..., 1`.
    /// 
    /// ### Complexité
    /// - **Temporelle** : `O(n log n)` à `O(n²)` selon la séquence d'écarts
    /// - **Spatiale** : `O(1)`
    ///
    /// @param array le tableau d'entiers à trier.
    /// @param stepListener listener pour la visualisation.
    public void sort(int[] array, Consumer<AlgorithmStep> stepListener) {
        var length = array.length;
        IO.println(colorize("Début du tri Shell sur : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // Commencer avec un grand écart (gap) et le réduire de moitié à chaque itération
        for (var gapSize = length / 2; gapSize > 0; gapSize /= 2) {
            IO.println(colorize("\n--- Utilisation d'un écart (gap) de %d ---".formatted(gapSize), ANSI_PURPLE));
            
            // Effectuer un tri par insertion "gapped" pour cet écart
            for (var currentIndex = gapSize; currentIndex < length; currentIndex++) {
                var currentValue = array[currentIndex];
                var comparisonIndex = currentIndex;

                IO.println(colorize("  Comparaison de %d (index %d)".formatted(currentValue, currentIndex), ANSI_CYAN));

                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Comparaison avec gap " + gapSize, 
                    Map.of("array", array.clone(), "currentIndex", currentIndex, "gap", gapSize, "comparing", new int[]{currentIndex, comparisonIndex - gapSize}), "ARRAY"
                ));

                // Décaler les éléments précédemment triés jusqu'à trouver la bonne position pour currentValue
                while (comparisonIndex >= gapSize && array[comparisonIndex - gapSize] > currentValue) {
                    IO.println("    -> %d est plus grand que %d. Déplacement de %d vers la droite.".formatted(array[comparisonIndex - gapSize], currentValue, array[comparisonIndex - gapSize]));
                    array[comparisonIndex] = array[comparisonIndex - gapSize];
                    comparisonIndex -= gapSize;

                    stepListener.accept(new AlgorithmStep(
                        getId(), ++stepCount, "Déplacement de l'élément (gap " + gapSize + ")", 
                        Map.of("array", array.clone(), "swapped", true), "ARRAY"
                    ));
                }
                
                // Placer currentValue à sa position correcte
                array[comparisonIndex] = currentValue;
                IO.println("    -> Placement de %d à l'index %d".formatted(currentValue, comparisonIndex));
            }
        }
    }

    void main() {
        var numbers = new int[]{12, 34, 54, 2, 3};
        var shellSorter = new ShellSort();
        shellSorter.sort(numbers, step -> {});
    }
}
