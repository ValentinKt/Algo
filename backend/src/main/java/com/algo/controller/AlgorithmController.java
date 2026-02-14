package com.algo.controller;



import com.algo.service.AlgorithmService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

/// # AlgorithmController
///
/// Contrôleur REST pour l'exécution des algorithmes.
@RestController
@RequestMapping("/api/algorithms")
public class AlgorithmController {

    private final AlgorithmService algorithmService;

    public AlgorithmController(AlgorithmService algorithmService) {
        this.algorithmService = algorithmService;
    }

    @PostMapping("/{algoId}/execute")
    public List<String> executeAlgorithm(@PathVariable String algoId, @RequestBody Map<String, Object> payload) {
        // Default input if not provided
        var input = new int[]{64, 34, 25, 12, 22, 11, 90};
        
        if (payload.containsKey("input")) {
            @SuppressWarnings("unchecked")
            var inputList = (List<Integer>) payload.get("input");
            input = inputList.stream().mapToInt(i -> i).toArray();
        }

        return algorithmService.execute(algoId, input);
    }
}
