package com.algo.searching.binary;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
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
    public String getPseudoCode() {
        return """
            function binarySearch(array, target):
                low = 0
                high = length(array) - 1
                while low <= high:
                    mid = low + (high - low) / 2
                    if array[mid] == target:
                        return mid
                    if array[mid] < target:
                        low = mid + 1
                    else:
                        high = mid - 1
                return -1
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(log n)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(1)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B{low <= high?}
                B -- Yes --> C[Calculate mid]
                C --> D{array[mid] == target?}
                D -- Yes --> E[Return mid]
                D -- No --> F{array[mid] < target?}
                F -- Yes --> G[low = mid + 1]
                F -- No --> H[high = mid - 1]
                G --> B
                H --> B
                B -- No --> I[Return -1]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var input = (int[]) params.get("input");
        var target = (int) params.getOrDefault("target", 0);
        // On s'assure que le tableau est trié pour la recherche binaire
        var sortedInput = input.clone();
        Arrays.sort(sortedInput);
        return search(sortedInput, target, stepListener);
    }

    /// # BinarySearch
    ///
    /// La classe BinarySearch implémente l'algorithme de recherche binaire.
    /// Cet algorithme recherche un élément dans un tableau **trié** en divisant
    /// répétitivement l'intervalle de recherche par deux.
    ///
    /// ### Complexité
    /// - **Temporelle** : `O(log n)`
    /// - **Spatiale** : `O(1)`
    ///
    /// @param sortedArray le tableau d'entiers triés.
    /// @param targetValue la valeur à rechercher.
    /// @param stepListener listener pour la visualisation.
    /// @return l'index de la valeur recherchée, ou `-1` si elle n'est pas présente.
    public int search(int[] sortedArray, int targetValue, Consumer<AlgorithmStep> stepListener) {
        var leftIndex = 0;
        var rightIndex = sortedArray.length - 1;
        var stepCount = 0;

        IO.println(colorize("Début de la recherche binaire pour %d dans : %s".formatted(targetValue, Arrays.toString(sortedArray)), ANSI_BLUE));

        // État initial
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", sortedArray.clone(), "left", leftIndex, "right", rightIndex, "target", targetValue), "ARRAY"
        ));

        // Tant que l'intervalle n'est pas vide
        while (leftIndex <= rightIndex) {
            // Calculer l'index du milieu
            var middleIndex = leftIndex + (rightIndex - leftIndex) / 2;
            var middleValue = sortedArray[middleIndex];

            IO.println(colorize("\nRecherche entre l'index %d et %d".formatted(leftIndex, rightIndex), ANSI_PURPLE));
            IO.println("  Index du milieu : %d (valeur: %d)".formatted(middleIndex, middleValue));

            // Signaler la vérification du milieu
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Vérification du milieu (index %d)".formatted(middleIndex), 
                Map.of(
                    "array", sortedArray.clone(), 
                    "left", leftIndex, 
                    "right", rightIndex, 
                    "middle", middleIndex, 
                    "target", targetValue,
                    "comparing", new int[]{middleIndex}
                ), "ARRAY"
            ));

            // Cas 1 : La valeur est au milieu
            if (middleValue == targetValue) {
                IO.println(colorize("  -> Valeur trouvée à l'index %d !".formatted(middleIndex), ANSI_GREEN));
                
                // Signaler le succès
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Valeur trouvée !", 
                    Map.of(
                        "array", sortedArray.clone(), 
                        "left", leftIndex, 
                        "right", rightIndex, 
                        "middle", middleIndex, 
                        "target", targetValue, 
                        "found", true,
                        "current", middleIndex
                    ), "ARRAY"
                ));
                return middleIndex;
            }

            // Cas 2 : La cible est plus petite que le milieu
            if (middleValue > targetValue) {
                IO.println("  -> La cible est plus petite, on cherche à gauche.");
                rightIndex = middleIndex - 1;
            } 
            // Cas 3 : La cible est plus grande que le milieu
            else {
                IO.println("  -> La cible est plus grande, on cherche à droite.");
                leftIndex = middleIndex + 1;
            }
        }

        IO.println(colorize("\nValeur non trouvée dans le tableau.", ANSI_RED));
        
        // Signaler l'échec
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Valeur non trouvée", 
            Map.of("array", sortedArray.clone(), "target", targetValue, "found", false), "ARRAY"
        ));
        
        return -1;
    }

    void main() {
        var binarySearcher = new BinarySearch();
        var sortedNumbers = new int[]{2, 3, 4, 10, 40};
        var target = 10;
        binarySearcher.search(sortedNumbers, target, step -> {});
    }
}
