# Coloration de Graphe (Graph Coloring)

Ce module implémente l'algorithme de coloration de graphe en utilisant le **backtracking**.

## Description
L'algorithme de coloration de graphe consiste à attribuer une couleur à chaque sommet d'un graphe de telle sorte que deux sommets adjacents n'aient pas la même couleur, en utilisant un nombre maximum de `m` couleurs. C'est un problème NP-complet classique utilisé dans la planification, l'allocation de registres et la coloration de cartes.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Initialiser les couleurs à 0]
    B --> C{Tous les sommets colorés ?}
    C -- Oui --> D[Retourner Succès]
    C -- Non --> E[Prendre le sommet suivant v]
    E --> F[Essayer couleur c de 1 à m]
    F --> G{Couleur c est-elle valide pour v ?}
    G -- Oui --> H[Assigner couleur c à v]
    H --> I[Appel récursif pour v+1]
    I -- Succès --> D
    I -- Échec --> J[Réinitialiser couleur de v - Backtrack]
    J --> K{Toutes couleurs essayées ?}
    G -- Non --> K
    K -- Non --> F
    K -- Oui --> L[Retourner Échec]
```

## Pseudo-code
```text
FONCTION colorerGraphe(sommet v):
    SI v == nombreSommets:
        RETOURNER VRAI

    POUR chaque couleur c de 1 à m:
        SI estValide(v, c):
            couleurs[v] = c
            SI colorerGraphe(v + 1) == VRAI:
                RETOURNER VRAI
            couleurs[v] = 0 // Backtrack

    RETOURNER FAUX

FONCTION estValide(v, c):
    POUR chaque voisin i de v:
        SI matriceAdjacence[v][i] == 1 ET couleurs[i] == c:
            RETOURNER FAUX
    RETOURNER VRAI
```

## Complexité
- **Temporelle** : $O(m^V)$, où $V$ est le nombre de sommets et $m$ le nombre de couleurs.
- **Spatiale** : $O(V)$ pour stocker le tableau des couleurs et la pile d'appels récursifs.
