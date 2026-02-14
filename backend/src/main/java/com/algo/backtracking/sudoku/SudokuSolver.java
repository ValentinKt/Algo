package com.algo.backtracking.sudoku;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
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

    @Override
    public String getPseudoCode() {
        return """
            function solveSudoku(board):
                row, col = findEmptyLocation(board)
                if no empty location:
                    return true
                for num = 1 to 9:
                    if isSafe(board, row, col, num):
                        board[row][col] = num
                        if solveSudoku(board):
                            return true
                        board[row][col] = 0 // Backtrack
                return false
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(9^(n*n))";
    }

    @Override
    public String getComplexitySpace() {
        return "O(n*n)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B{Find Empty Cell}
                B -- None --> C[Return True]
                B -- Found --> D[Try numbers 1-9]
                D --> E{Is Safe?}
                E -- Yes --> F[Place Number]
                F --> G[Recursive Call]
                G -- True --> C
                G -- False --> H[Backtrack (Reset Cell)]
                H --> D
                E -- No --> D
                D -- All tried --> I[Return False]
            """;
    }

    private int stepCount = 0;

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var sudokuGrid = (int[][]) params.get("sudoku");
        if (sudokuGrid == null) return false;
        stepCount = 0;
        
        IO.println(colorize("Début de la résolution du Sudoku...", ANSI_BLUE));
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
    /// ### Complexité
    /// - **Temporelle** : `O(9^(n²))`
    /// - **Spatiale** : `O(n²)`
    ///
    /// @param sudokuGrid la grille `9x9` à résoudre.
    /// @param stepListener listener pour la visualisation.
    /// @return `true` si une solution est trouvée.
    public boolean solve(int[][] sudokuGrid, Consumer<AlgorithmStep> stepListener) {
        if (solveRecursive(sudokuGrid, stepListener)) {
            IO.println(colorize("\nSudoku résolu avec succès !", ANSI_GREEN));
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Sudoku résolu !", 
                Map.of("board", cloneBoard(sudokuGrid), "n", 9), "GRID"
            ));
            return true;
        } else {
            IO.println(colorize("\nAucune solution trouvée pour ce Sudoku.", ANSI_RED));
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Aucune solution trouvée", 
                Map.of("board", cloneBoard(sudokuGrid), "n", 9), "GRID"
            ));
            return false;
        }
    }

    /// Fonction récursive de backtracking pour résoudre la grille de Sudoku.
    ///
    /// @param grid la grille de Sudoku.
    /// @param stepListener listener pour la visualisation.
    /// @return `true` si la solution est trouvée.
    private boolean solveRecursive(int[][] grid, Consumer<AlgorithmStep> stepListener) {
        for (var currentRow = 0; currentRow < GRID_SIZE; currentRow++) {
            for (var currentCol = 0; currentCol < GRID_SIZE; currentCol++) {
                // Trouver une case vide
                if (grid[currentRow][currentCol] == EMPTY_CELL) {
                    // Essayer les chiffres de 1 à 9
                    for (var candidateNumber = 1; candidateNumber <= GRID_SIZE; candidateNumber++) {
                        if (isSafe(grid, currentRow, currentCol, candidateNumber)) {
                            IO.println(colorize("  Essai du chiffre %d à la position (%d, %d)".formatted(candidateNumber, currentRow, currentCol), ANSI_CYAN));
                            grid[currentRow][currentCol] = candidateNumber;

                            // Récursion pour la case suivante
                            if (solveRecursive(grid, stepListener)) {
                                return true;
                            }

                            // Backtrack
                            IO.println(colorize("  Backtrack : retrait du chiffre %d à la position (%d, %d)".formatted(candidateNumber, currentRow, currentCol), ANSI_YELLOW));
                            grid[currentRow][currentCol] = EMPTY_CELL;
                        }
                    }
                    return false; // Pas de chiffre possible pour cette case
                }
            }
        }
        return true; // Grille remplie
    }

    /// Vérifie si le placement d'un chiffre est valide.
    ///
    /// @param grid la grille.
    /// @param row ligne.
    /// @param col colonne.
    /// @param number chiffre à tester.
    /// @return `true` si le placement est sûr.
    private boolean isSafe(int[][] grid, int row, int col, int number) {
        // Vérifier la ligne et la colonne
        for (var i = 0; i < GRID_SIZE; i++) {
            if (grid[row][i] == number || grid[i][col] == number) {
                return false;
            }
        }

        // Vérifier le sous-bloc 3x3
        var boxRowStart = row - row % 3;
        var boxColStart = col - col % 3;
        for (var i = boxRowStart; i < boxRowStart + 3; i++) {
            for (var j = boxColStart; j < boxColStart + 3; j++) {
                if (grid[i][j] == number) {
                    return false;
                }
            }
        }

        return true;
    }

    /// Crée une copie profonde de la grille.
    ///
    /// @param board le tableau à cloner.
    /// @return la copie du tableau.
    private int[][] cloneBoard(int[][] board) {
        var clone = new int[board.length][board[0].length];
        for (var i = 0; i < board.length; i++) {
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
