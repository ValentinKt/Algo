# Problème des N-Reines (N-Queens Problem)

## Description

Le problème des N-Reines consiste à placer N reines sur un échiquier de taille N×N de telle sorte qu'aucune reine ne puisse en attaquer une autre. Cela signifie qu'aucune reine ne doit partager la même ligne, colonne ou diagonale qu'une autre.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> CheckCol{Toutes reines placées?}
    CheckCol -- Oui --> Found[Retourner true]
    CheckCol -- Non --> LoopRow[Boucle ligne i de 0 à N-1]
    LoopRow --> IsSafe{Sécurisé pour (i, col)?}
    IsSafe -- Oui --> Place[Placer reine en (i, col)]
    Place --> Recurse[Appel récursif col + 1]
    Recurse -- Succès --> Found
    Recurse -- Échec --> Remove[Retirer reine backtrack]
    Remove --> NextRow[Essayer ligne suivante]
    IsSafe -- Non --> NextRow
    NextRow --> LoopRow
    LoopRow -- Fin boucle --> NotFound[Retourner false]
    Found --> End([Fin])
    NotFound --> End
```

## Pseudo-code

```text
fonction estSûr(ligne, col, plateau)
    vérifier ligne à gauche
    vérifier diagonale haute à gauche
    vérifier diagonale basse à gauche
    retourner vrai si aucun conflit
fin fonction

fonction resoudreNReines(col, plateau)
    si col == N alors retourner vrai
    
    pour chaque ligne i de 0 à N-1
        si estSûr(i, col, plateau) alors
            plateau[i][col] ← 1
            si resoudreNReines(col + 1, plateau) alors
                retourner vrai
            fin si
            plateau[i][col] ← 0 // Backtrack
        fin si
    fin pour
    
    retourner faux
fin fonction
```

1. On commence par la première colonne.
2. Pour chaque placement, on vérifie s'il est "sûr" (pas d'attaque possible).
3. On passe à la colonne suivante et on répète l'opération.
4. Si aucun placement n'est possible dans une colonne, on revient à la colonne précédente (backtrack) pour déplacer la reine précédente.
5. On continue jusqu'à ce que toutes les reines soient placées ou que toutes les possibilités soient explorées.

## Complexité

- **Temporelle :** O(N!) - Dans le pire des cas, on explore un grand nombre de combinaisons.
- **Spatiale :** O(N²) - Pour stocker l'échiquier.
