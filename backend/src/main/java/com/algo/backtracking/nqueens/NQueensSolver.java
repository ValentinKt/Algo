package com.algo.backtracking.nqueens;

import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # NQueensSolver
///
/// La classe NQueensSolver implémente l'algorithme des N-Reines en utilisant le backtracking.
/// Le but est de placer `N` reines sur un échiquier de taille `N*N` sans qu'aucune ne puisse en attaquer une autre.
@Component
public class NQueensSolver implements Algorithm {

    @Override
    public String getId() {
        return "n-queens";
    }

    @Override
    public String getName() {
        return "Problème des N-Reines";
    }

    @Override
    public String getDescription() {
        return "Placer N reines sur un échiquier N*N sans qu'elles ne s'attaquent.";
    }

    @Override
    public String getCategory() {
        return "BACKTRACKING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function solveNQueens(board, col):
                if col >= N:
                    return true
                for i = 0 to N-1:
                    if isSafe(board, i, col):
                        board[i][col] = 1
                        if solveNQueens(board, col + 1):
                            return true
                        board[i][col] = 0 // Backtrack
                return false
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(N!)";
    }

    @Override
    public String getComplexitySpace() {
        return "O(N^2)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B{Col >= N?}
                B -- Yes --> C[Return True]
                B -- No --> D[Try Rows 0 to N-1]
                D --> E{Is Safe?}
                E -- Yes --> F[Place Queen]
                F --> G[Recursive Call (Col + 1)]
                G -- True --> C
                G -- False --> H[Backtrack (Remove Queen)]
                H --> D
                E -- No --> D
                D -- All Rows Tried --> I[Return False]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var n = (int) params.getOrDefault("n", 8);
        this.boardSize = n;
        this.chessBoard = new int[boardSize][boardSize];
        this.stepCount = 0;
        solve(stepListener);
        return null;
    }

    private int boardSize;
    private int[][] chessBoard;
    private int stepCount;

    public NQueensSolver() {
        this(8);
    }

    public NQueensSolver(int boardSize) {
        if (boardSize <= 0) {
            throw new IllegalArgumentException("La taille de l'échiquier doit être positive.");
        }
        this.boardSize = boardSize;
        this.chessBoard = new int[boardSize][boardSize];
    }

    /// Résout le problème des N-Reines.
    ///
    /// ### Complexité
    /// - **Temporelle** : `O(n!)`
    /// - **Spatiale** : `O(n²)`
    ///
    /// @param stepListener listener pour la visualisation.
    public void solve(Consumer<AlgorithmStep> stepListener) {
        IO.println(colorize("Début de la résolution du problème des %d reines...".formatted(boardSize), ANSI_BLUE));
        
        // État initial
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("board", cloneBoard(), "n", boardSize), "GRID"
        ));

        if (solveRecursive(0, stepListener)) {
            IO.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printBoard();
        } else {
            IO.println(colorize("\nAucune solution n'existe pour N = %d".formatted(boardSize), ANSI_RED));
        }
        
        // État final
        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Résolution terminée", 
            Map.of("board", cloneBoard(), "n", boardSize), "GRID"
        ));
    }

    /// Fonction récursive de backtracking pour placer les reines.
    ///
    /// @param currentColumn colonne actuelle.
    /// @param stepListener listener pour la visualisation.
    /// @return `true` si la solution est trouvée.
    private boolean solveRecursive(int currentColumn, Consumer<AlgorithmStep> stepListener) {
        // Cas de base : toutes les reines sont placées
        if (currentColumn >= boardSize) {
            return true;
        }

        // Essayer de placer une reine dans chaque ligne de la colonne actuelle
        for (var currentRow = 0; currentRow < boardSize; currentRow++) {
            if (isSafe(currentRow, currentColumn)) {
                // Placer la reine
                chessBoard[currentRow][currentColumn] = 1;
                IO.println(colorize("Placement d'une reine à [%d][%d]".formatted(currentRow, currentColumn), ANSI_PURPLE));

                // Passer à la colonne suivante
                if (solveRecursive(currentColumn + 1, stepListener)) {
                    return true;
                }

                // Si placer la reine ici ne mène pas à une solution, on retire la reine (backtrack)
                chessBoard[currentRow][currentColumn] = 0;
                IO.println(colorize("Backtrack : retrait de la reine à [%d][%d]".formatted(currentRow, currentColumn), ANSI_YELLOW));
            }
        }

        return false;
    }

    /// Crée une copie profonde de l'échiquier.
    ///
    /// @return la copie du tableau.
    private int[][] cloneBoard() {
        var clone = new int[boardSize][boardSize];
        for (var i = 0; i < boardSize; i++) {
            clone[i] = chessBoard[i].clone();
        }
        return clone;
    }

    /// Vérifie si une reine peut être placée en `[row, col]`.
    ///
    /// @param row ligne.
    /// @param col colonne.
    /// @return `true` si le placement est sûr.
    private boolean isSafe(int row, int col) {
        // Vérifier la ligne à gauche
        for (var i = 0; i < col; i++) {
            if (chessBoard[row][i] == 1) return false;
        }

        // Vérifier la diagonale supérieure gauche
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (chessBoard[i][j] == 1) return false;
        }

        // Vérifier la diagonale inférieure gauche
        for (int i = row, j = col; j >= 0 && i < boardSize; i++, j--) {
            if (chessBoard[i][j] == 1) return false;
        }

        return true;
    }

    /// Affiche l'échiquier.
    private void printBoard() {
        for (var row : chessBoard) {
            for (var cell : row) {
                if (cell == 1) {
                    IO.print(colorize(" Q ", ANSI_YELLOW));
                } else {
                    IO.print(" . ");
                }
            }
            IO.println();
        }
    }

    // Instance main method (Java 25)
    void main() {
        var solver = new NQueensSolver(4);
        solver.solve(step -> {});
    }
}
