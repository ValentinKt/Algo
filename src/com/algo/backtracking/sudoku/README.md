# Solveur de Sudoku (Sudoku Solver)

## Description

Le Sudoku est un jeu de logique où le but est de remplir une grille de 9×9 avec des chiffres de 1 à 9, de telle sorte que chaque chiffre apparaisse exactement une fois dans chaque ligne, chaque colonne et chaque sous-grille de 3×3.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> FindEmpty{Trouver case vide?}
    FindEmpty -- Non --> Solved[Retourner true - Grille complète]
    FindEmpty -- Oui --> LoopNums[Boucle chiffre n de 1 à 9]
    LoopNums --> IsValid{n est valide ici?}
    IsValid -- Oui --> Place[Placer n]
    Place --> Recurse[Appel récursif case suivante]
    Recurse -- Succès --> Solved
    Recurse -- Échec --> Reset[Remettre à zéro backtrack]
    Reset --> NextNum[Essayer chiffre suivant]
    IsValid -- Non --> NextNum
    NextNum --> LoopNums
    LoopNums -- Fin boucle --> NotFound[Retourner false]
    Solved --> End([Fin])
    NotFound --> End
```

L'algorithme utilise le **backtracking** :

1. Trouver une case vide dans la grille.
2. Essayer de placer un chiffre de 1 à 9.
3. Vérifier si le placement respecte les règles du Sudoku (ligne, colonne et bloc 3x3).
4. Si le chiffre est valide, passer récursivement à la case vide suivante.
5. Si aucune solution n'est trouvée avec ce chiffre, remettre la case à zéro (backtrack) et essayer le chiffre suivant.
6. L'algorithme s'arrête quand la grille est complète.

## Complexité

- **Temporelle :** O(9^(N*N)) - Bien que le backtracking soit efficace, le pire des cas reste exponentiel.
- **Spatiale :** O(N*N) - Pour stocker la grille (9x9).
