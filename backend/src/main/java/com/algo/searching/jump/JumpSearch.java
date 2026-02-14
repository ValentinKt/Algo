package com.algo.searching.jump;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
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
    public String getPseudoCode() {
        return """
            function jumpSearch(array, target):
                n = length(array)
                step = sqrt(n)
                prev = 0
                while array[min(step, n)-1] < target:
                    prev = step
                    step += sqrt(n)
                    if prev >= n:
                        return -1
                while array[prev] < target:
                    prev++
                    if prev == min(step, n):
                        return -1
                if array[prev] == target:
                    return prev
                return -1
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(√n)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(1)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B[Calculate step = sqrt(n)]
                B --> C{Block < target?}
                C -- Yes --> D[Jump to next block]
                D --> C
                C -- No --> E[Linear Search in block]
                E --> F{Found target?}
                F -- Yes --> G[Return index]
                F -- No --> H[Return -1]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var input = (int[]) params.get("input");
        var target = (int) params.getOrDefault("target", 0);
        if (input == null) return -1;

        // On s'assure que le tableau est trié
        var sortedInput = input.clone();
        Arrays.sort(sortedInput);

        return search(sortedInput, target, stepListener);
    }

    /// # JumpSearch
    ///
    /// La classe JumpSearch implémente l'algorithme de recherche par saut (Jump Search).
    /// Il fonctionne sur un tableau trié en sautant des blocs de taille fixe pour trouver
    /// la zone où se situe la valeur, puis effectue une recherche linéaire dans ce bloc.
    ///
    /// ### Complexité
    /// - **Temporelle** : `O(√n)`
    /// - **Spatiale** : `O(1)`
    ///
    /// @param sortedArray le tableau d'entiers triés.
    /// @param targetValue la valeur à rechercher.
    /// @param stepListener listener pour la visualisation.
    /// @return l'index de la valeur recherchée, ou `-1` si elle n'est pas présente.
    public int search(int[] sortedArray, int targetValue, Consumer<AlgorithmStep> stepListener) {
        var length = sortedArray.length;
        var jumpStep = (int) Math.floor(Math.sqrt(length));
        var previousIndex = 0;
        var currentJump = jumpStep;
        var stepCount = 0;

        IO.println(colorize("Début de la recherche par saut pour %d dans : %s".formatted(targetValue, Arrays.toString(sortedArray)), ANSI_BLUE));

        // État initial
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", sortedArray.clone(), "target", targetValue, "jumpSize", jumpStep), "ARRAY"
        ));

        // Trouver le bloc où la valeur peut être présente
        while (sortedArray[Math.min(currentJump, length) - 1] < targetValue) {
            var checkIndex = Math.min(currentJump, length) - 1;
            IO.println(colorize("Saut vers l'index %d (valeur: %d)".formatted(checkIndex, sortedArray[checkIndex]), ANSI_PURPLE));

            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Saut vers l'index %d".formatted(checkIndex), 
                Map.of("array", sortedArray.clone(), "target", targetValue, "current", checkIndex, "jumpSize", jumpStep), "ARRAY"
            ));

            previousIndex = currentJump;
            currentJump += jumpStep;

            if (previousIndex >= length) {
                IO.println(colorize("La fin du tableau a été atteinte sans trouver la zone de la valeur.", ANSI_RED));
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Valeur non trouvée (fin du tableau)", 
                    Map.of("array", sortedArray.clone(), "target", targetValue, "found", false), "ARRAY"
                ));
                return -1;
            }
        }

        IO.println(colorize("\nValeur potentielle dans le bloc entre l'index %d et %d".formatted(previousIndex, Math.min(currentJump, length) - 1), ANSI_CYAN));

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Zone identifiée : [%d, %d]".formatted(previousIndex, Math.min(currentJump, length) - 1), 
            Map.of("array", sortedArray.clone(), "target", targetValue, "left", previousIndex, "right", Math.min(currentJump, length) - 1), "ARRAY"
        ));

        // Recherche linéaire dans le bloc identifié
        while (sortedArray[previousIndex] < targetValue) {
            IO.println("  Vérification de l'index %d (valeur: %d)".formatted(previousIndex, sortedArray[previousIndex]));

            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Recherche linéaire : index %d".formatted(previousIndex), 
                Map.of("array", sortedArray.clone(), "target", targetValue, "current", previousIndex, "left", previousIndex, "right", Math.min(currentJump, length) - 1), "ARRAY"
            ));

            previousIndex++;

            if (previousIndex == Math.min(currentJump, length)) {
                IO.println(colorize("Valeur non trouvée après recherche linéaire dans le bloc.", ANSI_RED));
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Valeur non trouvée dans le bloc", 
                    Map.of("array", sortedArray.clone(), "target", targetValue, "found", false), "ARRAY"
                ));
                return -1;
            }
        }

        // Si la valeur est trouvée
        if (sortedArray[previousIndex] == targetValue) {
            IO.println(colorize("-> Valeur trouvée à l'index %d !".formatted(previousIndex), ANSI_GREEN));
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Valeur trouvée !", 
                Map.of("array", sortedArray.clone(), "target", targetValue, "current", previousIndex, "found", true), "ARRAY"
            ));
            return previousIndex;
        }

        IO.println(colorize("-> Valeur %d non présente.".formatted(targetValue), ANSI_RED));
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Valeur non trouvée", 
            Map.of("array", sortedArray.clone(), "target", targetValue, "found", false), "ARRAY"
        ));
        return -1;
    }

    void main() {
        int[] arr = { 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610 };
        int x = 55;
        new JumpSearch().search(arr, x, step -> {});
    }
}
