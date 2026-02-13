# Tri par Comptage (Counting Sort)

## Description

Le tri par comptage est un algorithme de tri non basé sur des comparaisons. Il fonctionne en comptant le nombre d'occurrences de chaque valeur distincte dans le tableau d'entrée, puis en utilisant ces comptes pour déterminer la position de chaque élément dans le tableau de sortie.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> FindMax[Trouver Max]
    FindMax --> InitCount[Initialiser tableau Count]
    InitCount --> FillCount[Remplir Count avec fréquences]
    FillCount --> Cumulative[Calculer sommes cumulées]
    Cumulative --> Place[Placer éléments dans Sortie]
    Place --> End([Fin])
```

1. Trouver la valeur maximale dans le tableau.
2. Créer un tableau de comptage de taille `max + 1` et l'initialiser à zéro.
3. Parcourir le tableau d'entrée et incrémenter le compteur pour chaque valeur.
4. Modifier le tableau de comptage pour que chaque index contienne la somme cumulative des comptes précédents. Cela donne la position finale de chaque élément.
5. Parcourir le tableau d'entrée à l'envers et placer chaque élément dans le tableau de sortie à sa position calculée, puis décrémenter le compteur correspondant.

## Complexité

- **Temporelle :** O(n + k), où `n` est le nombre d'éléments et `k` est la plage des valeurs d'entrée.
- **Spatiale :** O(n + k).
