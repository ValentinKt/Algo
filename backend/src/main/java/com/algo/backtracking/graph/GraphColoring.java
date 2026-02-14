package com.algo.backtracking.graph;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # GraphColoring
///
/// La classe GraphColoring implémente l'algorithme de coloration de graphe utilisant le backtracking.
/// Le but est d'attribuer une couleur à chaque sommet de telle sorte que deux sommets adjacents n'aient pas la même couleur.
@Component
public class GraphColoring implements Algorithm {

    private int vertexCount;
    private int[][] adjacencyMatrix;
    private int[] assignedColors;
    private int maxAvailableColors;
    private int stepCount = 0;

    public GraphColoring() {
        // Default constructor for Spring component
    }

    public GraphColoring(int[][] adjacencyMatrix, int maxAvailableColors) {
        this.vertexCount = adjacencyMatrix.length;
        this.adjacencyMatrix = adjacencyMatrix;
        this.maxAvailableColors = maxAvailableColors;
        this.assignedColors = new int[vertexCount];
    }

    @Override
    public String getId() {
        return "graph-coloring";
    }

    @Override
    public String getName() {
        return "Coloration de Graphe";
    }

    @Override
    public String getDescription() {
        return "Algorithme de backtracking qui attribue des couleurs aux sommets d'un graphe sans que deux sommets adjacents partagent la même couleur.";
    }

    @Override
    public String getCategory() {
        return "BACKTRACKING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function solve(graph, m):
                return solveRecursive(0)
            
            function solveRecursive(vertexIndex):
                if vertexIndex == vertexCount:
                    return true
            
                for color from 1 to m:
                    if isSafe(vertexIndex, color):
                        assignedColors[vertexIndex] = color
                        if solveRecursive(vertexIndex + 1):
                            return true
                        assignedColors[vertexIndex] = 0 // Backtrack
            
                return false
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(m^v)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(v)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                0((0)) --- 1((1))
                0((0)) --- 2((2))
                0((0)) --- 3((3))
                1((1)) --- 2((2))
                2((2)) --- 3((3))
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var matrix = (int[][]) params.get("matrix");
        var m = (int) params.getOrDefault("m", 3);
        if (matrix == null) return false;
        
        this.vertexCount = matrix.length;
        this.adjacencyMatrix = matrix;
        this.maxAvailableColors = m;
        this.assignedColors = new int[vertexCount];
        this.stepCount = 0;

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            createStepData(null), "GRAPH"
        ));
        
        return solve(stepListener);
    }

    /// Résout le problème de coloration de graphe.
    ///
    /// ### Complexité
    /// - **Temporelle** : `O(m^v)` où m est le nombre de couleurs et v le nombre de sommets.
    /// - **Spatiale** : `O(v)`
    ///
    /// @param stepListener listener pour la visualisation.
    /// @return `true` si une coloration est possible, `false` sinon.
    public boolean solve(Consumer<AlgorithmStep> stepListener) {
        IO.println(colorize("Début de la coloration du graphe avec au plus %d couleurs...".formatted(maxAvailableColors), ANSI_BLUE));
        
        if (solveRecursive(0, stepListener)) {
            IO.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printColorAssignment();
            return true;
        } else {
            IO.println(colorize("\nAucune solution n'existe avec %d couleurs.".formatted(maxAvailableColors), ANSI_RED));
            return false;
        }
    }

    /// Fonction récursive de backtracking pour résoudre le problème de coloration de graphe.
    ///
    /// @param currentVertex sommet actuel à colorer.
    /// @param stepListener listener pour la visualisation.
    /// @return `true` si la solution est trouvée.
    private boolean solveRecursive(int currentVertex, Consumer<AlgorithmStep> stepListener) {
        // Cas de base : tous les sommets sont colorés
        if (currentVertex == vertexCount) {
            return true;
        }

        // Essayer différentes couleurs pour le sommet currentVertex
        for (var colorIndex = 1; colorIndex <= maxAvailableColors; colorIndex++) {
            // Vérifier si la couleur est valide pour ce sommet
            if (isSafe(currentVertex, colorIndex)) {
                assignedColors[currentVertex] = colorIndex;
                
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Essai couleur %d pour sommet %d".formatted(colorIndex, currentVertex), 
                    createStepData(String.valueOf(currentVertex)), "GRAPH"
                ));

                if (solveRecursive(currentVertex + 1, stepListener)) {
                    return true;
                }

                // Backtracking
                assignedColors[currentVertex] = 0;
                
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Backtracking sommet %d".formatted(currentVertex), 
                    createStepData(String.valueOf(currentVertex)), "GRAPH"
                ));
            }
        }

        return false;
    }

    /// Vérifie si la couleur peut être attribuée au sommet donné.
    ///
    /// @param vertex sommet à vérifier.
    /// @param color couleur à tester.
    /// @return `true` si la couleur est sûre.
    private boolean isSafe(int vertex, int color) {
        for (var neighborIndex = 0; neighborIndex < vertexCount; neighborIndex++) {
            if (adjacencyMatrix[vertex][neighborIndex] == 1 && color == assignedColors[neighborIndex]) {
                return false;
            }
        }
        return true;
    }

    private Map<String, Object> createStepData(String currentNode) {
        Map<String, Object> nodeValues = new HashMap<>();
        Map<String, String> nodeLabels = new HashMap<>();
        
        for (int i = 0; i < vertexCount; i++) {
            nodeValues.put(String.valueOf(i), String.valueOf(assignedColors[i]));
            // Generate label like A, B, C...
            nodeLabels.put(String.valueOf(i), String.valueOf((char)('A' + i)));
        }

        Map<String, Object> edgeValues = new HashMap<>();
        for (int i = 0; i < vertexCount; i++) {
            for (int j = 0; j < vertexCount; j++) {
                if (adjacencyMatrix[i][j] == 1) {
                    // For undirected graph, we might want to label only one direction or both
                    // Here we just put empty string or some label if needed
                    // For Graph Coloring, edges don't really have labels, but to demonstrate:
                    // edgeValues.put(i + "-" + j, ""); 
                    // Let's keep "1" or remove it to see clear lines.
                    // The user wants labels. Let's put a dummy label for demo or just keep "1".
                    // Actually, let's leave edgeValues as is ("1") for now, 
                    // but ensuring nodeLabels are sent is the main improvement for nodes.
                    edgeValues.put(i + "-" + j, "1");
                }
            }
        }
        
        Map<String, Object> data = new HashMap<>();
        data.put("colors", assignedColors.clone());
        data.put("matrix", adjacencyMatrix);
        data.put("nodeValues", nodeValues);
        data.put("edgeValues", edgeValues);
        data.put("nodeLabels", nodeLabels);
        
        if (currentNode != null) {
            data.put("currentNode", currentNode);
        }
        
        return data;
    }

    /// Affiche l'attribution finale des couleurs.
    private void printColorAssignment() {
        for (var vertexIndex = 0; vertexIndex < vertexCount; vertexIndex++) {
            IO.println("  Sommet %d -> Couleur %d".formatted(vertexIndex, assignedColors[vertexIndex]));
        }
    }

    void main() {
        // Graphe de test :
        //    (3)---(2)
        //     |   / |
        //     |  /  |
        //    (0)---(1)
        var testAdjacencyMatrix = new int[][]{
            {0, 1, 1, 1},
            {1, 0, 1, 0},
            {1, 1, 0, 1},
            {1, 0, 1, 0},
        };
        var maxColors = 3;

        var solver = new GraphColoring(testAdjacencyMatrix, maxColors);
        solver.solve(step -> {});
    }
}
