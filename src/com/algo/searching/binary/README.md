# Recherche Binaire (Binary Search)

## Description

La recherche binaire est un algorithme de recherche efficace pour trouver un élément dans une liste triée. Elle fonctionne en divisant répétitivement de moitié l'intervalle de recherche.

## Fonctionnement

1. Commencer par l'intervalle couvrant toute la liste triée.
2. Si la valeur de l'élément à chercher est inférieure à l'élément au milieu de l'intervalle, restreindre l'intervalle à la moitié inférieure.
3. Sinon, si la valeur est supérieure, restreindre l'intervalle à la moitié supérieure.
4. Répéter jusqu'à ce que la valeur soit trouvée ou que l'intervalle soit vide.

## Complexité

- **Temporelle :** O(log n)
- **Spatiale :** O(1) pour l'implémentation itérative.
