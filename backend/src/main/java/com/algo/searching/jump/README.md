# Recherche par Saut (Jump Search)

## Description
La recherche par saut (Jump Search) est un algorithme de recherche pour les tableaux **triés**. Contrairement à la recherche linéaire qui vérifie chaque élément, Jump Search divise le tableau en blocs de taille fixe `m = √n`. L'algorithme saute de bloc en bloc jusqu'à trouver un bloc où l'élément cible pourrait se trouver, puis effectue une recherche linéaire à l'intérieur de ce bloc.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Initialiser Saut = √N, Précédent = 0]
    B --> C{Tableau[Min(Saut, N)-1] < Cible?}
    C -- Oui --> D[Précédent = Saut, Saut += √N]
    D --> E{Précédent >= N?}
    E -- Oui --> F[Non trouvé]
    E -- Non --> C
    C -- Non --> G[Recherche Linéaire de Précédent à Min(Saut, N)]
    G --> H{Cible trouvée?}
    H -- Oui --> I[Retourner Index]
    H -- Non --> F
    I --> J[Fin]
    F --> J
```

## Pseudo-code
```text
procedure rechercheParSaut(tableau, cible)
    n = longueur(tableau)
    saut = racine_carree(n)
    precedent = 0
    
    tant que tableau[min(saut, n) - 1] < cible
        precedent = saut
        saut = saut + racine_carree(n)
        si precedent >= n
            retourner -1
            
    tant que tableau[precedent] < cible
        precedent = precedent + 1
        si precedent == min(saut, n)
            retourner -1
            
    si tableau[precedent] == cible
        retourner precedent
        
    retourner -1
fin procedure
```

## Complexité
- **Temporelle** : `O(√n)` - Plus efficace que la recherche linéaire `O(n)` mais moins que la recherche binaire `O(log n)`.
- **Spatiale** : `O(1)` - Nécessite un nombre constant de variables.
