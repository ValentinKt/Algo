package com.algo.searching.linear;



import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # LinearSearch
///
/// La classe LinearSearch implémente l'algorithme de recherche linéaire.
/// C'est la méthode de recherche la plus simple : on parcourt le tableau
/// élément par élément jusqu'à trouver la cible.
///
/// ### Complexité
/// - **Temporelle** : `O(n)`
@Component
public class LinearSearch implements Algorithm {

    @Override
    public String getId() {
        return "linear-search";
    }

    @Override
    public String getName() {
        return "Recherche Linéaire";
    }

    @Override
    public String getDescription() {
        return "Parcourt chaque élément du tableau séquentiellement jusqu'à trouver la cible.";
    }

    @Override
    public String getCategory() {
        return "SEARCHING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function linearSearch(array, target):
                for i = 0 to length(array) - 1:
                    if array[i] == target:
                        return i
                return -1
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(n)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(1)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B[Loop through array]
                B --> C{Found target?}
                C -- Yes --> D[Return index]
                C -- No --> B
                B -- End Loop --> E[Return -1]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var input = (int[]) params.get("input");
        var target = (int) params.getOrDefault("target", 0);
        return search(input, target, stepListener);
    }

    /// Effectue une recherche linéaire dans un tableau.
    ///
    /// ### Complexité
    /// - **Temporelle** : `O(n)`
    /// - **Spatiale** : `O(1)`
    ///
    /// @param array le tableau d'entiers (pas nécessairement trié).
    /// @param targetValue la valeur à rechercher.
    /// @param stepListener listener pour la visualisation.
    /// @return l'index de la valeur recherchée, ou `-1` si elle n'est pas présente.
    public int search(int[] array, int targetValue, Consumer<AlgorithmStep> stepListener) {
        var stepCount = 0;
        IO.println(colorize("Début de la recherche linéaire pour %d dans : %s".formatted(targetValue, Arrays.toString(array)), ANSI_BLUE));

        // Parcourir chaque élément du tableau
        for (var currentIndex = 0; currentIndex < array.length; currentIndex++) {
            IO.println("Vérification de l'index %d (valeur: %d)".formatted(currentIndex, array[currentIndex]));
            
            // Signaler la vérification
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Vérification de l'index %d".formatted(currentIndex), 
                Map.of("array", array.clone(), "currentIndex", currentIndex, "target", targetValue), "ARRAY"
            ));

            // Si l'élément actuel correspond à la cible
            if (array[currentIndex] == targetValue) {
                IO.println(colorize("-> Valeur trouvée à l'index %d !".formatted(currentIndex), ANSI_GREEN));
                
                // Signaler le succès
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Valeur trouvée à l'index %d".formatted(currentIndex), 
                    Map.of("array", array.clone(), "currentIndex", currentIndex, "target", targetValue, "found", true), "ARRAY"
                ));
                
                return currentIndex;
            }
        }

        // Si on sort de la boucle sans avoir trouvé la cible
        IO.println(colorize("Valeur %d non trouvée dans le tableau.".formatted(targetValue), ANSI_RED));
        
        // Signaler l'échec
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Valeur non trouvée", 
            Map.of("array", array.clone(), "currentIndex", -1, "target", targetValue, "found", false), "ARRAY"
        ));
        
        return -1;
    }

    void main() {
        var linearSearcher = new LinearSearch();
        var numbers = new int[]{2, 3, 4, 10, 40};
        var target = 10;
        linearSearcher.search(numbers, target, step -> {});
    }
}
