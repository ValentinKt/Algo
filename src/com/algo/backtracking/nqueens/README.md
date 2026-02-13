# Problème des N-Reines (N-Queens Problem)

## Description

Le problème des N-Reines consiste à placer N reines sur un échiquier de taille N×N de telle sorte qu'aucune reine ne puisse en attaquer une autre. Cela signifie qu'aucune reine ne doit partager la même ligne, colonne ou diagonale qu'une autre.

## Fonctionnement

L'algorithme utilise la technique du **backtracking** (retour sur trace) :

1. On place une reine dans la première colonne, ligne par ligne.
2. Pour chaque placement, on vérifie s'il est "sûr" (pas d'attaque possible).
3. On passe à la colonne suivante et on répète l'opération.
4. Si aucun placement n'est possible dans une colonne, on revient à la colonne précédente (backtrack) pour déplacer la reine précédente.
5. On continue jusqu'à ce que toutes les reines soient placées ou que toutes les possibilités soient explorées.

## Complexité

- **Temporelle :** O(N!) - Dans le pire des cas, on explore un grand nombre de combinaisons.
- **Spatiale :** O(N²) - Pour stocker l'échiquier.
