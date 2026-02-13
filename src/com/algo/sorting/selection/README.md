# Tri par Sélection (Selection Sort)

## Description

Le tri par sélection est un algorithme de tri par comparaison. Il est simple mais généralement inefficace sur de grands ensembles de données.

## Fonctionnement

1. On divise le tableau en deux parties : la partie triée (vide au début) et la partie non triée (tout le tableau).
2. On cherche le plus petit élément dans la partie non triée.
3. On l'échange avec le premier élément de la partie non triée.
4. On déplace la frontière entre les deux parties d'un élément vers la droite.
5. On répète jusqu'à ce que tout le tableau soit trié.

## Complexité

- **Temporelle (Tous les cas) :** O(n²)
- **Spatiale :** O(1) - tri sur place
