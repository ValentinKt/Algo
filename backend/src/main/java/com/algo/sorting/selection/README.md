# Tri par Sélection (Selection Sort)

Ce module implémente l'algorithme de **Tri par Sélection**.

## Description
Le tri par sélection est un algorithme de tri par comparaison simple. Il divise le tableau en deux parties : une partie triée (à gauche) et une partie non triée (à droite). À chaque étape, il recherche l'élément minimum dans la partie non triée et l'échange avec le premier élément de cette partie, l'ajoutant ainsi à la partie triée.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Parcourir de i = 0 à n-2]
    B --> C[Initialiser min_idx = i]
    C --> D[Parcourir de j = i+1 à n-1]
    D --> E{T[j] < T[min_idx] ?}
    E -- Oui --> F[min_idx = j]
    F --> G[Continuer boucle j]
    E -- Non --> G
    G --> H{Fin boucle j ?}
    H -- Non --> D
    H -- Oui --> I[Échanger T[i] et T[min_idx]]
    I --> J{Fin boucle i ?}
    J -- Non --> B
    J -- Oui --> K[Fin]
```

## Pseudo-code
```text
FONCTION triParSelection(tableau T):
    n = longueur(T)
    POUR i de 0 à n - 2:
        indexMin = i
        POUR j de i + 1 à n - 1:
            SI T[j] < T[indexMin]:
                indexMin = j
        
        SI indexMin != i:
            Echanger T[i] et T[indexMin]
```

## Complexité
- **Temporelle** : $O(n^2)$ dans tous les cas (pire, moyen, meilleur), car les deux boucles imbriquées s'exécutent toujours.
- **Spatiale** : $O(1)$ (tri sur place).
