# Tri Fusion (Merge Sort)

## Description

Le tri fusion est un algorithme de tri basé sur le paradigme "Diviser pour Régner" (Divide and Conquer). Il divise le tableau en deux moitiés, se rappelle lui-même pour les deux moitiés, puis fusionne les deux moitiés triées.

## Fonctionnement

1. **Diviser :** Trouver le milieu du tableau et le diviser en deux sous-tableaux.
2. **Régner :** Trier récursivement les deux sous-tableaux en utilisant le tri fusion.
3. **Fusionner :** Combiner les deux sous-tableaux triés pour former un seul tableau trié.

## Complexité

- **Temporelle :** O(n log n) dans tous les cas.
- **Spatiale :** O(n) car il nécessite un espace supplémentaire pour les tableaux temporaires lors de la fusion.
