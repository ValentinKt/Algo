package com.algo.backtracking.maze;

import static com.algo.utils.ColorUtils.*;

/**
 * La classe RatInAMaze implémente l'algorithme du rat dans un labyrinthe.
 * Le but est de trouver un chemin du coin supérieur gauche au coin inférieur droit.
 */
public class RatInAMaze {

    private final int n;
    private final int[][] maze;
    private final int[][] solution;

    public RatInAMaze(int[][] maze) {
        this.n = maze.length;
        this.maze = maze;
        this.solution = new int[n][n];
    }

    /**
     * Résout le problème du labyrinthe.
     */
    public boolean solve() {
        System.out.println(colorize("Début de la recherche de chemin dans le labyrinthe...", ANSI_BLUE));
        
        if (solveRecursive(0, 0)) {
            System.out.println(colorize("\nChemin trouvé :", ANSI_GREEN));
            printSolution();
            return true;
        } else {
            System.out.println(colorize("\nAucun chemin n'existe dans ce labyrinthe.", ANSI_RED));
            return false;
        }
    }

    private boolean solveRecursive(int x, int y) {
        // Cas de base : destination atteinte
        if (x == n - 1 && y == n - 1) {
            solution[x][y] = 1;
            return true;
        }

        // Vérifier si [x,y] est valide
        if (isSafe(x, y)) {
            // Marquer cette case comme faisant partie du chemin
            solution[x][y] = 1;

            // Se déplacer vers le bas
            if (solveRecursive(x + 1, y)) {
                return true;
            }

            // Se déplacer vers la droite
            if (solveRecursive(x, y + 1)) {
                return true;
            }

            // Backtrack : retirer cette case du chemin
            solution[x][y] = 0;
            return false;
        }

        return false;
    }

    private boolean isSafe(int x, int y) {
        return (x >= 0 && x < n && y >= 0 && y < n && maze[x][y] == 1);
    }

    private void printSolution() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (solution[i][j] == 1) {
                    System.out.print(colorize(" S ", ANSI_GREEN));
                } else {
                    System.out.print(" . ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // 1 = libre, 0 = mur
        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {0, 1, 0, 0},
            {1, 1, 1, 1}
        };

        RatInAMaze solver = new RatInAMaze(maze);
        solver.solve();
    }
}
