package com.algo.sorting.selection;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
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
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        int[] input = (int[]) params.get("input");
        if (input == null) return null;
        int[] result = input.clone();
        sort(result, stepListener);
        return result;
    }

    /// Méthode pour trier un tableau en utilisant le tri par sélection.
    /// 
    /// ### Complexité
    /// - **Temporelle** : `O(n²)` dans tous les cas.
    /// 
    /// - **param** `array` le tableau d'entiers à trier.
    /// - **param** `stepListener` listener pour la visualisation.
    public void sort(int[] array, Consumer<AlgorithmStep> stepListener) {
        var length = array.length;
        var stepCount = 0;

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", array.clone()), "ARRAY"
        ));

        // On parcourt tout le tableau sauf le dernier élément (qui sera forcément trié)
        for (var currentIndex = 0; currentIndex < length - 1; currentIndex++) {
            // Trouver le minimum dans la partie non triée [currentIndex...length-1]
            var minElementIndex = currentIndex;
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Recherche du minimum à partir de l'index %d".formatted(currentIndex), 
                Map.of("array", array.clone(), "current", currentIndex, "min", minElementIndex), "ARRAY"
            ));

            for (var comparisonIndex = currentIndex + 1; comparisonIndex < length; comparisonIndex++) {
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Comparaison avec l'index %d".formatted(comparisonIndex), 
                    Map.of("array", array.clone(), "comparing", new int[]{comparisonIndex, minElementIndex}, "current", currentIndex), "ARRAY"
                ));
                
                if (array[comparisonIndex] < array[minElementIndex]) {
                    minElementIndex = comparisonIndex;
                    stepListener.accept(new AlgorithmStep(
                        getId(), ++stepCount, "Nouveau minimum trouvé à l'index %d".formatted(minElementIndex), 
                        Map.of("array", array.clone(), "current", currentIndex, "min", minElementIndex), "ARRAY"
                    ));
                }
            }

            // Échanger le minimum trouvé avec l'élément à l'index actuel (si différent)
            if (minElementIndex != currentIndex) {
                var temporaryValue = array[minElementIndex];
                array[minElementIndex] = array[currentIndex];
                array[currentIndex] = temporaryValue;
                
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Échange du minimum", 
                    Map.of("array", array.clone(), "swapping", new int[]{currentIndex, minElementIndex}), "ARRAY"
                ));
            }
        }
        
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
