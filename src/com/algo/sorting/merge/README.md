# Tri Fusion (Merge Sort)

## Description

Le tri fusion est un algorithme de tri basé sur le paradigme "Diviser pour Régner" (Divide and Conquer). Il divise le tableau en deux moitiés, se rappelle lui-même pour les deux moitiés, puis fusionne les deux moitiés triées.

## Fonctionnement

```mermaid
graph TD
    Start([Début MergeSort]) --> Split{Peut être divisé?}
    Split -- Non --> Return[Retourner]
    Split -- Oui --> Mid[Trouver le milieu]
    Mid --> Left[MergeSort Moitié Gauche]
    Mid --> Right[MergeSort Moitié Droite]
    Left --> Merge[Fusionner les deux moitiés triées]
    Right --> Merge
    Merge --> End([Fin])
```

## Pseudo-code

```text
procédure fusionner(Tableau T, g, m, d)
    n1 ← m - g + 1
    n2 ← d - m
    créer Tableaux G[n1], D[n2]
    copier T[g..m] dans G et T[m+1..d] dans D
    
    i ← 0, j ← 0, k ← g
    tant que i < n1 et j < n2
        si G[i] <= D[j] alors
            T[k] ← G[i], i ← i + 1
        sinon
            T[k] ← D[j], j ← j + 1
        fin si
        k ← k + 1
    fin tant que
    copier reste de G et D dans T
fin procédure

procédure triFusion(Tableau T, g, d)
    si g < d alors
        m ← g + (d - g) / 2
        triFusion(T, g, m)
        triFusion(T, m + 1, d)
        fusionner(T, g, m, d)
    fin si
fin procédure
```

1. **Diviser :** Trouver le milieu du tableau et le diviser en deux sous-tableaux.
2. **Régner :** Trier récursivement les deux sous-tableaux en utilisant le tri fusion.
3. **Fusionner :** Combiner les deux sous-tableaux triés pour former un seul tableau trié.

## Complexité

- **Temporelle :** O(n log n) dans tous les cas.
- **Spatiale :** O(n) car il nécessite un espace supplémentaire pour les tableaux temporaires lors de la fusion.
