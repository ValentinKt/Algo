# Tri par Tas (Heap Sort)

## Description

Le tri par tas est un algorithme de tri basé sur la structure de données du tas binaire (Binary Heap). Il est similaire au tri par sélection où nous trouvons d'abord l'élément maximum et le plaçons à la fin. Nous répétons le même processus pour les éléments restants.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> BuildHeap[Construire Max-Heap]
    BuildHeap --> Loop[Boucle i de N-1 à 1]
    Loop --> Swap[Échanger racine et array[i]]
    Swap --> Heapify[Heapify racine sur taille i]
    Heapify --> NextI[Continuer i]
    NextI --> Loop
    NextI --> End([Fin])
```

## Pseudo-code

```text
procédure entasser(Tableau T, n, i)
    max ← i
    g ← 2*i + 1
    d ← 2*i + 2
    si g < n et T[g] > T[max] alors max ← g
    si d < n et T[d] > T[max] alors max ← d
    si max ≠ i alors
        échanger T[i] et T[max]
        entasser(T, n, max)
    fin si
fin procédure

procédure triTas(Tableau T)
    n ← taille de T
    pour i allant de n/2 - 1 à 0
        entasser(T, n, i)
    fin pour
    pour i allant de n-1 à 1
        échanger T[0] et T[i]
        entasser(T, i, 0)
    fin pour
fin procédure
```

1. Construire un tas maximum (Max Heap) à partir des données d'entrée.
2. À ce stade, le plus grand élément est stocké à la racine du tas. On le remplace par le dernier élément du tas, puis on réduit la taille du tas de 1. Enfin, on "entasse" (heapify) la racine du tas.
3. Répéter l'étape 2 tant que la taille du tas est supérieure à 1.

## Complexité

- **Temporelle :** O(n log n) dans tous les cas.
- **Spatiale :** O(1) - tri sur place.
