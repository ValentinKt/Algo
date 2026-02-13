# Tri Shell (Shell Sort)

## Description

Le tri Shell est une généralisation du tri par insertion. Il permet d'échanger des éléments très éloignés pour réduire rapidement le désordre avant d'appliquer un tri par insertion classique.

## Fonctionnement

1. On choisit une séquence d'écarts (gaps), par exemple en commençant par `n/2` et en divisant par 2 à chaque étape.
2. Pour chaque écart, on effectue un tri par insertion sur les éléments séparés par cet écart.
3. L'écart diminue jusqu'à atteindre 1, ce qui correspond à un tri par insertion final sur un tableau presque trié.

## Complexité

- **Temporelle :** Dépend de la séquence d'écarts choisie. Généralement O(n log² n) ou O(n^1.5).
- **Spatiale :** O(1)
