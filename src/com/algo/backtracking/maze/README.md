# Rat dans un Labyrinthe (Rat in a Maze)

## Description

Le but est d'aider un rat à traverser un labyrinthe (matrice N×N) du point de départ [0,0] au point d'arrivée [N-1,N-1]. Certaines cases sont bloquées (0) et d'autres sont libres (1).

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> CheckEnd{Sortie atteinte?}
    CheckEnd -- Oui --> Found[Retourner true]
    CheckEnd -- Non --> IsSafe{Case (x,y) franchissable?}
    IsSafe -- Oui --> Mark[Marquer (x,y) dans chemin]
    Mark --> TryDown[Aller en Bas (x+1, y)]
    TryDown -- Succès --> Found
    TryDown -- Échec --> TryRight[Aller à Droite (x, y+1)]
    TryRight -- Succès --> Found
    TryRight -- Échec --> Unmark[Désassigner backtrack]
    Unmark --> NotFound[Retourner false]
    IsSafe -- Non --> NotFound
    Found --> End([Fin])
    NotFound --> End
```

## Pseudo-code

```text
fonction resoudreLabyrinthe(x, y, labyrinthe, solution)
    si x, y est la sortie alors
        solution[x][y] ← 1
        retourner vrai
    fin si
    
    si x, y est valide (pas un mur, dans les limites) alors
        solution[x][y] ← 1
        
        si resoudreLabyrinthe(x + 1, y, labyrinthe, solution) alors retourner vrai
        si resoudreLabyrinthe(x, y + 1, labyrinthe, solution) alors retourner vrai
        
        solution[x][y] ← 0 // Backtrack
    fin si
    
    retourner faux
fin fonction
```

1. On commence à la case d'entrée `(0, 0)`.

## Complexité

- **Temporelle :** O(2^(N*N)) - Car chaque case peut avoir au plus 2 directions (droite et bas dans notre version simple).
- **Spatiale :** O(N*N) - Pour la matrice de solution.
