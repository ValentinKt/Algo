# Tri à Bulles (Bubble Sort)

## Description
Le tri à bulles est un algorithme de tri simple qui fonctionne en parcourant plusieurs fois la liste à trier. Pour chaque passage, il compare les éléments adjacents et les échange s'ils sont dans le mauvais ordre. Les plus grands éléments "remontent" ainsi progressivement vers la fin de la liste, comme des bulles d'air vers la surface.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Passage = 0]
    B --> C{Passage < N-1?}
    C -- Non --> D[Fin]
    C -- Oui --> E[Index = 0, Permutation = Faux]
    E --> F{Index < N-Passage-1?}
    F -- Oui --> G{Tableau[Index] > Tableau[Index+1]?}
    G -- Oui --> H[Échanger les éléments, Permutation = Vrai]
    H --> I[Index = Index + 1]
    G -- Non --> I
    I --> F
    F -- Non --> J{Permutation == Faux?}
    J -- Oui --> D
    J -- Non --> K[Passage = Passage + 1]
    K --> C
```

## Pseudo-code
```text
procedure triABulles(tableau)
    n = longueur(tableau)
    pour i de 0 à n-2
        permutation = faux
        pour j de 0 à n-i-2
            si tableau[j] > tableau[j+1]
                échanger tableau[j] et tableau[j+1]
                permutation = vrai
        si permutation == faux
            quitter la boucle // Le tableau est déjà trié
fin procedure
```

## Complexité
- **Temporelle** :
    - Pire cas / Moyen : `O(n²)`
    - Meilleur cas (déjà trié) : `O(n)`
- **Spatiale** : `O(1)` - Tri sur place (in-place).
