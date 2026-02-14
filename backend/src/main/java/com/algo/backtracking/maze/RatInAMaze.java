package com.algo.backtracking.maze;





import com.algo.base.Algorithm;
import com.algo.model.AlgorithmStep;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Map;
import java.util.function.Consumer;
import org.springframework.stereotype.Component;

/// # RatInAMaze
///
/// La classe RatInAMaze implémente l'algorithme du rat dans un labyrinthe.
/// Le but est de trouver un chemin du coin supérieur gauche au coin inférieur droit.
@Component
public class RatInAMaze implements Algorithm {

    private int gridSize;
    private int[][] mazeLayout;
    private int[][] solutionPath;
    private int stepCount = 0;

    public RatInAMaze() {
        // Default constructor for Spring component
    }

    public RatInAMaze(int[][] mazeLayout) {
        this.gridSize = mazeLayout.length;
        this.mazeLayout = mazeLayout;
        this.solutionPath = new int[gridSize][gridSize];
    }

    @Override
    public String getId() {
        return "rat-in-a-maze";
    }

    @Override
    public String getName() {
        return "Rat dans un Labyrinthe";
    }

    @Override
    public String getDescription() {
        return "Algorithme de backtracking pour trouver un chemin dans un labyrinthe de la case (0,0) à (n-1,n-1).";
    }

    @Override
    public String getCategory() {
        return "BACKTRACKING";
    }

    @Override
    public String getPseudoCode() {
        return """
            function solveMaze(maze, x, y, sol):
                if x, y is goal:
                    sol[x][y] = 1
                    return true
                if isSafe(maze, x, y):
                    sol[x][y] = 1
                    if solveMaze(maze, x+1, y, sol): return true
                    if solveMaze(maze, x, y+1, sol): return true
                    sol[x][y] = 0 // Backtrack
                    return false
                return false
            """;
    }

    @Override
    public String getComplexityTime() {
        return "O(2^(N^2))";
    }

    @Override
    public String getComplexitySpace() {
        return "O(N^2)";
    }

    @Override
    public String getMermaid() {
        return """
            graph TD
                A[Start] --> B{Is Goal?}
                B -- Yes --> C[Return True]
                B -- No --> D{Is Safe?}
                D -- Yes --> E[Mark Path]
                E --> F[Move Right]
                F -- Success --> C
                F -- Fail --> G[Move Down]
                G -- Success --> C
                G -- Fail --> H[Backtrack (Unmark)]
                H --> I[Return False]
                D -- No --> I
            """;
    }

    @Override
    public Object execute(Map<String, Object> params, Consumer<AlgorithmStep> stepListener) {
        var maze = (int[][]) params.get("maze");
        if (maze == null) return false;
        
        // Re-initialize for each execution since it's a Component
        this.gridSize = maze.length;
        this.mazeLayout = maze;
        this.solutionPath = new int[gridSize][gridSize];
        this.stepCount = 0;

        stepListener.accept(new AlgorithmStep(
            getId(), ++stepCount, "État initial", 
            Map.of("board", cloneBoard(mazeLayout), "n", gridSize), "GRID"
        ));
        
        return solve(stepListener);
    }

    /// Résout le problème du labyrinthe.
    ///
    /// ### Complexité
    /// - **Temporelle** : `O(2^(n²))`
    /// - **Spatiale** : `O(n²)`
    ///
    /// @param stepListener listener pour la visualisation.
    /// @return `true` si un chemin existe, `false` sinon.
    public boolean solve(Consumer<AlgorithmStep> stepListener) {
        IO.println(colorize("Début de la recherche de chemin dans le labyrinthe...", ANSI_BLUE));
        
        if (solveRecursive(0, 0, stepListener)) {
            IO.println(colorize("\nChemin trouvé :", ANSI_GREEN));
            printSolutionPath();
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Chemin trouvé !", 
                Map.of("board", cloneBoard(solutionPath), "n", gridSize), "GRID"
            ));
            return true;
        } else {
            IO.println(colorize("\nAucun chemin n'existe dans ce labyrinthe.", ANSI_RED));
            stepListener.accept(new AlgorithmStep(
                getId(), ++stepCount, "Aucun chemin possible", 
                Map.of("board", cloneBoard(solutionPath), "n", gridSize), "GRID"
            ));
            return false;
        }
    }

    /// Fonction récursive de backtracking pour résoudre le problème du labyrinthe.
    ///
    /// @param currentX coordonnée X actuelle.
    /// @param currentY coordonnée Y actuelle.
    /// @param stepListener listener pour la visualisation.
    /// @return `true` si la solution est trouvée.
    private boolean solveRecursive(int currentX, int currentY, Consumer<AlgorithmStep> stepListener) {
        // Cas de base : destination atteinte
        if (currentX == gridSize - 1 && currentY == gridSize - 1) {
            solutionPath[currentX][currentY] = 1;
            return true;
        }

        // Vérifier si [currentX, currentY] est valide
        if (isSafe(currentX, currentY)) {
            // Marquer cette case comme faisant partie du chemin
            solutionPath[currentX][currentY] = 1;

            // Se déplacer vers le bas
            if (solveRecursive(currentX + 1, currentY, stepListener)) {
                return true;
            }

            // Se déplacer vers la droite
            if (solveRecursive(currentX, currentY + 1, stepListener)) {
                return true;
            }

            // Backtrack : retirer cette case du chemin
            solutionPath[currentX][currentY] = 0;
            return false;
        }

        return false;
    }

    /// Vérifie si le mouvement est valide (dans les limites et case libre).
    ///
    /// @param x coordonnée X.
    /// @param y coordonnée Y.
    /// @return `true` si le mouvement est sûr.
    private boolean isSafe(int x, int y) {
        return (x >= 0 && x < gridSize && y >= 0 && y < gridSize && mazeLayout[x][y] == 1);
    }

    /// Affiche le chemin de solution trouvé.
    private void printSolutionPath() {
        for (var row : solutionPath) {
            for (var cell : row) {
                if (cell == 1) {
                    IO.print(colorize(" S ", ANSI_GREEN));
                } else {
                    IO.print(" . ");
                }
            }
            IO.println();
        }
    }

    /// Crée une copie profonde du labyrinthe.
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
        // 1 = libre, 0 = mur
        var maze = new int[][]{
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {0, 1, 0, 0},
            {1, 1, 1, 1}
        };

        var solver = new RatInAMaze(maze);
        solver.solve(step -> {});
    }
}
