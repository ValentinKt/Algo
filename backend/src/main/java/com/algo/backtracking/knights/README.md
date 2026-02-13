# Problème du Cavalier (Knight's Tour)

Ce module implémente le problème du **Cavalier d'Euler** en utilisant le backtracking.

## Description
Le problème du cavalier consiste à trouver un parcours sur un échiquier de taille $n \times n$ tel que le cavalier visite chaque case exactement une fois. C'est un problème de chemin hamiltonien dans le graphe des mouvements du cavalier.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Placer le cavalier en [0,0]]
    B --> C[Compteur de mouvements k = 1]
    C --> D{k == n*n ?}
    D -- Oui --> E[Retourner Succès]
    D -- Non --> F[Essayer les 8 mouvements possibles]
    F --> G{Mouvement valide ?}
    G -- Oui --> H[Marquer la case avec k]
    H --> I[Appel récursif pour k + 1]
    I -- Succès --> E
    I -- Échec --> J[Démousser la case - Backtrack]
    J --> K{Plus de mouvements ?}
    G -- Non --> K
    K -- Non --> F
    K -- Oui --> L[Retourner Échec]
```

## Pseudo-code
```text
FONCTION resoudreCavalier(x, y, k):
    SI k == n * n:
        RETOURNER VRAI

    POUR chaque mouvement (dx, dy) possible:
        nx = x + dx
        ny = y + dy
        
        SI estValide(nx, ny):
            echiquier[nx][ny] = k
            SI resoudreCavalier(nx, ny, k + 1) == VRAI:
                RETOURNER VRAI
            echiquier[nx][ny] = -1 // Backtrack

    RETOURNER FAUX

FONCTION estValide(x, y):
    RETOURNER (0 <= x < n ET 0 <= y < n ET echiquier[x][y] == -1)
```

## Complexité
- **Temporelle** : $O(8^{n^2})$, où $n$ est la dimension de l'échiquier. En pratique, l'algorithme est très lent pour $n > 8$ sans heuristiques (comme la règle de Warnsdorff).
- **Spatiale** : $O(n^2)$ pour stocker l'échiquier et la pile de récursion.
