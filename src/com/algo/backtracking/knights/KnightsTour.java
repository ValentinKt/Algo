package com.algo.backtracking.knights;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe KnightsTour implémente le problème du Cavalier d'Euler utilisant le backtracking.
 * Le cavalier doit visiter chaque case de l'échiquier exactement une fois.
 */
public class KnightsTour {

    private final int size;
    private final int[][] board;
    private final int[] xMove = {2, 1, -1, -2, -2, -1, 1, 2};
    private final int[] yMove = {1, 2, 2, 1, -1, -2, -2, -1};

    public KnightsTour(int size) {
        this.size = size;
        this.board = new int[size][size];
        for (int i = 0; i < size; i++) {
            Arrays.fill(board[i], -1);
        }
    }

    /**
     * Résout le problème du Cavalier.
     */
    public boolean solve() {
        System.out.println(colorize("Début de la résolution du problème du cavalier (%dx%d)...".formatted(size, size), ANSI_BLUE));
        
        // Le cavalier commence à la case [0,0]
        board[0][0] = 0;

        if (solveRecursive(0, 0, 1)) {
            System.out.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printBoard();
            return true;
        } else {
            System.out.println(colorize("\nAucune solution n'existe pour un échiquier de taille %d".formatted(size), ANSI_RED));
            return false;
        }
    }

    private boolean solveRecursive(int x, int y, int moveCount) {
        if (moveCount == size * size) {
            return true;
        }

        for (int k = 0; k < 8; k++) {
            int nextX = x + xMove[k];
            int nextY = y + yMove[k];

            if (isSafe(nextX, nextY)) {
                board[nextX][nextY] = moveCount;
                if (solveRecursive(nextX, nextY, moveCount + 1)) {
                    return true;
                }
                // Backtrack
                board[nextX][nextY] = -1;
            }
        }

        return false;
    }

    private boolean isSafe(int x, int y) {
        return (x >= 0 && x < size && y >= 0 && y < size && board[x][y] == -1);
    }

    private void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.printf("%2d ", board[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Un échiquier 8x8 prendrait beaucoup de temps sans heuristiques (ex: règle de Warnsdorff)
        // On teste ici sur un 5x5 ou 6x6 pour la rapidité.
        KnightsTour tour = new KnightsTour(5);
        tour.solve();
    }
}
