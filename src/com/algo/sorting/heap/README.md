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

1. Construire un tas maximum (Max Heap) à partir des données d'entrée.
2. À ce stade, le plus grand élément est stocké à la racine du tas. On le remplace par le dernier élément du tas, puis on réduit la taille du tas de 1. Enfin, on "entasse" (heapify) la racine du tas.
3. Répéter l'étape 2 tant que la taille du tas est supérieure à 1.

## Complexité

- **Temporelle :** O(n log n) dans tous les cas.
- **Spatiale :** O(1) - tri sur place.
