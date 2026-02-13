package com.algo.backtracking.nqueens;

import static com.algo.utils.ColorUtils.*;

/// # NQueensSolver
///
/// La classe NQueensSolver implémente l'algorithme des N-Reines en utilisant le backtracking.
/// Le but est de placer `N` reines sur un échiquier de taille `N*N` sans qu'aucune ne puisse en attaquer une autre.
public class NQueensSolver {

    private final int boardSize;
    private final int[][] chessBoard;

    public NQueensSolver(int boardSize) {
        if (boardSize <= 0) {
            throw new IllegalArgumentException("La taille de l'échiquier doit être positive.");
        }
        super(); // Flexible Constructor Bodies: statements before super()
        this.boardSize = boardSize;
        this.chessBoard = new int[boardSize][boardSize];
    }

    /// Résout le problème des N-Reines.
    public void solve() {
        System.out.println(colorize("Début de la résolution du problème des %d reines...".formatted(boardSize), ANSI_BLUE));
        if (solveRecursive(0)) {
            System.out.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printBoard();
        } else {
            System.out.println(colorize("\nAucune solution n'existe pour N = %d".formatted(boardSize), ANSI_RED));
        }
    }

    /// Fonction récursive de backtracking pour placer les reines.
    ///
    /// - **param** `currentColumn` l'index de la colonne actuelle.
    /// - **return** `true` si une solution est trouvée.
    private boolean solveRecursive(int currentColumn) {
        // Cas de base : toutes les reines sont placées
        if (currentColumn >= boardSize) {
            return true;
        }

        // Essayer de placer une reine dans chaque ligne de la colonne actuelle
        for (var currentRow = 0; currentRow < boardSize; currentRow++) {
            if (isSafePosition(currentRow, currentColumn)) {
                // Placer la reine
                chessBoard[currentRow][currentColumn] = 1;
                System.out.println(colorize("Placement d'une reine à [%d][%d]".formatted(currentRow, currentColumn), ANSI_PURPLE));

                // Passer à la colonne suivante
                if (solveRecursive(currentColumn + 1)) {
                    return true;
                }

                // Si placer la reine ici ne mène pas à une solution, on retire la reine (backtrack)
                chessBoard[currentRow][currentColumn] = 0;
                System.out.println(colorize("Backtrack : retrait de la reine à [%d][%d]".formatted(currentRow, currentColumn), ANSI_YELLOW));
            }
        }

        return false;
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
                System.out.print(cell == 1 ? " Q " : " . ");
            }
            System.out.println();
        }
    }

    // Instance main method (Java 25)
    void main() {
        var solver = new NQueensSolver(4);
        solver.solve();
    }
}
