package com.algo.sorting.counting;





import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;

import com.algo.base.Algorithm;
import org.springframework.stereotype.Component;
import java.util.Map;

import com.algo.model.AlgorithmStep;
import java.util.function.Consumer;

/// # CountingSort
///
/// La classe CountingSort implémente l'algorithme de tri par comptage.
/// Le tri par comptage est un algorithme de tri non comparatif qui fonctionne
/// en comptant le nombre d'occurrences de chaque valeur distincte.
/// Il est particulièrement efficace lorsque la plage des valeurs n'est pas
/// significativement plus grande que le nombre d'éléments.
@Component
public class CountingSort implements Algorithm {

    @Override
    public String getId() {
        return "counting-sort";
    }

    @Override
    public String getName() {
        return "Tri par Comptage";
    }

    @Override
    public String getDescription() {
        return "Algorithme de tri non comparatif qui compte les occurrences de chaque valeur pour déterminer leur position.";
    }

    @Override
    public String getCategory() {
        return "SORTING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function countingSort(array):
                max = findMax(array)
                count = array of size max+1 initialized to 0
                for x in array:
                    count[x]++
                
                // Reconstruct sorted array
                index = 0
                for i = 0 to max:
                    while count[i] > 0:
                        array[index] = i
                        index++
                        count[i]--
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(n + k)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(k)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B[Find Max Value]
                B --> C[Count Frequencies]
                C --> D[Reconstruct Array]
                D --> E[End]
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
        
        countingSort(result, stepListener);
        
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Tri terminé", 
            Map.of("array", result.clone()), "ARRAY"
        ));
        
        return result;
    }

    /// Méthode pour trier un tableau en utilisant le tri par comptage.
    /// 
    /// ### Complexité
    /// - **Temporelle** : `O(n + k)` où k est la plage des valeurs
    /// - **Spatiale** : `O(k)`
    ///
    /// @param array le tableau d'entiers à trier (doit contenir des entiers non négatifs).
    /// @param stepListener listener pour la visualisation.
    public void countingSort(int[] array, Consumer<AlgorithmStep> stepListener) {
        if (array == null || array.length == 0) return;

        IO.println(colorize("Début du tri par comptage sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // Trouver la valeur maximale pour définir la taille du tableau de comptage
        var maxValue = Arrays.stream(array).max().orElse(0);
        IO.println("La valeur maximale identifiée est : %d".formatted(maxValue));

        // Initialiser le tableau de comptage avec des zéros
        var countArray = new int[maxValue + 1];
        IO.println("Création d'un tableau de comptage de taille %d".formatted(maxValue + 1));

        // 1. Stocker le compte de chaque élément du tableau d'entrée
        IO.println(colorize("\nPhase 1 : Remplissage du tableau de comptage :", ANSI_YELLOW));
        for (var i = 0; i < array.length; i++) {
            var elementValue = array[i];
            countArray[elementValue]++;
            IO.println("  Valeur %d trouvée. État du comptage : %s".formatted(elementValue, Arrays.toString(countArray)));
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Comptage de la valeur %d".formatted(elementValue), 
                Map.of("array", array.clone(), "current", i, "countArray", countArray.clone()), "ARRAY"
            ));
        }

        // 2. Modifier le tableau de comptage pour qu'il contienne les positions cumulées
        IO.println(colorize("\nPhase 2 : Calcul des positions cumulées :", ANSI_YELLOW));
        for (var valueIndex = 1; valueIndex <= maxValue; valueIndex++) {
            countArray[valueIndex] += countArray[valueIndex - 1];
            IO.println("  Position cumulée pour les valeurs <= %d : %d".formatted(valueIndex, countArray[valueIndex]));
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Calcul du cumul pour la valeur %d".formatted(valueIndex), 
                Map.of("array", array.clone(), "countArray", countArray.clone()), "ARRAY"
            ));
        }
        IO.println("Tableau de comptage final (positions) : %s".formatted(Arrays.toString(countArray)));

        // 3. Construire le tableau de sortie trié
        var sortedOutput = new int[array.length];
        IO.println(colorize("\nPhase 3 : Construction du tableau final trié :", ANSI_YELLOW));

        // Parcourir le tableau original de la fin vers le début pour maintenir la stabilité
        for (var sourceIndex = array.length - 1; sourceIndex >= 0; sourceIndex--) {
            var currentElement = array[sourceIndex];
            IO.println(colorize("  Placement de %d (depuis l'index source %d)".formatted(currentElement, sourceIndex), ANSI_CYAN));
            
            // Placer l'élément à sa position correcte (index = cumul - 1)
            var targetPosition = countArray[currentElement] - 1;
            IO.println("    -> Position cible calculée : %d".formatted(targetPosition));
            sortedOutput[targetPosition] = currentElement;
            
            // Décrémenter le compteur pour la prochaine occurrence de la même valeur
            countArray[currentElement]--;
            IO.println(colorize("    Tableau de sortie partiel : %s".formatted(Arrays.toString(sortedOutput)), ANSI_GREEN));
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Placement de %d à l'index final %d".formatted(currentElement, targetPosition), 
                Map.of("array", sortedOutput.clone(), "current", targetPosition, "countArray", countArray.clone()), "ARRAY"
            ));
        }

        // Copier le tableau trié dans le tableau original
        System.arraycopy(sortedOutput, 0, array, 0, array.length);

        IO.println(colorize("\nTri par comptage terminé. Tableau final : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    /// Point d'entrée pour tester l'algorithme de tri par comptage.
    void main() {
        var countingSorter = new CountingSort();
        var numbersToSort = new int[]{4, 2, 2, 8, 3, 3, 1};
        countingSorter.countingSort(numbersToSort, step -> {});
    }
}
