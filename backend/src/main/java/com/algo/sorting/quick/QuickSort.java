package com.algo.sorting.quick;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # QuickSort
///
/// La classe QuickSort implémente l'algorithme de tri rapide (Quick Sort).
/// C'est un algorithme de type **diviser pour régner** qui choisit un *pivot*
/// et partitionne le tableau autour de ce pivot, de sorte que les éléments
/// plus petits soient à gauche et les plus grands à droite.
@Component
public class QuickSort implements Algorithm {

    @Override
    public String getId() {
        return "quick-sort";
    }

    @Override
    public String getName() {
        return "Tri Rapide (Quick Sort)";
    }

    @Override
    public String getDescription() {
        return "Algorithme de tri de type 'diviser pour régner' qui utilise un pivot pour partitionner le tableau.";
    }

    @Override
    public String getCategory() {
        return "SORTING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function quickSort(arr, low, high):
                if low < high:
                    pi = partition(arr, low, high)
                    quickSort(arr, low, pi - 1)
                    quickSort(arr, pi + 1, high)
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(n log n)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(log n)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B{low < high?}
                B -- Yes --> C[Partition Array]
                C --> D[Recursive Call Left]
                D --> E[Recursive Call Right]
                E --> F[End]
                B -- No --> F
            """;
    }

    private int stepCount = 0;

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var input = (int[]) params.get("input");
        if (input == null) return null;
        var result = input.clone();
        stepCount = 0;
        
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", result.clone()), "ARRAY"
        ));
        
        sort(result, 0, result.length - 1, stepListener);
        
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Tri terminé", 
            Map.of("array", result.clone()), "ARRAY"
        ));
        
        return result;
    }

    /// Méthode de partitionnement pour le tri rapide.
    /// Cette méthode place le pivot (le dernier élément) à sa position triée,
    /// et place tous les éléments plus petits à sa gauche et les plus grands à sa droite.
    ///
    /// ### Complexité
    /// - **Temporelle** : `O(n log n)` en moyenne, `O(n²)` au pire
    /// - **Spatiale** : `O(log n)` (pile d'appels récursifs)
    ///
    /// @param array le tableau d'entiers à partitionner.
    /// @param lowIndex l'index le plus bas du segment.
    /// @param highIndex l'index le plus élevé du segment (utilisé comme pivot).
    /// @param stepListener listener pour la visualisation.
    /// @return l'index final du pivot.
    private int partition(int[] array, int lowIndex, int highIndex, Consumer<AlgorithmStep> stepListener) {
        var pivotValue = array[highIndex];
        IO.println(colorize("\nPartitionnement - Pivot choisi : %d (index %d)".formatted(pivotValue, highIndex), ANSI_PURPLE));
        
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Pivot choisi : %d à l'index %d".formatted(pivotValue, highIndex), 
            Map.of("array", array.clone(), "pivotIndex", highIndex, "low", lowIndex, "high", highIndex), "ARRAY"
        ));

        // Index du plus petit élément et indique la position correcte du pivot trouvée jusqu'à présent
        var smallerElementIndex = (lowIndex - 1);

        for (var currentIndex = lowIndex; currentIndex < highIndex; currentIndex++) {
            IO.println(colorize("  Comparaison de %d avec le pivot %d".formatted(array[currentIndex], pivotValue), ANSI_CYAN));
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Comparaison de %d avec le pivot %d".formatted(array[currentIndex], pivotValue), 
                Map.of("array", array.clone(), "comparing", new int[]{currentIndex, highIndex}, "low", lowIndex, "high", highIndex), "ARRAY"
            ));

            // Si l'élément actuel est plus petit ou égal au pivot
            if (array[currentIndex] <= pivotValue) {
                smallerElementIndex++;
                IO.println(colorize("    -> %d <= %d. Échange avec %d (index %d)".formatted(
                    array[currentIndex], pivotValue, array[smallerElementIndex], smallerElementIndex), ANSI_YELLOW));
                
                var temporaryValue = array[smallerElementIndex];
                array[smallerElementIndex] = array[currentIndex];
                array[currentIndex] = temporaryValue;
                
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Échange pour partitionnement", 
                    Map.of("array", array.clone(), "swapping", new int[]{smallerElementIndex, currentIndex}, "low", lowIndex, "high", highIndex), "ARRAY"
                ));
            }
        }

        // Placer le pivot à sa position finale correcte
        IO.println(colorize("  Placement final du pivot : Échange de %d (index %d) avec le pivot %d (index %d)".formatted(
            array[smallerElementIndex + 1], smallerElementIndex + 1, array[highIndex], highIndex), ANSI_RED));
        
        var temporaryValue = array[smallerElementIndex + 1];
        array[smallerElementIndex + 1] = array[highIndex];
        array[highIndex] = temporaryValue;

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Placement final du pivot", 
            Map.of("array", array.clone(), "swapping", new int[]{smallerElementIndex + 1, highIndex}, "low", lowIndex, "high", highIndex), "ARRAY"
        ));

        return smallerElementIndex + 1;
    }

    /// Méthode récursive principale pour le tri rapide.
    /// 
    /// - **param** `array` le tableau d'entiers à trier.
    /// - **param** `lowIndex` l'index de début.
    /// - **param** `highIndex` l'index de fin.
    /// - **param** `stepListener` listener pour la visualisation.
    public void sort(int[] array, int lowIndex, int highIndex, Consumer<AlgorithmStep> stepListener) {
        if (lowIndex < highIndex) {
            // pivotIndex est l'index de partitionnement, array[pivotIndex] est maintenant à la bonne place
            int pivotIndex = partition(array, lowIndex, highIndex, stepListener);

            // Trier séparément les éléments avant et après la partition
            sort(array, lowIndex, pivotIndex - 1, stepListener);
            sort(array, pivotIndex + 1, highIndex, stepListener);
        }
    }

    void main() {
        var quickSort = new QuickSort();
        var numbers = new int[]{10, 7, 8, 9, 1, 5};
        quickSort.execute(Map.of("input", numbers), step -> {});
    }
}
