package com.algo.sorting.heap;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import org.springframework.stereotype.Component;

/// # HeapSort
///
/// La classe HeapSort implémente l'algorithme de tri par tas (Heap Sort).
/// Le tri par tas utilise une structure de données de type tas binaire (**max-heap**)
/// pour extraire successivement l'élément maximum et le placer à la fin du tableau.
@Component
public class HeapSort implements Algorithm {

    @Override
    public String getId() {
        return "heap-sort";
    }

    @Override
    public String getName() {
        return "Tri par Tas (Heap Sort)";
    }

    @Override
    public String getDescription() {
        return "Algorithme de tri basé sur une structure de données de tas binaire (Max-Heap).";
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
        sort(result);
        return result;
    }

    /// La méthode principale pour trier un tableau en utilisant le tri par tas.
    /// 
    /// - **param** `array` le tableau à trier.
    public void sort(int[] array) {
        var length = array.length;
        IO.println(colorize("Début du tri par tas sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // 1. Construire le tas maximum (réorganiser le tableau)
        IO.println(colorize("\nPhase 1 : Construction du tas initial (Max-Heap) :", ANSI_YELLOW));
        for (var parentIndex = length / 2 - 1; parentIndex >= 0; parentIndex--) {
            // Entasser (heapify) chaque nœud parent de bas en haut
            heapify(array, length, parentIndex);
        }
        IO.println(colorize("Tas initial construit : %s".formatted(Arrays.toString(array)), ANSI_GREEN));

        // 2. Extraire un par un les éléments du tas
        IO.println(colorize("\nPhase 2 : Extraction des éléments et tri :", ANSI_YELLOW));
        for (var lastElementIndex = length - 1; lastElementIndex > 0; lastElementIndex--) {
            IO.println(colorize("\nExtraction de la racine (max) :".formatted(length - lastElementIndex), ANSI_PURPLE));
            
            // Déplacer la racine actuelle (le maximum) à la fin du tableau
            IO.println(colorize("  Échange de la racine %d avec le dernier élément non trié %d".formatted(array[0], array[lastElementIndex]), ANSI_RED));
            var temporaryValue = array[0];
            array[0] = array[lastElementIndex];
            array[lastElementIndex] = temporaryValue;
            
            IO.println("  Tableau après échange : %s".formatted(Arrays.toString(array)));
            IO.println(colorize("  L'élément %d est maintenant trié à sa position finale.".formatted(array[lastElementIndex]), ANSI_GREEN));

            // Appeler heapify sur le tas réduit pour maintenir la propriété du tas maximum
            IO.println(colorize("  Réorganisation du tas (taille réduite à %d)".formatted(lastElementIndex), ANSI_CYAN));
            heapify(array, lastElementIndex, 0);
            IO.println("  État du tas après réorganisation : %s".formatted(Arrays.toString(Arrays.copyOf(array, lastElementIndex))));
        }
        IO.println(colorize("\nTri par tas terminé. Tableau trié : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    /// Pour entasser (heapify) un sous-arbre enraciné avec le nœud `rootIndex` qui est
    /// un index dans `array[]`. `heapSize` est la taille du tas.
    /// 
    /// - **param** `array` le tableau représentant le tas.
    /// - **param** `heapSize` la taille actuelle du tas.
    /// - **param** `rootIndex` l'index du nœud racine du sous-arbre.
    private void heapify(int[] array, int heapSize, int rootIndex) {
        IO.println("    heapify sur le nœud à l'index %d (valeur: %d)".formatted(rootIndex, array[rootIndex]));
        
        var largestIndex = rootIndex;       // Initialiser le plus grand comme racine
        var leftChildIndex = 2 * rootIndex + 1;  // Index de l'enfant gauche
        var rightChildIndex = 2 * rootIndex + 2; // Index de l'enfant droit

        // Si l'enfant gauche est plus grand que la racine
        if (leftChildIndex < heapSize) {
            IO.println("      Comparaison avec l'enfant gauche %d".formatted(array[leftChildIndex]));
            if (array[leftChildIndex] > array[largestIndex]) {
                IO.println("        -> L'enfant gauche est plus grand.");
                largestIndex = leftChildIndex;
            }
        }

        // Si l'enfant droit est plus grand que le plus grand actuel
        if (rightChildIndex < heapSize) {
            IO.println("      Comparaison avec l'enfant droit %d".formatted(array[rightChildIndex]));
            if (array[rightChildIndex] > array[largestIndex]) {
                IO.println("        -> L'enfant droit est plus grand.");
                largestIndex = rightChildIndex;
            }
        }

        // Si le plus grand n'est pas la racine, on échange et on continue d'entasser
        if (largestIndex != rootIndex) {
            IO.println(colorize("      Échange de la racine %d avec le plus grand enfant %d".formatted(array[rootIndex], array[largestIndex]), ANSI_RED));
            
            var temporaryValue = array[rootIndex];
            array[rootIndex] = array[largestIndex];
            array[largestIndex] = temporaryValue;
            
            IO.println("      Sous-arbre après échange : %s".formatted(Arrays.toString(array)));

            // Entasser récursivement le sous-arbre affecté
            heapify(array, heapSize, largestIndex);
        } else {
            IO.println("      Le nœud à l'index %d est déjà à sa place correcte dans le tas.".formatted(rootIndex));
        }
    }

    /// Point d'entrée pour tester l'algorithme de tri par tas.
    void main() {
        var numbers = new int[]{12, 11, 13, 5, 6, 7};
        var heapSorter = new HeapSort();
        heapSorter.sort(numbers);
    }
}
