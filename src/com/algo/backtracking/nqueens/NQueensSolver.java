package com.algo.backtracking.nqueens;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe NQueensSolver implémente l'algorithme des N-Reines en utilisant le backtracking.
 * Le but est de placer N reines sur un échiquier de taille N*N sans qu'aucune ne puisse en attaquer une autre.
 */
public class NQueensSolver {

    private final int n;
    private final int[][] board;

    public NQueensSolver(int n) {
        this.n = n;
        this.board = new int[n][n];
    }

    /**
     * Résout le problème des N-Reines.
     */
    public void solve() {
        System.out.println(colorize("Début de la résolution du problème des %d reines...".formatted(n), ANSI_BLUE));
        if (solveRecursive(0)) {
            System.out.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printBoard();
        } else {
            System.out.println(colorize("\nAucune solution n'existe pour N = %d".formatted(n), ANSI_RED));
        }
    }

    /**
     * Fonction récursive de backtracking pour placer les reines.
     * 
     * @param col l'index de la colonne actuelle.
     * @return true si une solution est trouvée.
     */
    private boolean solveRecursive(int col) {
        // Cas de base : toutes les reines sont placées
        if (col >= n) {
            return true;
        }

        // Essayer de placer une reine dans chaque ligne de la colonne actuelle
        for (int row = 0; row < n; row++) {
            if (isSafe(row, col)) {
                // Placer la reine
                board[row][col] = 1;
                System.out.println(colorize("Placement d'une reine à [%d][%d]".formatted(row, col), ANSI_PURPLE));

                // Passer à la colonne suivante
                if (solveRecursive(col + 1)) {
                    return true;
                }

                // Si placer la reine ici ne mène pas à une solution, on retire la reine (backtrack)
                board[row][col] = 0;
                System.out.println(colorize("Backtrack : retrait de la reine à [%d][%d]".formatted(row, col), ANSI_YELLOW));
            }
        }

        return false;
    }

    /**
     * Vérifie si une reine peut être placée en board[row][col].
     */
    private boolean isSafe(int row, int col) {
        int i, j;

        // Vérifier la ligne à gauche
        for (i = 0; i < col; i++) {
            if (board[row][i] == 1) return false;
        }

        // Vérifier la diagonale supérieure gauche
        for (i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) return false;
        }

        // Vérifier la diagonale inférieure gauche
        for (i = row, j = col; j >= 0 && i < n; i++, j--) {
            if (board[i][j] == 1) return false;
        }

        return true;
    }

    private void printBoard() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(board[i][j] == 1 ? " Q " : " . ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        NQueensSolver solver = new NQueensSolver(4);
        solver.solve();
    }
}
