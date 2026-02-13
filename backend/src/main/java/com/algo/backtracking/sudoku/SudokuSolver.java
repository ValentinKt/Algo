package com.algo.backtracking.sudoku;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # SudokuSolver
///
/// La classe SudokuSolver implémente un solveur de Sudoku utilisant le backtracking.
@Component
public class SudokuSolver implements Algorithm {

    @Override
    public String getId() {
        return "sudoku-solver";
    }

    @Override
    public String getName() {
        return "Solveur de Sudoku";
    }

    @Override
    public String getDescription() {
        return "Algorithme de backtracking qui résout une grille de Sudoku 9x9.";
    }

    @Override
    public String getCategory() {
        return "BACKTRACKING";
    }

    private int stepCount = 0;

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        int[][] sudokuGrid = (int[][]) params.get("sudoku");
        if (sudokuGrid == null) return false;
        stepCount = 0;
        
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("board", cloneBoard(sudokuGrid), "n", 9), "GRID"
        ));
        
        return solve(sudokuGrid, stepListener);
    }

    private static final int GRID_SIZE = 9;
    private static final int EMPTY_CELL = 0;

    /// Résout la grille de Sudoku.
    ///
    /// - **param** `sudokuGrid` la grille `9x9` à résoudre.
    /// - **param** `stepListener` listener pour la visualisation.
    /// - **return** `true` si une solution est trouvée.
    public boolean solve(int[][] sudokuGrid, Consumer<AlgorithmStep> stepListener) {
        if (solveRecursive(sudokuGrid, stepListener)) {
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Sudoku résolu !", 
                Map.of("board", cloneBoard(sudokuGrid), "n", 9), "GRID"
            ));
            return true;
        } else {
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Aucune solution trouvée", 
                Map.of("board", cloneBoard(sudokuGrid), "n", 9), "GRID"
            ));
            return false;
        }
    }

    private boolean solveRecursive(int[][] grid, Consumer<AlgorithmStep> stepListener) {
        for (int currentRow = 0; currentRow < GRID_SIZE; currentRow++) {
            for (int currentCol = 0; currentCol < GRID_SIZE; currentCol++) {
                // Trouver une case vide
                if (grid[currentRow][currentCol] == EMPTY_CELL) {
                    // Essayer les chiffres de 1 à 9
                    for (int candidateNumber = 1; candidateNumber <= GRID_SIZE; candidateNumber++) {
                        
                        stepListener.accept(new AlgorithmStep(
                            getId(), ++stepCount, "Essai de %d à [%d][%d]".formatted(candidateNumber, currentRow, currentCol), 
                            Map.of("board", cloneBoard(grid), "n", 9, "trying", new int[]{currentRow, currentCol}), "GRID"
                        ));

                        if (isValidPlacement(grid, currentRow, currentCol, candidateNumber)) {
                            grid[currentRow][currentCol] = candidateNumber;

                            stepListener.accept(new AlgorithmStep(
                                getId(), ++stepCount, "Placement de %d à [%d][%d]".formatted(candidateNumber, currentRow, currentCol), 
                                Map.of("board", cloneBoard(grid), "n", 9, "placed", new int[]{currentRow, currentCol}), "GRID"
                            ));

                            // Récursion pour la case suivante
                            if (solveRecursive(grid, stepListener)) {
                                return true;
                            }

                            // Backtrack
                            grid[currentRow][currentCol] = EMPTY_CELL;
                            
                            stepListener.accept(new AlgorithmStep(
                                getId(), ++stepCount, "Backtrack à [%d][%d]".formatted(currentRow, currentCol), 
                                Map.of("board", cloneBoard(grid), "n", 9, "backtrack", new int[]{currentRow, currentCol}), "GRID"
                            ));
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
        for (int x = 0; x < GRID_SIZE; x++) {
            if (grid[row][x] == number) return false;
        }

        // Vérifier la colonne
        for (int x = 0; x < GRID_SIZE; x++) {
            if (grid[x][col] == number) return false;
        }

        // Vérifier le bloc 3x3
        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i + startRow][j + startCol] == number) return false;
            }
        }

        return true;
    }

    private int[][] cloneBoard(int[][] board) {
        int[][] clone = new int[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            clone[i] = board[i].clone();
        }
        return clone;
    }

    void main() {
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
        new SudokuSolver().execute(Map.of("sudoku", board), step -> {});
    }
}
