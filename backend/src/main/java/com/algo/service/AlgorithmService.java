package com.algo.service;



import com.algo.base.Algorithm;
import com.algo.entity.AlgorithmEntity;
import com.algo.entity.ExecutionLog;
import com.algo.repository.AlgorithmRepository;
import com.algo.repository.ExecutionLogRepository;
import com.algo.utils.IO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.regex.Pattern;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

/// # AlgorithmService
///
/// Service responsable de la gestion et de l'exécution des algorithmes.
@Service
public class AlgorithmService {

    /// # AlgorithmComplexity
    ///
    /// Complexité temporelle et spatiale d'un algorithme.
    public record AlgorithmComplexity(String time, String space) {}

    /// # AlgorithmDefinition
    ///
    /// Définition complète d'un algorithme côté frontend.
    public record AlgorithmDefinition(
        String id,
        String name,
        String category,
        String description,
        AlgorithmComplexity complexity,
        String pseudoCode,
        String mermaid
    ) {}

    /// # AlgorithmHydrationIssue
    ///
    /// Champs manquants pour un algorithme en base.
    public record AlgorithmHydrationIssue(
        String id,
        List<String> missingFields
    ) {}

    /// # AlgorithmHydrationReport
    ///
    /// Rapport d'hydratation des algorithmes.
    public record AlgorithmHydrationReport(
        int total,
        int hydrated,
        List<AlgorithmHydrationIssue> issues
    ) {}

    private final ExecutionLogRepository repository;
    private final AlgorithmRepository algorithmRepository;
    private final Map<String, Algorithm> algorithmMap;
    private final SimpMessagingTemplate messagingTemplate;

    public AlgorithmService(ExecutionLogRepository repository, 
                            AlgorithmRepository algorithmRepository,
                            List<Algorithm> algorithms, 
                            SimpMessagingTemplate messagingTemplate) {
        this.repository = repository;
        this.algorithmRepository = algorithmRepository;
        this.messagingTemplate = messagingTemplate;
        this.algorithmMap = new HashMap<>();
        for (var algo : algorithms) {
            this.algorithmMap.put(algo.getId(), algo);
        }
    }

    public Algorithm createAlgorithmFromJson(String json) {
        if (json == null || json.isBlank()) {
            return null;
        }
        try {
            var className = extractJsonField(json, "implementationClass");
            if (className != null) {
                var clazz = Class.forName(className);
                if (Algorithm.class.isAssignableFrom(clazz)) {
                    return (Algorithm) clazz.getDeclaredConstructor().newInstance();
                }
            }
        } catch (Exception e) {
            IO.println("Erreur lors de l'instanciation depuis JSON : " + e.getMessage());
        }
        return null;
    }

    private String extractJsonField(String json, String field) {
        var pattern = Pattern.compile("\"" + Pattern.quote(field) + "\"\\s*:\\s*\"([^\"]*)\"");
        var matcher = pattern.matcher(json);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /// Récupère un algorithme instancié depuis son JSON en base.
    ///
    /// @param algoId identifiant de l'algorithme.
    /// @return l'algorithme instancié ou null.
    public Algorithm getAlgorithmFromDb(String algoId) {
        return algorithmRepository.findById(algoId)
            .map(entity -> {
                var fromJson = createAlgorithmFromJson(entity.getFullJson());
                if (fromJson != null) {
                    return fromJson;
                }
                return algorithmMap.get(entity.getId());
            })
            .orElseGet(() -> {
                if ("base-sort".equals(algoId)) {
                    return algorithmMap.get("radix-sort");
                }
                return algorithmMap.get(algoId);
            });
    }

    /// Liste les algorithmes stockés en base sous forme de définitions frontend.
    ///
    /// @return la liste des définitions.
    public List<AlgorithmDefinition> listAlgorithmDefinitions() {
        return algorithmRepository.findAll().stream()
            .map(this::toDefinition)
            .toList();
    }

    /// Synchronise les définitions d'algorithmes envoyées par le frontend.
    ///
    /// @param algorithms liste des définitions à persister.
    public void syncAlgorithms(List<AlgorithmDefinition> algorithms) {
        if (algorithms == null || algorithms.isEmpty()) {
            return;
        }
        for (var definition : algorithms) {
            if (definition == null || definition.id() == null || definition.id().isBlank()) {
                continue;
            }
            var entity = algorithmRepository.findById(definition.id())
                .orElseGet(AlgorithmEntity::new);
            entity.setId(definition.id());
            entity.setName(definition.name());
            entity.setDescription(definition.description());
            entity.setCategory(definition.category());
            entity.setPseudoCode(definition.pseudoCode());
            entity.setMermaid(definition.mermaid());
            if (definition.complexity() != null) {
                entity.setComplexityTime(definition.complexity().time());
                entity.setComplexitySpace(definition.complexity().space());
            }
            algorithmRepository.save(entity);
        }
    }

    /// Vérifie l'hydratation des algorithmes en base.
    ///
    /// @return rapport d'hydratation.
    public AlgorithmHydrationReport hydrationReport() {
        List<AlgorithmEntity> entities = algorithmRepository.findAll();
        var issues = new ArrayList<AlgorithmHydrationIssue>();
        for (var entity : entities) {
            var missing = new ArrayList<String>();
            if (entity.getId() == null || entity.getId().isBlank()) {
                missing.add("id");
            }
            if (entity.getName() == null || entity.getName().isBlank()) {
                missing.add("name");
            }
            if (entity.getCategory() == null || entity.getCategory().isBlank()) {
                missing.add("category");
            }
            if (entity.getDescription() == null || entity.getDescription().isBlank()) {
                missing.add("description");
            }
            if (entity.getPseudoCode() == null || entity.getPseudoCode().isBlank()) {
                missing.add("pseudoCode");
            }
            if (entity.getComplexityTime() == null || entity.getComplexityTime().isBlank()) {
                missing.add("complexity.time");
            }
            if (entity.getComplexitySpace() == null || entity.getComplexitySpace().isBlank()) {
                missing.add("complexity.space");
            }
            if (!missing.isEmpty()) {
                issues.add(new AlgorithmHydrationIssue(entity.getId(), missing));
            }
        }
        var hydrated = Math.max(0, entities.size() - issues.size());
        return new AlgorithmHydrationReport(entities.size(), hydrated, issues);
    }

    /// Exécute un algorithme par son identifiant.
    ///
    /// @param algoId identifiant de l'algorithme.
    /// @param input données d'entrée.
    /// @return liste des logs d'exécution.
    public List<String> execute(String algoId, int[] input) {
        IO.startCapturing(line -> messagingTemplate.convertAndSend("/topic/stdout", line));
        var lastStepNumber = new AtomicInteger(0);
        Algorithm executedAlgorithm = null;
        List<String> logs = null;
        boolean logsCaptured = false;
        
        try {
            var algorithm = getAlgorithmFromDb(algoId);
            if (algorithm != null) {
                executedAlgorithm = algorithm;
                var stepAlgorithmId = algoId;
                var params = new HashMap<String, Object>();
                params.put("input", input.clone());
                // Handle special cases for targets if needed
                if (algoId.contains("search")) {
                    params.put("target", input.length > 0 ? input[0] : 0);
                }
                // Handle specific parameters for complex algorithms
                if (algoId.equals("rat-in-a-maze")) {
                    var maze = new int[][]{
                        {1, 0, 0, 0},
                        {1, 1, 0, 1},
                        {0, 1, 0, 0},
                        {1, 1, 1, 1}
                    };
                    params.put("maze", maze);
                }
                if (algoId.equals("sudoku-solver")) {
                    var sudoku = new int[][]{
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
                    var matrix = new int[][]{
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
                    // Optionnel : ajouter un petit délai pour la visualisation en temps réel
                    try { Thread.sleep(500); } catch (InterruptedException ignored) {}
                    var stepPayload = step;
                    if (!stepAlgorithmId.equals(step.algorithmId())) {
                        stepPayload = new com.algo.model.AlgorithmStep(
                            stepAlgorithmId,
                            step.stepNumber(),
                            step.description(),
                            step.state(),
                            step.type()
                        );
                    }
                    lastStepNumber.set(stepPayload.stepNumber());
                    messagingTemplate.convertAndSend("/topic/steps", stepPayload);
                });
                
                // Stop capturing logs IMMEDIATELY after execution finished
                logs = IO.stopCapturing();
                logsCaptured = true;

                // Petit délai pour laisser le temps aux derniers messages stdout d'arriver au client
                try { Thread.sleep(200); } catch (InterruptedException ignored) {}

                messagingTemplate.convertAndSend(
                    "/topic/steps-complete",
                    (Object) Map.of("algorithmId", algoId, "lastStep", lastStepNumber.get())
                );
            } else {
                // No more fallback needed as all algorithms are refactored
                IO.println("Algorithme non supporté : " + algoId);
            }
        } catch (Exception e) {
            IO.println("Erreur lors de l'exécution : " + e.getMessage());
            e.printStackTrace();
        }

        if (!logsCaptured) {
            logs = IO.stopCapturing();
        }
        
        // Save to DB
        try {
            var log = new ExecutionLog();
            log.setAlgorithmId(algoId);
            log.setAlgorithmName(executedAlgorithm != null ? executedAlgorithm.getName() : algoId);
            log.setInputData(Arrays.toString(input));
            log.setOutputLogs(logs.stream().collect(Collectors.joining("\n")));
            repository.save(log);
        } catch (Exception e) {
            IO.println("Erreur lors de la sauvegarde du log : " + e.getMessage());
        }

        return logs;
    }

    private AlgorithmDefinition toDefinition(AlgorithmEntity entity) {
        // Enrich with component data if available
        var component = algorithmMap.get(entity.getId());
        
        var name = entity.getName();
        var description = entity.getDescription();
        var category = entity.getCategory();
        var pseudoCode = entity.getPseudoCode();
        var mermaid = entity.getMermaid();
        var time = entity.getComplexityTime();
        var space = entity.getComplexitySpace();

        if (component != null) {
            if (name == null || name.isBlank()) name = component.getName();
            if (description == null || description.isBlank()) description = component.getDescription();
            if (category == null || category.isBlank()) category = component.getCategory();
            if (pseudoCode == null || pseudoCode.isBlank()) pseudoCode = component.getPseudoCode();
            if (mermaid == null || mermaid.isBlank()) mermaid = component.getMermaid();
            if (time == null || time.isBlank()) time = component.getComplexityTime();
            if (space == null || space.isBlank()) space = component.getComplexitySpace();
        }

        var complexityTime = time != null ? time : "N/A";
        var complexitySpace = space != null ? space : "N/A";
        var baseComplexity = new AlgorithmComplexity(complexityTime, complexitySpace);
        
        return new AlgorithmDefinition(
            entity.getId(),
            name,
            category,
            description,
            baseComplexity,
            pseudoCode,
            mermaid
        );
    }
}
