package com.algo.controller;

import com.algo.utils.IO;

import com.algo.service.AlgorithmService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/algorithms")
@CrossOrigin(origins = "http://localhost:5173") // Default Vite port
public class AlgorithmController {

    private final AlgorithmService algorithmService;

    public AlgorithmController(AlgorithmService algorithmService) {
        this.algorithmService = algorithmService;
    }

    @PostMapping("/{algoId}/execute")
    public List<String> executeAlgorithm(@PathVariable String algoId, @RequestBody Map<String, Object> payload) {
        // Default input if not provided
        int[] input = {64, 34, 25, 12, 22, 11, 90};
        
        if (payload.containsKey("input")) {
            List<Integer> inputList = (List<Integer>) payload.get("input");
            input = inputList.stream().mapToInt(i -> i).toArray();
        }

        return algorithmService.execute(algoId, input);
    }
}
