package com.algo.backtracking.graph;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe GraphColoring implémente l'algorithme de coloration de graphe utilisant le backtracking.
 * Le but est d'attribuer une couleur à chaque sommet de telle sorte que deux sommets adjacents n'aient pas la même couleur.
 */
public class GraphColoring {

    private final int v; // Nombre de sommets
    private final int[][] adj; // Matrice d'adjacence
    private final int[] colors; // Tableau des couleurs assignées
    private final int m; // Nombre maximum de couleurs autorisées

    public GraphColoring(int[][] adj, int m) {
        this.v = adj.length;
        this.adj = adj;
        this.m = m;
        this.colors = new int[v];
    }

    /**
     * Résout le problème de coloration de graphe.
     */
    public boolean solve() {
        System.out.println(colorize("Début de la coloration du graphe avec au plus %d couleurs...".formatted(m), ANSI_BLUE));
        
        if (solveRecursive(0)) {
            System.out.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printSolution();
            return true;
        } else {
            System.out.println(colorize("\nAucune solution n'existe avec %d couleurs.".formatted(m), ANSI_RED));
            return false;
        }
    }

    private boolean solveRecursive(int vertex) {
        // Cas de base : tous les sommets sont colorés
        if (vertex == v) {
            return true;
        }

        // Essayer chaque couleur pour le sommet actuel
        for (int c = 1; c <= m; c++) {
            if (isSafe(vertex, c)) {
                colors[vertex] = c;

                // Récursion pour le sommet suivant
                if (solveRecursive(vertex + 1)) {
                    return true;
                }

                // Backtrack
                colors[vertex] = 0;
            }
        }

        return false;
    }

    private boolean isSafe(int vertex, int c) {
        for (int i = 0; i < v; i++) {
            if (adj[vertex][i] == 1 && c == colors[i]) {
                return false;
            }
        }
        return true;
    }

    private void printSolution() {
        System.out.println("Assignation des couleurs :");
        for (int i = 0; i < v; i++) {
            System.out.println("Sommet " + i + " -> Couleur " + colors[i]);
        }
    }

    public static void main(String[] args) {
        /* Graphe de test :
           (3)---(2)
            |   / |
            |  /  |
           (0)---(1)
        */
        int[][] adjacencyMatrix = {
            {0, 1, 1, 1},
            {1, 0, 1, 0},
            {1, 1, 0, 1},
            {1, 0, 1, 0},
        };
        int maxColors = 3;

        GraphColoring solver = new GraphColoring(adjacencyMatrix, maxColors);
        solver.solve();
    }
}
