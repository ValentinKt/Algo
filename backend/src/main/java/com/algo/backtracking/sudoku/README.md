# Solveur de Sudoku (Sudoku Solver)

## Description
Le solveur de Sudoku utilise un algorithme de **backtracking** pour remplir une grille de 9x9 cases. Il explore chaque case vide, tente d'y placer un chiffre de 1 à 9, et vérifie si ce chiffre respecte les règles du Sudoku (pas de doublon dans la ligne, la colonne ou le sous-bloc 3x3). Si une impasse est rencontrée, l'algorithme revient en arrière (backtrack) pour essayer d'autres combinaisons.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Trouver une case vide L,C]
    B --> C{Case trouvée?}
    C -- Non --> D[Grille Complète / Solution]
    C -- Oui --> E[Chiffre = 1]
    E --> F{Chiffre <= 9?}
    F -- Oui --> G{Est valide?}
    G -- Oui --> H[Placer Chiffre]
    H --> I[Appel Récursif]
    I --> J{Réussite?}
    J -- Oui --> D
    J -- Non --> K[Enlever Chiffre / Backtrack]
    K --> L[Chiffre = Chiffre + 1]
    L --> F
    G -- Non --> L
    F -- Non --> M[Retourner Faux]
```

## Pseudo-code
```text
procedure resoudreSudoku(grille)
    si plus de cases vides
        retourner vrai
        
    (ligne, col) = trouverCaseVide(grille)
    
    pour chiffre de 1 à 9
        si estValide(grille, ligne, col, chiffre)
            grille[ligne][col] = chiffre
            
            si resoudreSudoku(grille)
                retourner vrai
                
            grille[ligne][col] = 0 // Backtrack
            
    retourner faux
fin procedure
```

## Complexité
- **Temporelle** : `O(9^(N²))` où N=9 - Dans le pire des cas, l'algorithme explore un nombre exponentiel de combinaisons.
- **Spatiale** : `O(N²)` - Pour stocker la grille et la pile d'appels récursifs.
