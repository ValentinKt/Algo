package com.algo.backtracking.nqueens;

import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Map;
import java.util.function.Consumer;
import com.algo.model.AlgorithmStep;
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
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        int n = (int) params.getOrDefault("n", 8);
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
    private boolean solveRecursive(int currentColumn, Consumer<AlgorithmStep> stepListener) {
        // Cas de base : toutes les reines sont placées
        if (currentColumn >= boardSize) {
            return true;
        }

        // Essayer de placer une reine dans chaque ligne de la colonne actuelle
        for (var currentRow = 0; currentRow < boardSize; currentRow++) {
            
            // Signaler la tentative
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Essai de placement à [%d][%d]".formatted(currentRow, currentColumn), 
                Map.of("board", cloneBoard(), "n", boardSize, "trying", new int[]{currentRow, currentColumn}), "GRID"
            ));

            if (isSafePosition(currentRow, currentColumn)) {
                // Placer la reine
                chessBoard[currentRow][currentColumn] = 1;
                IO.println(colorize("Placement d'une reine à [%d][%d]".formatted(currentRow, currentColumn), ANSI_PURPLE));

                // Signaler le placement
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Reine placée à [%d][%d]".formatted(currentRow, currentColumn), 
                    Map.of("board", cloneBoard(), "n", boardSize, "placed", new int[]{currentRow, currentColumn}), "GRID"
                ));

                // Passer à la colonne suivante
                if (solveRecursive(currentColumn + 1, stepListener)) {
                    return true;
                }

                // Si placer la reine ici ne mène pas à une solution, on retire la reine (backtrack)
                chessBoard[currentRow][currentColumn] = 0;
                IO.println(colorize("Backtrack : retrait de la reine à [%d][%d]".formatted(currentRow, currentColumn), ANSI_YELLOW));
                
                // Signaler le backtrack
                stepListener.accept(new AlgorithmStep(
                    getId(), ++stepCount, "Backtrack à [%d][%d]".formatted(currentRow, currentColumn), 
                    Map.of("board", cloneBoard(), "n", boardSize, "backtrack", new int[]{currentRow, currentColumn}), "GRID"
                ));
            }
        }

        return false;
    }

    private int[][] cloneBoard() {
        int[][] clone = new int[boardSize][boardSize];
        for (int i = 0; i < boardSize; i++) {
            clone[i] = chessBoard[i].clone();
        }
        return clone;
    }

    /// Vérifie si une reine peut être placée en chessBoard[row][col].
    private boolean isSafePosition(int row, int col) {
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

    private void printBoard() {
        for (var row : chessBoard) {
            for (var cell : row) {
                IO.print(cell == 1 ? " Q " : " . ");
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
