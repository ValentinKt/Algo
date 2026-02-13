package com.algo.sorting.quick;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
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
    public Object execute(Map<String, Object> params) {
        int[] input = (int[]) params.get("input");
        if (input == null) return null;
        int[] result = input.clone();
        sort(result, 0, result.length - 1);
        return result;
    }

    /// Méthode de partitionnement pour le tri rapide.
    /// Cette méthode place le pivot (le dernier élément) à sa position triée,
    /// et place tous les éléments plus petits à sa gauche et les plus grands à sa droite.
    /// 
    /// - **param** `array` le tableau d'entiers à partitionner.
    /// - **param** `lowIndex` l'index le plus bas du segment.
    /// - **param** `highIndex` l'index le plus élevé du segment (utilisé comme pivot).
    /// - **return** l'index final du pivot.
    private int partition(int[] array, int lowIndex, int highIndex) {
        var pivotValue = array[highIndex];
        IO.println(colorize("\nPartitionnement - Pivot choisi : %d (index %d)".formatted(pivotValue, highIndex), ANSI_PURPLE));
        IO.println("  Segment à traiter : %s".formatted(Arrays.toString(Arrays.copyOfRange(array, lowIndex, highIndex + 1))));

        // Index du plus petit élément et indique la position correcte du pivot trouvée jusqu'à présent
        var smallerElementIndex = (lowIndex - 1);

        for (var currentIndex = lowIndex; currentIndex < highIndex; currentIndex++) {
            IO.println(colorize("  Comparaison de %d avec le pivot %d".formatted(array[currentIndex], pivotValue), ANSI_CYAN));
            
            // Si l'élément actuel est plus petit ou égal au pivot
            if (array[currentIndex] <= pivotValue) {
                smallerElementIndex++;
                IO.println(colorize("    -> %d <= %d. Échange avec %d (index %d)".formatted(
                    array[currentIndex], pivotValue, array[smallerElementIndex], smallerElementIndex), ANSI_YELLOW));
                
                var temporaryValue = array[smallerElementIndex];
                array[smallerElementIndex] = array[currentIndex];
                array[currentIndex] = temporaryValue;
                
                IO.println("    Tableau partiel : %s".formatted(Arrays.toString(Arrays.copyOfRange(array, lowIndex, highIndex + 1))));
            }
        }

        // Placer le pivot à sa position finale correcte
        IO.println(colorize("  Placement final du pivot : Échange de %d (index %d) avec le pivot %d (index %d)".formatted(
            array[smallerElementIndex + 1], smallerElementIndex + 1, array[highIndex], highIndex), ANSI_RED));
        
        var temporaryValue = array[smallerElementIndex + 1];
        array[smallerElementIndex + 1] = array[highIndex];
        array[highIndex] = temporaryValue;

        IO.println(colorize("  Segment après partitionnement : %s".formatted(
            Arrays.toString(Arrays.copyOfRange(array, lowIndex, highIndex + 1))), ANSI_GREEN));
        
        return smallerElementIndex + 1;
    }

    /// Méthode récursive principale pour le tri rapide.
    /// 
    /// - **param** `array` le tableau d'entiers à trier.
    /// - **param** `lowIndex` l'index de début.
    /// - **param** `highIndex` l'index de fin.
    public void sort(int[] array, int lowIndex, int highIndex) {
        if (lowIndex < highIndex) {
            // pivotIndex est l'index de partitionnement, array[pivotIndex] est maintenant à la bonne place
            var pivotIndex = partition(array, lowIndex, highIndex);

            // Trier séparément les éléments avant et après la partition
            IO.println(colorize("Appel récursif GAUCHE (index %d à %d)".formatted(lowIndex, pivotIndex - 1), ANSI_BLUE));
            sort(array, lowIndex, pivotIndex - 1);
            
            IO.println(colorize("Appel récursif DROITE (index %d à %d)".formatted(pivotIndex + 1, highIndex), ANSI_BLUE));
            sort(array, pivotIndex + 1, highIndex);
        }
    }

    /// Point d'entrée pour tester l'algorithme de tri rapide.
    void main() {
        var quickSorter = new QuickSort();
        var numbers = new int[]{10, 7, 8, 9, 1, 5};
        IO.println("Tableau initial : " + Arrays.toString(numbers));

        quickSorter.sort(numbers, 0, numbers.length - 1);

        IO.println("\nTri rapide terminé. Résultat final : " + Arrays.toString(numbers));
    }
}
