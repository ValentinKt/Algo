# Problème du Cavalier (Knight's Tour)

## Description

Le problème du cavalier consiste à trouver un chemin sur un échiquier tel que le cavalier visite chaque case exactement une seule fois, en respectant ses règles de déplacement en "L".

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> CheckMoves{Toutes cases visitées?}
    CheckMoves -- Oui --> Found[Retourner true]
    CheckMoves -- Non --> LoopMoves[Boucle 8 mouvements possibles]
    LoopMoves --> CalcNext[Calculer x, y suivants]
    CalcNext --> IsSafe{x, y valides et non visités?}
    IsSafe -- Oui --> Mark[Marquer x, y visités]
    Mark --> Recurse[Appel récursif move + 1]
    Recurse -- Succès --> Found
    Recurse -- Échec --> Unmark[Désassigner backtrack]
    Unmark --> NextMove[Essayer mouvement suivant]
    IsSafe -- Non --> NextMove
    NextMove --> LoopMoves
    LoopMoves -- Fin boucle --> NotFound[Retourner false]
    Found --> End([Fin])
    NotFound --> End
```

## Pseudo-code

```text
fonction cavalier(x, y, numCoup, plateau)
    si numCoup == N * N alors retourner vrai
    
    pour chaque mouvement (dx, dy) possible
        nx ← x + dx
        ny ← y + dy
        si nx, ny sont valides et plateau[nx][ny] == -1 alors
            plateau[nx][ny] ← numCoup
            si cavalier(nx, ny, numCoup + 1, plateau) alors
                retourner vrai
            fin si
            plateau[nx][ny] ← -1 // Backtrack
        fin si
    fin pour
    
    retourner faux
fin fonction
```

1. On place le cavalier sur la première case du plateau.
2. Essayer l'un des 8 mouvements possibles du cavalier.
3. Si le mouvement mène à une case non visitée sur l'échiquier, marquer la case et passer récursivement au mouvement suivant.
4. Si aucun mouvement ne mène à une solution, annuler le marquage de la case actuelle (backtrack) et essayer un autre mouvement.
5. L'algorithme se termine quand toutes les cases (N*N) ont été visitées.

## Complexité

- **Temporelle :** O(8^(N*N)) - Très coûteux sans optimisation (comme la règle de Warnsdorff).
- **Spatiale :** O(N*N) - Pour la matrice représentant l'échiquier.
