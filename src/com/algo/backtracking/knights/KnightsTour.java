package com.algo.backtracking.knights;

import static com.algo.utils.ColorUtils.*;
import java.util.Arrays;

/**
 * La classe KnightsTour implémente le problème du Cavalier d'Euler utilisant le backtracking.
 * Le cavalier doit visiter chaque case de l'échiquier exactement une fois.
 */
public class KnightsTour {

    private final int boardSize;
    private final int[][] chessBoard;
    private static final int[] X_MOVES = {2, 1, -1, -2, -2, -1, 1, 2};
    private static final int[] Y_MOVES = {1, 2, 2, 1, -1, -2, -2, -1};

    public KnightsTour(int boardSize) {
        this.boardSize = boardSize;
        this.chessBoard = new int[boardSize][boardSize];
        for (var row : chessBoard) {
            Arrays.fill(row, -1);
        }
    }

    /**
     * Résout le problème du Cavalier.
     */
    public boolean solve() {
        System.out.println(colorize("Début de la résolution du problème du cavalier (%dx%d)...".formatted(boardSize, boardSize), ANSI_BLUE));
        
        // Le cavalier commence à la case [0,0]
        chessBoard[0][0] = 0;

        if (solveRecursive(0, 0, 1)) {
            System.out.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printBoard();
            return true;
        } else {
            System.out.println(colorize("\nAucune solution n'existe pour un échiquier de taille %d".formatted(boardSize), ANSI_RED));
            return false;
        }
    }

    private boolean solveRecursive(int currentX, int currentY, int moveCount) {
        if (moveCount == boardSize * boardSize) {
            return true;
        }

        for (var moveIndex = 0; moveIndex < 8; moveIndex++) {
            var nextX = currentX + X_MOVES[moveIndex];
            var nextY = currentY + Y_MOVES[moveIndex];

            if (isSafeMove(nextX, nextY)) {
                chessBoard[nextX][nextY] = moveCount;
                if (solveRecursive(nextX, nextY, moveCount + 1)) {
                    return true;
                }
                // Backtrack
                chessBoard[nextX][nextY] = -1;
            }
        }

        return false;
    }

    private boolean isSafeMove(int x, int y) {
        return (x >= 0 && x < boardSize && y >= 0 && y < boardSize && chessBoard[x][y] == -1);
    }

    private void printBoard() {
        for (var row : chessBoard) {
            for (var moveNumber : row) {
                System.out.printf("%2d ", moveNumber);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Un échiquier 8x8 prendrait beaucoup de temps sans heuristiques (ex: règle de Warnsdorff)
        // On teste ici sur un 5x5 ou 6x6 pour la rapidité.
        var tour = new KnightsTour(5);
        tour.solve();
    }
}
