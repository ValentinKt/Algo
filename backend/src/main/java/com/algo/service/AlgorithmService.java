package com.algo.service;

import com.algo.utils.IO;

import com.algo.entity.ExecutionLog;
import com.algo.repository.ExecutionLogRepository;
import com.algo.utils.IO;
import com.algo.sorting.bubble.BubbleSort;
import com.algo.sorting.quick.QuickSort;
import com.algo.searching.binary.BinarySearch;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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
                case "binary-search":
                    int target = input.length > 0 ? input[0] : 0;
                    new BinarySearch().search(input.clone(), target);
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
