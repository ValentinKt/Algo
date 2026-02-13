# Tri par Insertion (Insertion Sort)

## Description

Le tri par insertion est un algorithme de tri simple qui construit le tableau trié final un élément à la fois. Il est beaucoup moins efficace sur de grandes listes que des algorithmes plus avancés comme le tri rapide ou le tri fusion.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> Loop[Boucle i de 1 à N-1]
    Loop --> Current[Clé = array[i]]
    Current --> LoopJ[Boucle j de i-1 à 0]
    LoopJ --> Compare{array[j] > Clé?}
    Compare -- Oui --> Shift[Décaler array[j] vers j+1]
    Shift --> NextJ[Décrémenter j]
    NextJ --> LoopJ
    Compare -- Non --> Insert[Placer Clé à j+1]
    Insert --> NextI[Incrémenter i]
    NextI --> Loop
    NextI --> End([Fin])
```

## Pseudo-code

```text
procédure triInsertion(Tableau T)
    n ← taille de T
    pour i allant de 1 à n-1
        clé ← T[i]
        j ← i - 1
        tant que j >= 0 et T[j] > clé
            T[j+1] ← T[j]
            j ← j - 1
        fin tant que
        T[j+1] ← clé
    fin pour
fin procédure
```

1. On commence à partir du deuxième élément (l'index 1).
2. On compare cet élément avec celui qui le précède.
3. Si l'élément est plus petit, on le déplace vers la gauche jusqu'à ce qu'il soit à sa place correcte parmi les éléments déjà triés.
4. On répète l'opération pour tous les éléments du tableau.

## Complexité

- **Temporelle (Pire cas) :** O(n²)
- **Temporelle (Meilleur cas) :** O(n) - quand le tableau est déjà trié
- **Spatiale :** O(1) - tri sur place
