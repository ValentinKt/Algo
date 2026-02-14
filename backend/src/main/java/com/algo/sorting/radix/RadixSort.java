package com.algo.sorting.radix;

import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # RadixSort
///
/// La classe RadixSort implémente l'algorithme de tri par base (Radix Sort).
/// C'est un algorithme de tri non comparatif qui trie les nombres en traitant
/// chaque chiffre individuellement (unités, dizaines, centaines, etc.).
@Component
public class RadixSort implements Algorithm {

    private int stepCount = 0;

    @Override
    public String getId() {
        return "radix-sort";
    }

    @Override
    public String getName() {
        return "Tri par Base (Radix Sort)";
    }

    @Override
    public String getDescription() {
        return "Algorithme de tri non comparatif qui traite les nombres chiffre par chiffre.";
    }

    @Override
    public String getCategory() {
        return "SORTING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function radixSort(array):
                max = getMax(array)
                for exp = 1 to max/exp > 0:
                    countingSort(array, exp)
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(nk)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(n + k)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B[Find Max Element]
                B --> C[Loop through digits (exp)]
                C --> D[Counting Sort by Digit]
                D --> C
                C -- All digits processed --> E[End]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var input = (int[]) params.get("input");
        if (input == null) return null;
        var result = input.clone();
        this.stepCount = 0;

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", result.clone()), "ARRAY"
        ));
        
        sort(result, stepListener);
        
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Tri terminé", 
            Map.of("array", result.clone()), "ARRAY"
        ));
        
        return result;
    }

    /// Une fonction utilitaire pour obtenir la valeur maximale dans le tableau.
    /// Cette valeur détermine le nombre de chiffres à traiter (ex: si max=802, on traite 3 positions).
    /// 
    /// @param array le tableau d'entiers.
    /// @return la valeur maximale.
    private int getMaxValue(int[] array) {
        var maxValue = array[0];
        for (var currentIndex = 1; currentIndex < array.length; currentIndex++) {
            if (array[currentIndex] > maxValue) {
                maxValue = array[currentIndex];
            }
        }
        return maxValue;
    }

    /// Effectue le tri par comptage sur le tableau selon le chiffre représenté par l'exposant.
    /// Le tri par comptage utilisé ici doit être stable pour que le tri par base fonctionne correctement.
    /// 
    /// @param array le tableau d'entiers.
    /// @param exponent l'exposant (1 pour unités, 10 pour dizaines, 100 pour centaines, ...).
    /// @param stepListener listener pour la visualisation.
    private void countingSortByDigit(int[] array, int exponent, Consumer<AlgorithmStep> stepListener) {
        var length = array.length;
        var outputArray = new int[length]; // Tableau de sortie temporaire
        var countArray = new int[10];      // 10 chiffres possibles (0-9)
        Arrays.fill(countArray, 0);

        IO.println(colorize("\nTri par comptage pour l'exposant %d (chiffre des %d)".formatted(exponent, exponent), ANSI_PURPLE));

        // 1. Stocker le nombre d'occurrences de chaque chiffre
        for (var currentIndex = 0; currentIndex < length; currentIndex++) {
            var digitValue = (array[currentIndex] / exponent) % 10;
            countArray[digitValue]++;
        }
        IO.println(colorize("  Tableau de comptage initial (fréquences) : %s".formatted(Arrays.toString(countArray)), ANSI_YELLOW));

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Comptage des chiffres pour l'exposant " + exponent, 
            Map.of("array", array.clone(), "exponent", exponent, "count", countArray.clone()), "ARRAY"
        ));

        // 2. Transformer countArray en positions réelles dans le tableau de sortie
        for (var digitIndex = 1; digitIndex < 10; digitIndex++) {
            countArray[digitIndex] += countArray[digitIndex - 1];
        }
        IO.println(colorize("  Tableau de comptage cumulé (positions) : %s".formatted(Arrays.toString(countArray)), ANSI_YELLOW));

        // 3. Construire le tableau de sortie en parcourant de droite à gauche pour maintenir la stabilité
        for (var currentIndex = length - 1; currentIndex >= 0; currentIndex--) {
            var digitValue = (array[currentIndex] / exponent) % 10;
            outputArray[countArray[digitValue] - 1] = array[currentIndex];
            countArray[digitValue]--;
        }

        // 4. Copier le tableau de sortie dans le tableau original
        System.arraycopy(outputArray, 0, array, 0, length);
        IO.println(colorize("  Tableau après tri pour cet exposant : %s".formatted(Arrays.toString(array)), ANSI_GREEN));

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Fin du tri pour l'exposant " + exponent, 
            Map.of("array", array.clone(), "exponent", exponent), "ARRAY"
        ));
    }

    /// La fonction principale qui trie le tableau en utilisant le tri par base.
    /// 
    /// ### Complexité
    /// - **Temporelle** : `O(d * (n + k))` où `d` est le nombre de chiffres, `n` la taille du tableau, `k` la base (10).
    /// - **Spatiale** : `O(n + k)`
    ///
    /// @param array le tableau d'entiers à trier.
    /// @param stepListener listener pour la visualisation.
    public void sort(int[] array, Consumer<AlgorithmStep> stepListener) {
        if (array == null || array.length == 0) return;

        IO.println(colorize("Début du tri par base sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        // Trouver la valeur maximale pour connaître le nombre de chiffres
        var maxValue = getMaxValue(array);
        IO.println(colorize("Valeur maximale trouvée : %d".formatted(maxValue), ANSI_YELLOW));

        // Effectuer un tri par comptage pour chaque position de chiffre (1, 10, 100...)
        for (var exponent = 1; maxValue / exponent > 0; exponent *= 10) {
            IO.println(colorize("\nEffectuer un tri par comptage pour chaque position de chiffre (1, 10, 100, ...), with exponent : %s".formatted(exponent), ANSI_BLUE));
            countingSortByDigit(array, exponent, stepListener);
        }

        IO.println(colorize("\nTri par base terminé. Tableau trié : %s".formatted(Arrays.toString(array)), ANSI_BLUE));
    }

    void main() {
        var radixSorter = new RadixSort();
        var numbers = new int[]{170, 45, 75, 90, 802, 24, 2, 66, 1003, 4};
        radixSorter.sort(numbers, step -> {});
    }
}
