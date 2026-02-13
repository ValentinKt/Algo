package com.algo.backtracking.graph;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Map;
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
    public Object execute(Map<String, Object> params) {
        int[][] matrix = (int[][]) params.get("matrix");
        int m = (int) params.getOrDefault("m", 3);
        if (matrix == null) return false;
        
        this.vertexCount = matrix.length;
        this.adjacencyMatrix = matrix;
        this.maxAvailableColors = m;
        this.assignedColors = new int[vertexCount];
        
        return solve();
    }

    /// Résout le problème de coloration de graphe.
    ///
    /// - **return** `true` si une coloration est possible, `false` sinon.
    public boolean solve() {
        IO.println(colorize("Début de la coloration du graphe avec au plus %d couleurs...".formatted(maxAvailableColors), ANSI_BLUE));
        
        if (solveRecursive(0)) {
            IO.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printColorAssignment();
            return true;
        } else {
            IO.println(colorize("\nAucune solution n'existe avec %d couleurs.".formatted(maxAvailableColors), ANSI_RED));
            return false;
        }
    }

    private boolean solveRecursive(int currentVertex) {
        // Cas de base : tous les sommets sont colorés
        if (currentVertex == vertexCount) {
            return true;
        }

        // Essayer chaque couleur pour le sommet actuel
        for (var candidateColor = 1; candidateColor <= maxAvailableColors; candidateColor++) {
            if (isValidColoring(currentVertex, candidateColor)) {
                assignedColors[currentVertex] = candidateColor;

                // Récursion pour le sommet suivant
                if (solveRecursive(currentVertex + 1)) {
                    return true;
                }

                // Backtrack
                assignedColors[currentVertex] = 0;
            }
        }

        return false;
    }

    private boolean isValidColoring(int vertexIndex, int color) {
        for (var neighborIndex = 0; neighborIndex < vertexCount; neighborIndex++) {
            if (adjacencyMatrix[vertexIndex][neighborIndex] == 1 && color == assignedColors[neighborIndex]) {
                return false;
            }
        }
        return true;
    }

    private void printColorAssignment() {
        IO.println("Assignation des couleurs :");
        for (var vertexIndex = 0; vertexIndex < vertexCount; vertexIndex++) {
            IO.println("Sommet " + vertexIndex + " -> Couleur " + assignedColors[vertexIndex]);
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
        solver.solve();
    }
}
