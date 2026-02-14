package com.algo.backtracking.knights;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Consumer;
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
    private int stepCount = 0;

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
    public String getPseudoCode() {
        return """
            function solveKT(x, y, movei, sol, xMove, yMove):
                if movei == N*N:
                    return true
                for k = 0 to 7:
                    next_x = x + xMove[k]
                    next_y = y + yMove[k]
                    if isSafe(next_x, next_y, sol):
                        sol[next_x][next_y] = movei
                        if solveKT(next_x, next_y, movei + 1, sol, xMove, yMove):
                            return true
                        sol[next_x][next_y] = -1 // Backtrack
                return false
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(8^(N^2))";
    }

    @Override
    public String getComplexitySpace() {
        return "O(N^2)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B{All Cells Visited?}
                B -- Yes --> C[Return True]
                B -- No --> D[Try 8 Possible Moves]
                D --> E{Is Safe?}
                E -- Yes --> F[Move Knight]
                F --> G[Recursive Call (Move + 1)]
                G -- True --> C
                G -- False --> H[Backtrack (Unmark)]
                H --> D
                E -- No --> D
                D -- All Moves Tried --> I[Return False]
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var n = (int) params.getOrDefault("n", 5);
        this.boardSize = n > 6 ? 5 : n; // Limitation pour éviter les calculs trop longs
        this.chessBoard = new int[boardSize][boardSize];
        for (var row : chessBoard) {
            Arrays.fill(row, -1);
        }
        this.stepCount = 0;

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("board", cloneBoard(chessBoard), "n", boardSize), "GRID"
        ));
        
        return solve(stepListener);
    }

    /// Résout le problème du Cavalier.
    ///
    /// ### Complexité
    /// - **Temporelle** : `O(8^(n²))` où n est la taille de l'échiquier
    /// - **Spatiale** : `O(n²)`
    ///
    /// @param stepListener listener pour la visualisation.
    /// @return `true` si un parcours complet est trouvé, `false` sinon.
    public boolean solve(Consumer<AlgorithmStep> stepListener) {
        IO.println(colorize("Début de la résolution du problème du cavalier (%dx%d)...".formatted(boardSize, boardSize), ANSI_BLUE));
        
        // Le cavalier commence à la case [0,0]
        chessBoard[0][0] = 0;

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "Le cavalier commence à [0,0]", 
            Map.of("board", cloneBoard(chessBoard), "currentPos", new int[]{0, 0}), "GRID"
        ));

        if (solveRecursive(0, 0, 1, stepListener)) {
            IO.println(colorize("\nSolution trouvée :", ANSI_GREEN));
            printBoard();
            return true;
        } else {
            IO.println(colorize("\nAucune solution n'existe pour un échiquier de taille %d".formatted(boardSize), ANSI_RED));
            return false;
        }
    }

    /// Fonction récursive de backtracking pour résoudre le problème du cavalier.
    ///
    /// @param currentX coordonnée X actuelle.
    /// @param currentY coordonnée Y actuelle.
    /// @param moveCount nombre de cases déjà visitées.
    /// @param stepListener listener pour la visualisation.
    /// @return `true` si la solution est trouvée.
    private boolean solveRecursive(int currentX, int currentY, int moveCount, Consumer<AlgorithmStep> stepListener) {
        if (moveCount == boardSize * boardSize) {
            return true;
        }

        // Essayer les 8 mouvements possibles du cavalier
        for (var moveIndex = 0; moveIndex < 8; moveIndex++) {
            var nextX = currentX + X_MOVES[moveIndex];
            var nextY = currentY + Y_MOVES[moveIndex];

            if (isSafe(nextX, nextY)) {
                chessBoard[nextX][nextY] = moveCount;

                if (solveRecursive(nextX, nextY, moveCount + 1, stepListener)) {
                    return true;
                }

                // Backtracking
                chessBoard[nextX][nextY] = -1;
            }
        }

        return false;
    }

    /// Vérifie si le mouvement est valide (dans les limites et case non visitée).
    ///
    /// @param x coordonnée X.
    /// @param y coordonnée Y.
    /// @return `true` si le mouvement est sûr.
    private boolean isSafe(int x, int y) {
        return (x >= 0 && x < boardSize && y >= 0 && y < boardSize && chessBoard[x][y] == -1);
    }

    /// Affiche l'état actuel de l'échiquier.
    private void printBoard() {
        for (var row = 0; row < boardSize; row++) {
            for (var col = 0; col < boardSize; col++) {
                IO.print("%2d ".formatted(chessBoard[row][col]));
            }
            IO.println("");
        }
    }

    /// Crée une copie profonde de l'échiquier.
    ///
    /// @param board le tableau à cloner.
    /// @return la copie du tableau.
    private int[][] cloneBoard(int[][] board) {
        var clone = new int[board.length][board.length];
        for (var i = 0; i < board.length; i++) {
            clone[i] = board[i].clone();
        }
        return clone;
    }

    void main() {
        // Un échiquier 8x8 prendrait beaucoup de temps sans heuristiques (ex: règle de Warnsdorff)
        // On teste ici sur un 5x5 ou 6x6 pour la rapidité.
        var tour = new KnightsTour(5);
        tour.solve(step -> {});
    }
}
