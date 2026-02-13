# Tri par Comptage (Counting Sort)

Ce module implémente l'algorithme de **Tri par Comptage**.

## Description
Le tri par comptage est un algorithme de tri non comparatif qui fonctionne en comptant le nombre d'occurrences de chaque valeur distincte dans le tableau. Il utilise ces informations pour calculer la position de chaque élément dans le tableau trié. Il est particulièrement efficace lorsque la plage des valeurs (`k`) n'est pas significativement plus grande que le nombre d'éléments (`n`).

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Trouver la valeur maximale K]
    B --> C[Initialiser tableau de comptage de taille K+1 à 0]
    C --> D[Parcourir tableau d'entrée]
    D --> E[Incrémenter comptage pour chaque valeur]
    E --> F{Fin du tableau ?}
    F -- Non --> D
    F -- Oui --> G[Reconstruire le tableau d'entrée]
    G --> H[Parcourir tableau de comptage]
    H --> I[Placer les éléments selon leur fréquence]
    I --> J{Fin du comptage ?}
    J -- Non --> H
    J -- Oui --> K[Fin]
```

## Pseudo-code
```text
FONCTION triParComptage(tableau T):
    n = longueur(T)
    SI n <= 1 RETOURNER

    max = trouverMax(T)
    comptage = tableau de taille max + 1 initialisé à 0

    POUR i de 0 à n-1:
        comptage[T[i]] = comptage[T[i]] + 1

    index = 0
    POUR i de 0 à max:
        TANT QUE comptage[i] > 0:
            T[index] = i
            index = index + 1
            comptage[i] = comptage[i] - 1
```

## Complexité
- **Temporelle** : $O(n + k)$, où $n$ est le nombre d'éléments et $k$ la plage des valeurs (max - min).
- **Spatiale** : $O(k)$ pour le tableau de comptage.
