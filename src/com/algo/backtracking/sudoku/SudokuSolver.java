package com.algo.backtracking.sudoku;

import static com.algo.utils.ColorUtils.*;

/**
 * La classe SudokuSolver implémente un solveur de Sudoku utilisant le backtracking.
 */
public class SudokuSolver {

    private static final int GRID_SIZE = 9;
    private static final int EMPTY_CELL = 0;

    /**
     * Résout la grille de Sudoku.
     * 
     * @param sudokuGrid la grille 9x9 à résoudre.
     * @return true si une solution est trouvée.
     */
    public boolean solve(int[][] sudokuGrid) {
        System.out.println(colorize("Début de la résolution du Sudoku...", ANSI_BLUE));
        if (solveRecursive(sudokuGrid)) {
            System.out.println(colorize("\nSudoku résolu avec succès :", ANSI_GREEN));
            printSudokuGrid(sudokuGrid);
            return true;
        } else {
            System.out.println(colorize("\nAucune solution n'existe pour ce Sudoku.", ANSI_RED));
            return false;
        }
    }

    private boolean solveRecursive(int[][] grid) {
        for (var currentRow = 0; currentRow < GRID_SIZE; currentRow++) {
            for (var currentCol = 0; currentCol < GRID_SIZE; currentCol++) {
                // Trouver une case vide
                if (grid[currentRow][currentCol] == EMPTY_CELL) {
                    // Essayer les chiffres de 1 à 9
                    for (var candidateNumber = 1; candidateNumber <= GRID_SIZE; candidateNumber++) {
                        if (isValidPlacement(grid, currentRow, currentCol, candidateNumber)) {
                            grid[currentRow][currentCol] = candidateNumber;

                            // Récursion pour la case suivante
                            if (solveRecursive(grid)) {
                                return true;
                            }

                            // Backtrack
                            grid[currentRow][currentCol] = EMPTY_CELL;
                        }
                    }
                    return false; // Déclenche le backtracking
                }
            }
        }
        return true; // Toutes les cases sont remplies
    }

    private boolean isValidPlacement(int[][] grid, int row, int col, int number) {
        // Vérifier la ligne
        for (var x = 0; x < GRID_SIZE; x++) {
            if (grid[row][x] == number) return false;
        }

        // Vérifier la colonne
        for (var x = 0; x < GRID_SIZE; x++) {
            if (grid[x][col] == number) return false;
        }

        // Vérifier le carré 3x3
        var subgridStartRow = row - row % 3;
        var subgridStartCol = col - col % 3;
        for (var i = 0; i < 3; i++) {
            for (var j = 0; j < 3; j++) {
                if (grid[i + subgridStartRow][j + subgridStartCol] == number) return false;
            }
        }

        return true;
    }

    private void printSudokuGrid(int[][] grid) {
        for (var rowIndex = 0; rowIndex < GRID_SIZE; rowIndex++) {
            for (var colIndex = 0; colIndex < GRID_SIZE; colIndex++) {
                System.out.print(grid[rowIndex][colIndex] + " ");
                if ((colIndex + 1) % 3 == 0 && colIndex < GRID_SIZE - 1) System.out.print("| ");
            }
            System.out.println();
            if ((rowIndex + 1) % 3 == 0 && rowIndex < GRID_SIZE - 1) {
                System.out.println("---------------------");
            }
        }
    }

    public static void main(String[] args) {
        var initialBoard = new int[][]{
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

        var solver = new SudokuSolver();
        solver.solve(initialBoard);
    }
}
