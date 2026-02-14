package com.algo.sorting.insertion;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # InsertionSort
///
/// La classe InsertionSort implémente l'algorithme de tri par insertion.
/// Le tri par insertion construit le tableau final un élément à la fois,
/// en insérant chaque nouvel élément à sa position correcte parmi les
/// éléments déjà triés. C'est très efficace pour les petits ensembles de données.
@Component
public class InsertionSort implements Algorithm {

    @Override
    public String getId() {
        return "insertion-sort";
    }

    @Override
    public String getName() {
        return "Tri par Insertion";
    }

    @Override
    public String getDescription() {
        return "Algorithme de tri simple qui construit le tableau trié un élément à la fois en insérant chaque élément à sa place.";
    }

    @Override
    public String getCategory() {
        return "SORTING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function insertionSort(array):
                for i = 1 to length(array) - 1:
                    key = array[i]
                    j = i - 1
                    while j >= 0 and array[j] > key:
                        array[j+1] = array[j]
                        j = j - 1
                    array[j+1] = key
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
                A[Start] --> B[For i = 1 to n-1]
                B --> C[Set key = array[i]]
                C --> D[Set j = i - 1]
                D --> E{j >= 0 and array[j] > key?}
                E -- Yes --> F[array[j+1] = array[j]]
                F --> G[j = j - 1]
                G --> E
                E -- No --> H[array[j+1] = key]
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

    /// Méthode pour trier un tableau en utilisant le tri par insertion.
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
        IO.println(colorize("Début du tri par insertion sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // État initial
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", array.clone()), "ARRAY"
        ));

        // On commence à partir du deuxième élément (index 1)
        for (var currentIndex = 1; currentIndex < length; ++currentIndex) {
            var currentValue = array[currentIndex];
            var comparisonIndex = currentIndex - 1;

            IO.println(colorize("\nInsertion de l'élément %d (index %d)".formatted(currentValue, currentIndex), ANSI_PURPLE));
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Élément à insérer : %d".formatted(currentValue), 
                Map.of("array", array.clone(), "current", currentIndex), "ARRAY"
            ));

            // Déplacer les éléments de array[0..currentIndex-1] qui sont
            // plus grands que currentValue vers une position en avant
            // de leur position actuelle.
            while (comparisonIndex >= 0 && array[comparisonIndex] > currentValue) {
                IO.println(colorize("  Déplacement de %d vers la droite".formatted(array[comparisonIndex]), ANSI_CYAN));
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Déplacement de %d".formatted(array[comparisonIndex]), 
                    Map.of("array", array.clone(), "comparing", new int[]{comparisonIndex, comparisonIndex + 1}), "ARRAY"
                ));
                
                array[comparisonIndex + 1] = array[comparisonIndex];
                comparisonIndex = comparisonIndex - 1;

                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Après déplacement", 
                    Map.of("array", array.clone()), "ARRAY"
                ));
            }
            
            // Insérer currentValue à sa position correcte
            IO.println(colorize("  Insertion de %d à l'index %d".formatted(currentValue, comparisonIndex + 1), ANSI_YELLOW));
            array[comparisonIndex + 1] = currentValue;
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Insertion de %d à l'index %d".formatted(currentValue, comparisonIndex + 1), 
                Map.of("array", array.clone(), "current", comparisonIndex + 1), "ARRAY"
            ));
        }
        IO.println(colorize("\nTri par insertion terminé. Tableau trié : %s".formatted(Arrays.toString(array)), ANSI_GREEN));
        
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Tri terminé", 
            Map.of("array", array.clone()), "ARRAY"
        ));
    }

    void main() {
        var numbers = new int[]{12, 11, 13, 5, 6};
        var insertionSort = new InsertionSort();
        insertionSort.execute(Map.of("input", numbers), step -> {});
    }
}
