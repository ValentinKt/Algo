# Tri par Insertion (Insertion Sort)

## Description

Le tri par insertion est un algorithme de tri simple qui construit le tableau trié final un élément à la fois. Il est beaucoup moins efficace sur de grandes listes que des algorithmes plus avancés comme le tri rapide ou le tri fusion.

## Fonctionnement

1. On commence à partir du deuxième élément (l'index 1).
2. On compare cet élément avec celui qui le précède.
3. Si l'élément est plus petit, on le déplace vers la gauche jusqu'à ce qu'il soit à sa place correcte parmi les éléments déjà triés.
4. On répète l'opération pour tous les éléments du tableau.

## Complexité

- **Temporelle (Pire cas) :** O(n²)
- **Temporelle (Meilleur cas) :** O(n) - quand le tableau est déjà trié
- **Spatiale :** O(1) - tri sur place
