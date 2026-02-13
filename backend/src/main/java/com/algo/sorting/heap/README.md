# Tri par Tas (Heap Sort)

Ce module implémente l'algorithme de **Tri par Tas**.

## Description
Le tri par tas est un algorithme de tri basé sur la structure de données de tas binaire. Il fonctionne en transformant d'abord le tableau en un tas maximum (Max-Heap), où la racine est le plus grand élément. Ensuite, il extrait successivement le maximum, le place à la fin du tableau, et réduit la taille du tas tout en maintenant la propriété de tas maximum.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Construire un Max-Heap à partir du tableau]
    B --> C[Prendre le dernier index i = n-1]
    C --> D[Échanger racine index 0 avec index i]
    D --> E[Réduire taille du tas de 1]
    E --> F[Appliquer Heapify sur la racine]
    F --> G{i > 0 ?}
    G -- Oui --> H[i = i - 1]
    H --> D
    G -- Non --> I[Fin]
```

## Pseudo-code
```text
FONCTION triParTas(tableau T):
    n = longueur(T)

    // Phase 1: Construction du Max-Heap
    POUR i de n/2 - 1 à 0:
        heapify(T, n, i)

    // Phase 2: Extraction des éléments
    POUR i de n - 1 à 1:
        Echanger T[0] et T[i]
        heapify(T, i, 0)

FONCTION heapify(T, n, i):
    plusGrand = i
    gauche = 2 * i + 1
    droite = 2 * i + 2

    SI gauche < n ET T[gauche] > T[plusGrand]:
        plusGrand = gauche

    SI droite < n ET T[droite] > T[plusGrand]:
        plusGrand = droite

    SI plusGrand != i:
        Echanger T[i] et T[plusGrand]
        heapify(T, n, plusGrand)
```

## Complexité
- **Temporelle** : $O(n \log n)$ dans tous les cas (meilleur, moyen, pire).
- **Spatiale** : $O(1)$ car le tri s'effectue sur place (in-place).
