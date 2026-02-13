package com.algo.service;



import com.algo.backtracking.graph.GraphColoring;
import com.algo.backtracking.knights.KnightsTour;
import com.algo.backtracking.maze.RatInAMaze;
import com.algo.backtracking.nqueens.NQueensSolver;
import com.algo.backtracking.sudoku.SudokuSolver;
import com.algo.entity.ExecutionLog;
import com.algo.repository.ExecutionLogRepository;
import com.algo.searching.binary.BinarySearch;
import com.algo.searching.jump.JumpSearch;
import com.algo.searching.linear.LinearSearch;
import com.algo.sorting.bubble.BubbleSort;
import com.algo.sorting.counting.CountingSort;
import com.algo.sorting.heap.HeapSort;
import com.algo.sorting.insertion.InsertionSort;
import com.algo.sorting.merge.MergeSort;
import com.algo.sorting.quick.QuickSort;
import com.algo.sorting.radix.RadixSort;
import com.algo.sorting.selection.SelectionSort;
import com.algo.sorting.shell.ShellSort;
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
                case "selection-sort":
                    new SelectionSort().sort(input.clone());
                    break;
                case "shell-sort":
                    new ShellSort().sort(input.clone());
                    break;
                case "counting-sort":
                    new CountingSort().countingSort(input.clone());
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
                case "n-queens":
                    int queens = input.length > 0 ? input[0] : 4;
                    new NQueensSolver(queens > 10 ? 4 : queens).solve();
                    break;
                case "sudoku-solver":
                    int[][] sudoku = {
                        {5, 3, 0, 0, 7, 0, 0, 0, 0},
                        {6, 0, 0, 1, 9, 5, 0, 0, 0},
                        {0, 9, 8, 0, 0, 0, 0, 6, 0},
                        {8, 0, 0, 0, 6, 0, 0, 0, 3},
                        {4, 0, 0, 8, 0, 3, 0, 0, 1},
                        {7, 0, 0, 0, 2, 0, 0, 0, 6},
                        {0, 6, 0, 0, 0, 0, 2, 8, 0},
                        {0, 0, 0, 4, 1, 9, 0, 0, 5},
                        {0, 0, 0, 0, 8, 0, 0, 7, 9}
                    };
                    new SudokuSolver().solve(sudoku);
                    break;
                case "rat-in-a-maze":
                    int[][] maze = {
                        {1, 0, 0, 0},
                        {1, 1, 0, 1},
                        {0, 1, 0, 0},
                        {1, 1, 1, 1}
                    };
                    new RatInAMaze(maze).solve();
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
