package com.algo.searching.binary;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
import com.algo.model.AlgorithmStep;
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
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        int[] input = (int[]) params.get("input");
        int target = (int) params.getOrDefault("target", 0);
        // On s'assure que le tableau est trié pour la recherche binaire
        int[] sortedInput = input.clone();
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
    ///
    /// - **param** `sortedArray` le tableau d'entiers triés.
    /// - **param** `targetValue` la valeur à rechercher.
    /// - **param** `stepListener` listener pour la visualisation.
    /// - **return** l'index de la valeur recherchée, ou `-1` si elle n'est pas présente.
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
            // Calculer l'index du milieu (évite le dépassement d'entier par rapport à (left+right)/2)
            var middleIndex = leftIndex + (rightIndex - leftIndex) / 2;
            var middleValue = sortedArray[middleIndex];

            IO.println(colorize("\nRecherche entre l'index %d et %d".formatted(leftIndex, rightIndex), ANSI_PURPLE));
            IO.println("  Index du milieu : %d (valeur: %d)".formatted(middleIndex, middleValue));

            // Signaler la vérification du milieu
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Vérification du milieu (index %d)".formatted(middleIndex), 
                Map.of("array", sortedArray.clone(), "left", leftIndex, "right", rightIndex, "middle", middleIndex, "target", targetValue), "ARRAY"
            ));

            // Cas 1 : La valeur est au milieu
            if (middleValue == targetValue) {
                IO.println(colorize("  -> Valeur trouvée à l'index %d !".formatted(middleIndex), ANSI_GREEN));
                
                // Signaler le succès
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Valeur trouvée !", 
                    Map.of("array", sortedArray.clone(), "left", leftIndex, "right", rightIndex, "middle", middleIndex, "target", targetValue, "found", true), "ARRAY"
                ));
                
                return middleIndex;
            }

            // Cas 2 : La valeur recherchée est plus grande, on ignore la moitié gauche
            if (middleValue < targetValue) {
                IO.println(colorize("  -> %d est plus petit que %d. On cherche dans la moitié droite.".formatted(middleValue, targetValue), ANSI_CYAN));
                leftIndex = middleIndex + 1;
            } 
            // Cas 3 : La valeur recherchée est plus petite, on ignore la moitié droite
            else {
                IO.println(colorize("  -> %d est plus grand que %d. On cherche dans la moitié gauche.".formatted(middleValue, targetValue), ANSI_CYAN));
                rightIndex = middleIndex - 1;
            }
            
            // Signaler la réduction de l'intervalle
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Réduction de l'intervalle", 
                Map.of("array", sortedArray.clone(), "left", leftIndex, "right", rightIndex, "target", targetValue), "ARRAY"
            ));
        }

        // Valeur non présente
        IO.println(colorize("\nValeur %d non trouvée dans le tableau.".formatted(targetValue), ANSI_RED));
        
        // Signaler l'échec
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Valeur non trouvée", 
            Map.of("array", sortedArray.clone(), "left", leftIndex, "right", rightIndex, "target", targetValue, "found", false), "ARRAY"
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
