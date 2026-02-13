package com.algo.sorting.merge;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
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

    @Override
    public Object execute(Map<String, Object> params) {
        int[] input = (int[]) params.get("input");
        if (input == null) return null;
        int[] result = input.clone();
        sort(result, 0, result.length - 1);
        return result;
    }

    /// Fusionne deux sous-tableaux de `array[]`.
    /// 
    /// - Le premier sous-tableau est `array[leftIndex..middleIndex]`.
    /// - Le second sous-tableau est `array[middleIndex+1..rightIndex]`.
    void merge(int[] array, int leftIndex, int middleIndex, int rightIndex) {
        // Tailles des deux sous-tableaux à fusionner
        var leftSize = middleIndex - leftIndex + 1;
        var rightSize = rightIndex - middleIndex;

        IO.println(colorize("\nFusion des sous-tableaux : %s et %s".formatted(
                Arrays.toString(Arrays.copyOfRange(array, leftIndex, middleIndex + 1)),
                Arrays.toString(Arrays.copyOfRange(array, middleIndex + 1, rightIndex + 1))), ANSI_YELLOW));

        // Créer des tableaux temporaires
        var leftSubArray = new int[leftSize];
        var rightSubArray = new int[rightSize];

        // Copier les données dans les tableaux temporaires
        System.arraycopy(array, leftIndex, leftSubArray, 0, leftSize);
        System.arraycopy(array, middleIndex + 1, rightSubArray, 0, rightSize);

        IO.println(colorize("  Sous-tableau gauche temporaire : %s".formatted(Arrays.toString(leftSubArray)), ANSI_CYAN));
        IO.println(colorize("  Sous-tableau droit temporaire : %s".formatted(Arrays.toString(rightSubArray)), ANSI_CYAN));

        // Index initiaux des sous-tableaux et du tableau fusionné
        var leftPointer = 0;
        var rightPointer = 0;
        var mergedPointer = leftIndex;

        // Fusionner les tableaux temporaires
        while (leftPointer < leftSize && rightPointer < rightSize) {
            IO.println(colorize("  Comparaison : gauche[%d]=%d vs droit[%d]=%d".formatted(
                leftPointer, leftSubArray[leftPointer], rightPointer, rightSubArray[rightPointer]), ANSI_PURPLE));
            
            if (leftSubArray[leftPointer] <= rightSubArray[rightPointer]) {
                IO.println("    -> Choisir l'élément gauche %d".formatted(leftSubArray[leftPointer]));
                array[mergedPointer] = leftSubArray[leftPointer++];
            } else {
                IO.println("    -> Choisir l'élément droit %d".formatted(rightSubArray[rightPointer]));
                array[mergedPointer] = rightSubArray[rightPointer++];
            }
            mergedPointer++;
            IO.println(colorize("  Tableau fusionné (segment) : %s".formatted(
                Arrays.toString(Arrays.copyOfRange(array, leftIndex, mergedPointer))), ANSI_GREEN));
        }

        // Copier les éléments restants de leftSubArray[] s'il y en a
        while (leftPointer < leftSize) {
            array[mergedPointer++] = leftSubArray[leftPointer++];
        }

        // Copier les éléments restants de rightSubArray[] s'il y en a
        while (rightPointer < rightSize) {
            array[mergedPointer++] = rightSubArray[rightPointer++];
        }
        
        IO.println(colorize("Segment fusionné final : %s".formatted(
            Arrays.toString(Arrays.copyOfRange(array, leftIndex, rightIndex + 1))), ANSI_GREEN));
    }

    /// Méthode principale de tri fusion qui divise le tableau.
    /// 
    /// - **param** `array` le tableau à trier.
    /// - **param** `leftIndex` l'index de gauche.
    /// - **param** `rightIndex` l'index de droite.
    public void sort(int[] array, int leftIndex, int rightIndex) {
        if (leftIndex < rightIndex) {
            // Trouver le point milieu
            var middleIndex = leftIndex + (rightIndex - leftIndex) / 2;

            IO.println(colorize("Division : %s -> [%d..%d] et [%d..%d]".formatted(
                    Arrays.toString(Arrays.copyOfRange(array, leftIndex, rightIndex + 1)), 
                    leftIndex, middleIndex, middleIndex + 1, rightIndex), ANSI_BLUE));

            // Trier récursivement les deux moitiés
            sort(array, leftIndex, middleIndex);
            sort(array, middleIndex + 1, rightIndex);

            // Fusionner les moitiés triées
            merge(array, leftIndex, middleIndex, rightIndex);
        }
    }

    /// Point d'entrée pour tester l'algorithme de tri fusion.
    void main() {
        var numbers = new int[]{12, 11, 13, 5, 6, 7};
        IO.println("Tableau initial : " + Arrays.toString(numbers));

        var mergeSorter = new MergeSort();
        mergeSorter.sort(numbers, 0, numbers.length - 1);

        IO.println("\nTri fusion terminé. Résultat final : " + Arrays.toString(numbers));
    }
}
