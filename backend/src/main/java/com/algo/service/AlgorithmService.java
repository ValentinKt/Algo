package com.algo.service;



import com.algo.base.Algorithm;
import com.algo.entity.ExecutionLog;
import com.algo.model.AlgorithmStep;
import com.algo.repository.ExecutionLogRepository;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class AlgorithmService {

    private final ExecutionLogRepository repository;
    private final Map<String, Algorithm> algorithmMap;
    private final SimpMessagingTemplate messagingTemplate;

    public AlgorithmService(ExecutionLogRepository repository, List<Algorithm> algorithms, SimpMessagingTemplate messagingTemplate) {
        this.repository = repository;
        this.messagingTemplate = messagingTemplate;
        this.algorithmMap = new HashMap<>();
        for (Algorithm algo : algorithms) {
            this.algorithmMap.put(algo.getId(), algo);
        }
    }

    public List<String> execute(String algoId, int[] input) {
        IO.startCapturing();
        
        try {
            Algorithm algorithm = algorithmMap.get(algoId);
            if (algorithm != null) {
                Map<String, Object> params = new HashMap<>();
                params.put("input", input.clone());
                // Handle special cases for targets if needed
                if (algoId.contains("search")) {
                    params.put("target", input.length > 0 ? input[0] : 0);
                }
                // Handle specific parameters for complex algorithms
                if (algoId.equals("rat-in-a-maze")) {
                    int[][] maze = {
                        {1, 0, 0, 0},
                        {1, 1, 0, 1},
                        {0, 1, 0, 0},
                        {1, 1, 1, 1}
                    };
                    params.put("maze", maze);
                }
                if (algoId.equals("sudoku-solver")) {
                    int[][] sudoku = {
                        {3, 0, 6, 5, 0, 8, 4, 0, 0},
                        {5, 2, 0, 0, 0, 0, 0, 0, 0},
                        {0, 8, 7, 0, 0, 0, 0, 3, 1},
                        {0, 0, 3, 0, 1, 0, 0, 8, 0},
                        {9, 0, 0, 8, 6, 3, 0, 0, 5},
                        {0, 5, 0, 0, 9, 0, 6, 0, 0},
                        {1, 3, 0, 0, 0, 0, 2, 5, 0},
                        {0, 0, 0, 0, 0, 0, 0, 7, 4},
                        {0, 0, 5, 2, 0, 6, 3, 0, 0}
                    };
                    params.put("sudoku", sudoku);
                }
                if (algoId.equals("graph-coloring")) {
                    int[][] matrix = {
                        {0, 1, 1, 1},
                        {1, 0, 1, 0},
                        {1, 1, 0, 1},
                        {1, 0, 1, 0}
                    };
                    params.put("matrix", matrix);
                    params.put("m", input.length > 0 ? input[0] : 3);
                }
                if (algoId.equals("knights-tour")) {
                    params.put("n", input.length > 0 ? input[0] : 5);
                }
                if (algoId.equals("n-queens")) {
                    params.put("n", input.length > 0 ? input[0] : 8);
                }
                
                algorithm.execute(params, step -> {
                    messagingTemplate.convertAndSend("/topic/steps", step);
                    // Optionnel : ajouter un petit délai pour la visualisation en temps réel
                    try { Thread.sleep(500); } catch (InterruptedException ignored) {}
                });
            } else {
                // No more fallback needed as all algorithms are refactored
                IO.println("Algorithme non supporté : " + algoId);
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
            Algorithm algorithm = algorithmMap.get(algoId);
            log.setAlgorithmName(algorithm != null ? algorithm.getName() : algoId);
            log.setInputData(Arrays.toString(input));
            log.setOutputLogs(logs.stream().collect(Collectors.joining("\n")));
            repository.save(log);
        } catch (Exception e) {
            System.err.println("Erreur lors de la sauvegarde du log : " + e.getMessage());
        }

        return logs;
    }
}
