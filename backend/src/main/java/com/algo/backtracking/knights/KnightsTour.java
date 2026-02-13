package com.algo.backtracking.knights;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import org.springframework.stereotype.Component;

/// # KnightsTour
///
/// La classe KnightsTour implémente le problème du Cavalier d'Euler utilisant le backtracking.
/// Le cavalier doit visiter chaque case de l'échiquier exactement une fois.
@Component
public class KnightsTour implements Algorithm {

    private int boardSize;
    private int[][] chessBoard;
    private static final int[] X_MOVES = {2, 1, -1, -2, -2, -1, 1, 2};
    private static final int[] Y_MOVES = {1, 2, 2, 1, -1, -2, -2, -1};

    public KnightsTour() {
        // Default constructor for Spring component
    }

    public KnightsTour(int boardSize) {
        this.boardSize = boardSize;
        this.chessBoard = new int[boardSize][boardSize];
        for (var row : chessBoard) {
            Arrays.fill(row, -1);
        }
    }

    @Override
    public String getId() {
        return "knights-tour";
    }

    @Override
    public String getName() {
        return "Problème du Cavalier (Knight's Tour)";
    }

    @Override
    public String getDescription() {
        return "Algorithme de backtracking pour trouver un parcours complet d'un cavalier sur un échiquier.";
    }

    @Override
    public String getCategory() {
        return "BACKTRACKING";
    }

    @Override
    public Object execute(Map<String, Object> params) {
        int n = (int) params.getOrDefault("n", 5);
        this.boardSize = n > 6 ? 5 : n; // Limitation pour éviter les calculs trop longs
        this.chessBoard = new int[boardSize][boardSize];
        for (var row : chessBoard) {
            Arrays.fill(row, -1);
        }
        return solve();
    }

    /// Résout le problème du Cavalier.
    ///
    /// - **return** `true` si un parcours complet est trouvé, `false` sinon.
    public boolean solve() {
        IO.println(colorize("Début de la résolution du problème du cavalier (%dx%d)...".formatted(boardSize, boardSize), ANSI_BLUE));
        
        // Le cavalier commence à la case [0,0]
        chessBoard[0][0] = 0;

        if (solveRecursive(0, 0, 1)) {
            IO.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printBoard();
            return true;
        } else {
            IO.println(colorize("\nAucune solution n'existe pour un échiquier de taille %d".formatted(boardSize), ANSI_RED));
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
        for (int[] row : chessBoard) {
            IO.println(Arrays.toString(row).replaceAll("[\\[\\],]", ""));
        }
    }

    void main() {
        // Un échiquier 8x8 prendrait beaucoup de temps sans heuristiques (ex: règle de Warnsdorff)
        // On teste ici sur un 5x5 ou 6x6 pour la rapidité.
        var tour = new KnightsTour(5);
        tour.solve();
    }
}
