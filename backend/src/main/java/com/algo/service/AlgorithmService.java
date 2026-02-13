package com.algo.service;



import com.algo.backtracking.graph.GraphColoring;
import com.algo.backtracking.knights.KnightsTour;
import com.algo.entity.ExecutionLog;
import com.algo.repository.ExecutionLogRepository;
import com.algo.searching.binary.BinarySearch;
import com.algo.searching.jump.JumpSearch;
import com.algo.searching.linear.LinearSearch;
import com.algo.sorting.bubble.BubbleSort;
import com.algo.sorting.heap.HeapSort;
import com.algo.sorting.insertion.InsertionSort;
import com.algo.sorting.merge.MergeSort;
import com.algo.sorting.quick.QuickSort;
import com.algo.sorting.radix.RadixSort;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class AlgorithmService {

    private final ExecutionLogRepository repository;

    public AlgorithmService(ExecutionLogRepository repository) {
        this.repository = repository;
    }

    public List<String> execute(String algoId, int[] input) {
        IO.startCapturing();
        
        try {
            switch (algoId) {
                case "bubble-sort":
                    new BubbleSort().bubbleSort(input.clone());
                    break;
                case "quick-sort":
                    int[] quickArray = input.clone();
                    new QuickSort().sort(quickArray, 0, quickArray.length - 1);
                    break;
                case "merge-sort":
                    int[] mergeArray = input.clone();
                    new MergeSort().sort(mergeArray, 0, mergeArray.length - 1);
                    break;
                case "insertion-sort":
                    new InsertionSort().sort(input.clone());
                    break;
                case "heap-sort":
                    new HeapSort().sort(input.clone());
                    break;
                case "radix-sort":
                    new RadixSort().sort(input.clone());
                    break;
                case "binary-search":
                    int binaryTarget = input.length > 0 ? input[0] : 0;
                    new BinarySearch().search(input.clone(), binaryTarget);
                    break;
                case "jump-search":
                    int jumpTarget = input.length > 0 ? input[0] : 0;
                    new JumpSearch().search(input.clone(), jumpTarget);
                    break;
                case "linear-search":
                    int linearTarget = input.length > 0 ? input[0] : 0;
                    new LinearSearch().search(input.clone(), linearTarget);
                    break;
                case "graph-coloring":
                    int m = input.length > 0 ? input[0] : 3;
                    // Mock graph for visualization
                    int[][] graph = {
                        {0, 1, 1, 1},
                        {1, 0, 1, 0},
                        {1, 1, 0, 1},
                        {1, 0, 1, 0}
                    };
                    new GraphColoring(graph, m).solve();
                    break;
                case "knights-tour":
                    int n = input.length > 0 ? input[0] : 5;
                    // Use a smaller default size (5x5) to avoid excessive recursion time without Warnsdorff
                    new KnightsTour(n > 6 ? 5 : n).solve();
                    break;
                default:
                    IO.println("Algorithme non supporté pour l'exécution réelle : " + algoId);
            }
        } catch (Exception e) {
            IO.println("Erreur lors de l'exécution : " + e.getMessage());
            e.printStackTrace();
        }

        List<String> logs = IO.stopCapturing();
        
        // Save to DB
        try {
            ExecutionLog log = new ExecutionLog();
            log.setAlgorithmId(algoId);
            log.setAlgorithmName(algoId);
            log.setInputData(Arrays.toString(input));
            log.setOutputLogs(logs.stream().collect(Collectors.joining("\n")));
            repository.save(log);
        } catch (Exception e) {
            System.err.println("Erreur lors de la sauvegarde du log : " + e.getMessage());
        }

        return logs;
    }
}
