package com.algo.sorting.merge;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # MergeSort
///
/// La classe MergeSort implémente l'algorithme de tri fusion (Merge Sort).
/// C'est un algorithme de type **diviser pour régner** qui divise récursivement
/// le tableau en deux moitiés, les trie, puis les fusionne.
@Component
public class MergeSort implements Algorithm {

    @Override
    public String getId() {
        return "merge-sort";
    }

    @Override
    public String getName() {
        return "Tri Fusion (Merge Sort)";
    }

    @Override
    public String getDescription() {
        return "Algorithme de tri stable de type 'diviser pour régner' qui divise le tableau en deux, les trie récursivement et les fusionne.";
    }

    @Override
    public String getCategory() {
        return "SORTING";
    }

    private int stepCount = 0;

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        int[] input = (int[]) params.get("input");
        if (input == null) return null;
        int[] result = input.clone();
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

    /// Fusionne deux sous-tableaux de `array[]`.
    /// 
    /// - Le premier sous-tableau est `array[leftIndex..middleIndex]`.
    /// - Le second sous-tableau est `array[middleIndex+1..rightIndex]`.
    /// - **param** `array` le tableau d'entiers.
    /// - **param** `leftIndex` l'index de début.
    /// - **param** `middleIndex` l'index du milieu.
    /// - **param** `rightIndex` l'index de fin.
    /// - **param** `stepListener` listener pour la visualisation.
    void merge(int[] array, int leftIndex, int middleIndex, int rightIndex, Consumer<AlgorithmStep> stepListener) {
        // Tailles des deux sous-tableaux à fusionner
        var leftSize = middleIndex - leftIndex + 1;
        var rightSize = rightIndex - middleIndex;

        IO.println(colorize("\nFusion des sous-tableaux : %s et %s".formatted(
                Arrays.toString(Arrays.copyOfRange(array, leftIndex, middleIndex + 1)),
                Arrays.toString(Arrays.copyOfRange(array, middleIndex + 1, rightIndex + 1))), ANSI_YELLOW));

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Fusion des segments [%d..%d] et [%d..%d]".formatted(leftIndex, middleIndex, middleIndex + 1, rightIndex), 
            Map.of("array", array.clone(), "left", leftIndex, "right", rightIndex, "middle", middleIndex), "ARRAY"
        ));

        // Créer des tableaux temporaires
        var leftSubArray = new int[leftSize];
        var rightSubArray = new int[rightSize];

        // Copier les données dans les tableaux temporaires
        System.arraycopy(array, leftIndex, leftSubArray, 0, leftSize);
        System.arraycopy(array, middleIndex + 1, rightSubArray, 0, rightSize);

        // Index initiaux des sous-tableaux et du tableau fusionné
        var leftPointer = 0;
        var rightPointer = 0;
        var mergedPointer = leftIndex;

        // Fusionner les tableaux temporaires
        while (leftPointer < leftSize && rightPointer < rightSize) {
            IO.println(colorize("  Comparaison : gauche[%d]=%d vs droit[%d]=%d".formatted(
                leftPointer, leftSubArray[leftPointer], rightPointer, rightSubArray[rightPointer]), ANSI_PURPLE));
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Comparaison pour fusion", 
                Map.of("array", array.clone(), "comparing", new int[]{leftIndex + leftPointer, middleIndex + 1 + rightPointer}, "left", leftIndex, "right", rightIndex), "ARRAY"
            ));

            if (leftSubArray[leftPointer] <= rightSubArray[rightPointer]) {
                array[mergedPointer] = leftSubArray[leftPointer++];
            } else {
                array[mergedPointer] = rightSubArray[rightPointer++];
            }
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Élément placé dans le tableau fusionné", 
                Map.of("array", array.clone(), "current", mergedPointer, "left", leftIndex, "right", rightIndex), "ARRAY"
            ));
            
            mergedPointer++;
        }

        // Copier les éléments restants de leftSubArray[] s'il y en a
        while (leftPointer < leftSize) {
            array[mergedPointer] = leftSubArray[leftPointer++];
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Copie du reste du sous-tableau gauche", 
                Map.of("array", array.clone(), "current", mergedPointer, "left", leftIndex, "right", rightIndex), "ARRAY"
            ));
            mergedPointer++;
        }

        // Copier les éléments restants de rightSubArray[] s'il y en a
        while (rightPointer < rightSize) {
            array[mergedPointer] = rightSubArray[rightPointer++];
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Copie du reste du sous-tableau droit", 
                Map.of("array", array.clone(), "current", mergedPointer, "left", leftIndex, "right", rightIndex), "ARRAY"
            ));
            mergedPointer++;
        }
    }

    /// Méthode récursive principale pour le tri fusion.
    /// 
    /// - **param** `array` le tableau d'entiers à trier.
    /// - **param** `leftIndex` l'index de début.
    /// - **param** `rightIndex` l'index de fin.
    /// - **param** `stepListener` listener pour la visualisation.
    public void sort(int[] array, int leftIndex, int rightIndex, Consumer<AlgorithmStep> stepListener) {
        if (leftIndex < rightIndex) {
            // Trouver le point milieu
            var middleIndex = leftIndex + (rightIndex - leftIndex) / 2;

            // Trier récursivement les deux moitiés
            sort(array, leftIndex, middleIndex, stepListener);
            sort(array, middleIndex + 1, rightIndex, stepListener);

            // Fusionner les deux moitiés triées
            merge(array, leftIndex, middleIndex, rightIndex, stepListener);
        }
    }

    void main() {
        var mergeSort = new MergeSort();
        var numbers = new int[]{12, 11, 13, 5, 6, 7};
        mergeSort.execute(Map.of("input", numbers), step -> {});
    }
}
