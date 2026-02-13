# Problème des N-Reines (N-Queens)

## Description
Le problème des N-Reines consiste à placer `N` reines sur un échiquier de taille `N x N` de telle sorte qu'aucune reine ne puisse en attaquer une autre. Cela signifie qu'aucune reine ne peut partager la même ligne, la même colonne ou la même diagonale avec une autre reine. L'algorithme utilise le **backtracking** pour explorer les configurations possibles et revenir en arrière lorsqu'une impasse est rencontrée.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Placer Reine dans Colonne C]
    B --> C{Ligne L valide?}
    C -- Oui --> D[Placer Reine en L,C]
    D --> E{Toutes les reines placées?}
    E -- Oui --> F[Solution Trouvée]
    E -- Non --> G[Passer à la Colonne C+1]
    G --> B
    C -- Non --> H{Plus de lignes?}
    H -- Non --> I[Essayer ligne suivante L+1]
    I --> C
    H -- Oui --> J[Backtrack: Revenir Colonne C-1]
    J --> B
    F --> K[Fin]
```

## Pseudo-code
```text
procedure resoudreNReines(echiquier, col)
    si col >= N
        retourner vrai // Toutes les reines sont placées
        
    pour chaque ligne de 0 à N-1
        si estSûr(echiquier, ligne, col)
            echiquier[ligne][col] = 1 // Placer la reine
            
            si resoudreNReines(echiquier, col + 1)
                retourner vrai
                
            echiquier[ligne][col] = 0 // Backtrack
            
    retourner faux
fin procedure
```

## Complexité
- **Temporelle** : `O(N!)` - L'algorithme explore les permutations possibles des lignes.
- **Spatiale** : `O(N²)` - Pour stocker l'état de l'échiquier.
