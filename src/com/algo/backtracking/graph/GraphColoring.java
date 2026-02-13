package com.algo.backtracking.graph;

import static com.algo.utils.ColorUtils.*;

/// # GraphColoring
///
/// La classe GraphColoring implémente l'algorithme de coloration de graphe utilisant le backtracking.
/// Le but est d'attribuer une couleur à chaque sommet de telle sorte que deux sommets adjacents n'aient pas la même couleur.
public class GraphColoring {

    private final int vertexCount;
    private final int[][] adjacencyMatrix;
    private final int[] assignedColors;
    private final int maxAvailableColors;

    public GraphColoring(int[][] adjacencyMatrix, int maxAvailableColors) {
        this.vertexCount = adjacencyMatrix.length;
        this.adjacencyMatrix = adjacencyMatrix;
        this.maxAvailableColors = maxAvailableColors;
        this.assignedColors = new int[vertexCount];
    }

    /// Résout le problème de coloration de graphe.
    ///
    /// - **return** `true` si une coloration est possible, `false` sinon.
    public boolean solve() {
        System.out.println(colorize("Début de la coloration du graphe avec au plus %d couleurs...".formatted(maxAvailableColors), ANSI_BLUE));
        
        if (solveRecursive(0)) {
            System.out.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printColorAssignment();
            return true;
        } else {
            System.out.println(colorize("\nAucune solution n'existe avec %d couleurs.".formatted(maxAvailableColors), ANSI_RED));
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
        System.out.println("Assignation des couleurs :");
        for (var vertexIndex = 0; vertexIndex < vertexCount; vertexIndex++) {
            System.out.println("Sommet " + vertexIndex + " -> Couleur " + assignedColors[vertexIndex]);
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
