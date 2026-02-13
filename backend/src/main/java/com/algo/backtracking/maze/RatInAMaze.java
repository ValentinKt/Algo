package com.algo.backtracking.maze;





import com.algo.base.Algorithm;
import static com.algo.utils.ColorUtils.*;
import com.algo.utils.IO;
import java.util.Map;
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
    public Object execute(Map<String, Object> params) {
        int[][] maze = (int[][]) params.get("maze");
        if (maze == null) return false;
        
        // Re-initialize for each execution since it's a Component
        this.gridSize = maze.length;
        this.mazeLayout = maze;
        this.solutionPath = new int[gridSize][gridSize];
        
        return solve();
    }

    /// Résout le problème du labyrinthe.
    ///
    /// - **return** `true` si un chemin existe, `false` sinon.
    public boolean solve() {
        IO.println(colorize("Début de la recherche de chemin dans le labyrinthe...", ANSI_BLUE));
        
        if (solveRecursive(0, 0)) {
            IO.println(colorize("\nChemin trouvé :", ANSI_GREEN));
            printSolutionPath();
            return true;
        } else {
            IO.println(colorize("\nAucun chemin n'existe dans ce labyrinthe.", ANSI_RED));
            return false;
        }
    }

    private boolean solveRecursive(int currentX, int currentY) {
        // Cas de base : destination atteinte
        if (currentX == gridSize - 1 && currentY == gridSize - 1) {
            solutionPath[currentX][currentY] = 1;
            return true;
        }

        // Vérifier si [currentX, currentY] est valide
        if (isValidMove(currentX, currentY)) {
            // Marquer cette case comme faisant partie du chemin
            solutionPath[currentX][currentY] = 1;

            // Se déplacer vers le bas
            if (solveRecursive(currentX + 1, currentY)) {
                return true;
            }

            // Se déplacer vers la droite
            if (solveRecursive(currentX, currentY + 1)) {
                return true;
            }

            // Backtrack : retirer cette case du chemin
            solutionPath[currentX][currentY] = 0;
            return false;
        }

        return false;
    }

    private boolean isValidMove(int x, int y) {
        return (x >= 0 && x < gridSize && y >= 0 && y < gridSize && mazeLayout[x][y] == 1);
    }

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

    void main() {
        // 1 = libre, 0 = mur
        var maze = new int[][]{
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {0, 1, 0, 0},
            {1, 1, 1, 1}
        };

        var solver = new RatInAMaze(maze);
        solver.solve();
    }
}
