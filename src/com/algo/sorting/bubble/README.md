# Tri à Bulles (Bubble Sort)

## Description

Le tri à bulles est un algorithme de tri simple qui parcourt plusieurs fois la liste, compare les éléments adjacents et les échange s'ils sont dans le mauvais ordre. Le passage à travers la liste est répété jusqu'à ce qu'aucun échange ne soit nécessaire, ce qui signifie que la liste est triée.

## Fonctionnement

1. On compare le premier et le deuxième élément. S'ils sont mal ordonnés, on les échange.
2. On passe ensuite au deuxième et au troisième élément, et ainsi de suite jusqu'à la fin de la liste.
3. À la fin de la première itération, le plus grand élément se trouve à la dernière position.
4. On recommence le processus pour le reste de la liste (n-1 éléments, puis n-2, etc.).

## Complexité

- **Temporelle (Pire cas) :** O(n²)
- **Temporelle (Meilleur cas) :** O(n) - si la liste est déjà triée
- **Spatiale :** O(1) - tri sur place (in-place)
