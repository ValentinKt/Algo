package com.algo.sorting.distribution;

import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # BucketSort
///
/// La classe BucketSort implémente l'algorithme de tri par paquets (Bucket Sort).
/// Cet algorithme distribue les éléments d'un tableau dans plusieurs "paquets" (buckets),
/// puis trie chaque paquet individuellement.
@Component
public class BucketSort implements Algorithm {

    @Override
    public String getId() {
        return "bucket-sort";
    }

    @Override
    public String getName() {
        return "Tri par Paquets";
    }

    @Override
    public String getDescription() {
        return "Distribue les éléments dans des 'paquets', trie chaque paquet, puis les concatène.";
    }

    @Override
    public String getCategory() {
        return "SORTING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function bucketSort(arr, n):
                create n empty buckets
                
                for each element in arr:
                    index = n * element (normalized)
                    buckets[index].add(element)
                
                for each bucket:
                    sort(bucket)
                    
                result = concatenate(buckets)
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(n + k)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(n + k)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Input Array] --> B{Distribute}
                B --> C[Bucket 0]
                B --> D[Bucket 1]
                B --> E[...]
                B --> F[Bucket k-1]
                C --> G[Sort Bucket 0]
                D --> H[Sort Bucket 1]
                E --> I[...]
                F --> J[Sort Bucket k-1]
                G --> K{Concatenate}
                H --> K
                I --> K
                J --> K
                K --> L[Sorted Array]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var input = (int[]) params.get("input");
        if (input == null) return null;
        var result = input.clone();
        bucketSort(result, stepListener);
        return result;
    }

    public void bucketSort(int[] array, Consumer<AlgorithmStep> stepListener) {
        int n = array.length;
        if (n <= 0) return;
        
        int stepCount = 0;
        IO.println(colorize("Début du Bucket Sort sur le tableau : %s".formatted(Arrays.toString(array)), ANSI_BLUE));

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("array", array.clone()), "ARRAY"
        ));

        // 1. Find max value to normalize
        int maxVal = Arrays.stream(array).max().orElse(0);
        int minVal = Arrays.stream(array).min().orElse(0);
        int range = Math.max(1, maxVal - minVal + 1);

        // 2. Create buckets
        int bucketCount = (int) Math.sqrt(n);
        if (bucketCount == 0) bucketCount = 1;
        
        List<List<Integer>> buckets = new ArrayList<>(bucketCount);
        for (int i = 0; i < bucketCount; i++) {
            buckets.add(new ArrayList<>());
        }

        IO.println(colorize("Création de %d paquets".formatted(bucketCount), ANSI_CYAN));

        // 3. Distribute into buckets
        for (int i = 0; i < n; i++) {
            int val = array[i];
            int bucketIndex = (val - minVal) * (bucketCount - 1) / range; // Simple normalization
            buckets.get(bucketIndex).add(val);
            
            IO.println("  Élément %d ajouté au paquet %d".formatted(val, bucketIndex));
            
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Distribution de %d dans le paquet %d".formatted(val, bucketIndex), 
                Map.of("array", array.clone(), "current", i), "ARRAY"
            ));
        }

        // 4. Sort buckets and concatenate
        int index = 0;
        for (int i = 0; i < bucketCount; i++) {
            List<Integer> bucket = buckets.get(i);
            Collections.sort(bucket);
            
            IO.println(colorize("Paquet %d trié : %s".formatted(i, bucket), ANSI_PURPLE));
            
            for (int val : bucket) {
                array[index++] = val;
                
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Reconstruction du tableau avec le paquet %d".formatted(i), 
                    Map.of("array", array.clone(), "current", index - 1), "ARRAY"
                ));
            }
        }
        
        IO.println(colorize("Tri terminé : %s".formatted(Arrays.toString(array)), ANSI_GREEN));
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Tri terminé", 
            Map.of("array", array.clone()), "ARRAY"
        ));
    }
}
