package com.algo.backtracking.sudoku;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe SudokuSolver implémente un solveur de Sudoku utilisant le backtracking.
 */
public class SudokuSolver {

    private static final int SIZE = 9;
    private static final int EMPTY = 0;

    /**
     * Résout la grille de Sudoku.
     * 
     * @param grid la grille 9x9 à résoudre.
     * @return true si une solution est trouvée.
     */
    public boolean solve(int[][] grid) {
        System.out.println(colorize("Début de la résolution du Sudoku...", ANSI_BLUE));
        if (solveRecursive(grid)) {
            System.out.println(colorize("\nSudoku résolu avec succès :", ANSI_GREEN));
            printGrid(grid);
            return true;
        } else {
            System.out.println(colorize("\nAucune solution n'existe pour ce Sudoku.", ANSI_RED));
            return false;
        }
    }

    private boolean solveRecursive(int[][] grid) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                // Trouver une case vide
                if (grid[row][col] == EMPTY) {
                    // Essayer les chiffres de 1 à 9
                    for (int num = 1; num <= SIZE; num++) {
                        if (isSafe(grid, row, col, num)) {
                            grid[row][col] = num;

                            // Récursion pour la case suivante
                            if (solveRecursive(grid)) {
                                return true;
                            }

                            // Backtrack
                            grid[row][col] = EMPTY;
                        }
                    }
                    return false; // Déclenche le backtracking
                }
            }
        }
        return true; // Toutes les cases sont remplies
    }

    private boolean isSafe(int[][] grid, int row, int col, int num) {
        // Vérifier la ligne
        for (int x = 0; x < SIZE; x++) {
            if (grid[row][x] == num) return false;
        }

        // Vérifier la colonne
        for (int x = 0; x < SIZE; x++) {
            if (grid[x][col] == num) return false;
        }

        // Vérifier le carré 3x3
        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i + startRow][j + startCol] == num) return false;
            }
        }

        return true;
    }

    private void printGrid(int[][] grid) {
        for (int r = 0; r < SIZE; r++) {
            for (int d = 0; d < SIZE; d++) {
                System.out.print(grid[r][d] + " ");
                if ((d + 1) % 3 == 0 && d < SIZE - 1) System.out.print("| ");
            }
            System.out.println();
            if ((r + 1) % 3 == 0 && r < SIZE - 1) {
                System.out.println("---------------------");
            }
        }
    }

    public static void main(String[] args) {
        int[][] board = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        SudokuSolver solver = new SudokuSolver();
        solver.solve(board);
    }
}
