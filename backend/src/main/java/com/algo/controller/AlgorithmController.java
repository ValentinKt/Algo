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

    /// Retourne la liste des algorithmes stockés en base.
    ///
    /// @return liste des algorithmes.
    @GetMapping
    public List<AlgorithmService.AlgorithmDefinition> listAlgorithms() {
        return algorithmService.listAlgorithmDefinitions();
    }

    /// Synchronise les algorithmes depuis le frontend.
    ///
    /// @param algorithms liste des définitions à persister.
    /// @return liste des algorithmes après synchronisation.
    @PostMapping("/sync")
    public List<AlgorithmService.AlgorithmDefinition> syncAlgorithms(
        @RequestBody List<AlgorithmService.AlgorithmDefinition> algorithms
    ) {
        algorithmService.syncAlgorithms(algorithms);
        return algorithmService.listAlgorithmDefinitions();
    }

    /// Vérifie l'hydratation des algorithmes en base.
    ///
    /// @return rapport d'hydratation.
    @GetMapping("/hydration")
    public AlgorithmService.AlgorithmHydrationReport hydrationReport() {
        return algorithmService.hydrationReport();
    }

    @PostMapping("/{algoId}/execute")
    public List<String> executeAlgorithm(@PathVariable String algoId, @RequestBody Map<String, Object> payload) {
        var input = new int[]{64, 34, 25, 12, 22, 11, 90};
        
        if (payload.containsKey("input")) {
            @SuppressWarnings("unchecked")
            var inputList = (List<Integer>) payload.get("input");
            input = inputList.stream().mapToInt(i -> i).toArray();
        }

        return algorithmService.execute(algoId, input);
    }
}
