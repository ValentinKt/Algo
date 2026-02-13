# Tri Fusion (Merge Sort)

Ce module implémente l'algorithme de **Tri Fusion**.

## Description
Le tri fusion est un algorithme de tri stable basé sur le paradigme "diviser pour régner". Il divise récursivement le tableau en deux moitiés jusqu'à ce que chaque sous-tableau ne contienne qu'un seul élément. Ensuite, il fusionne ces sous-tableaux de manière ordonnée pour reconstruire le tableau trié final.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Est-ce que début < fin ?]
    B -- Non --> C[Retourner]
    B -- Oui --> D[Calculer milieu = début + fin / 2]
    D --> E[Appel récursif : triFusion gauche]
    E --> F[Appel récursif : triFusion droite]
    F --> G[Fusionner les deux moitiés triées]
    G --> H[Fin]
```

## Pseudo-code
```text
FONCTION triFusion(T, debut, fin):
    SI debut < fin:
        milieu = (debut + fin) / 2
        triFusion(T, debut, milieu)
        triFusion(T, milieu + 1, fin)
        fusionner(T, debut, milieu, fin)

FONCTION fusionner(T, debut, milieu, fin):
    n1 = milieu - debut + 1
    n2 = fin - milieu
    
    Créer tableaux G[n1] et D[n2]
    Copier segments de T vers G et D
    
    i = 0, j = 0, k = debut
    TANT QUE i < n1 ET j < n2:
        SI G[i] <= D[j]:
            T[k] = G[i]
            i = i + 1
        SINON:
            T[k] = D[j]
            j = j + 1
        k = k + 1
    
    Copier éléments restants de G ou D vers T
```

## Complexité
- **Temporelle** : $O(n \log n)$ dans tous les cas (pire, moyen, meilleur).
- **Spatiale** : $O(n)$ car il nécessite un espace supplémentaire pour les tableaux temporaires lors de la fusion.
