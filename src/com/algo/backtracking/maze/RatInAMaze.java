package com.algo.backtracking.maze;

import static com.algo.utils.ColorUtils.*;

/// # RatInAMaze
///
/// La classe RatInAMaze implémente l'algorithme du rat dans un labyrinthe.
/// Le but est de trouver un chemin du coin supérieur gauche au coin inférieur droit.
public class RatInAMaze {

    private final int gridSize;
    private final int[][] mazeLayout;
    private final int[][] solutionPath;

    public RatInAMaze(int[][] mazeLayout) {
        this.gridSize = mazeLayout.length;
        this.mazeLayout = mazeLayout;
        this.solutionPath = new int[gridSize][gridSize];
    }

    /// Résout le problème du labyrinthe.
    ///
    /// - **return** `true` si un chemin existe, `false` sinon.
    public boolean solve() {
        System.out.println(colorize("Début de la recherche de chemin dans le labyrinthe...", ANSI_BLUE));
        
        if (solveRecursive(0, 0)) {
            System.out.println(colorize("\nChemin trouvé :", ANSI_GREEN));
            printSolutionPath();
            return true;
        } else {
            System.out.println(colorize("\nAucun chemin n'existe dans ce labyrinthe.", ANSI_RED));
            return false;
        }
    }

    private boolean solveRecursive(int currentX, int currentY) {
        // Cas de base : destination atteinte
        if (currentX == gridSize - 1 && currentY == gridSize - 1) {
            solutionPath[currentX][currentY] = 1;
            return true;
        }

        // Vérifier si [currentX, currentY] est valide
        if (isValidMove(currentX, currentY)) {
            // Marquer cette case comme faisant partie du chemin
            solutionPath[currentX][currentY] = 1;

            // Se déplacer vers le bas
            if (solveRecursive(currentX + 1, currentY)) {
                return true;
            }

            // Se déplacer vers la droite
            if (solveRecursive(currentX, currentY + 1)) {
                return true;
            }

            // Backtrack : retirer cette case du chemin
            solutionPath[currentX][currentY] = 0;
            return false;
        }

        return false;
    }

    private boolean isValidMove(int x, int y) {
        return (x >= 0 && x < gridSize && y >= 0 && y < gridSize && mazeLayout[x][y] == 1);
    }

    private void printSolutionPath() {
        for (var row : solutionPath) {
            for (var cell : row) {
                if (cell == 1) {
                    System.out.print(colorize(" S ", ANSI_GREEN));
                } else {
                    System.out.print(" . ");
                }
            }
            System.out.println();
        }
    }

    void main() {
        // 1 = libre, 0 = mur
        var maze = new int[][]{
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {0, 1, 0, 0},
            {1, 1, 1, 1}
        };

        var solver = new RatInAMaze(maze);
        solver.solve();
    }
}
