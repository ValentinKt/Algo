# Tri Rapide (Quick Sort)

## Description

Le tri rapide est un algorithme de tri très efficace basé sur le paradigme "Diviser pour Régner". Il choisit un élément comme "pivot" et partitionne le tableau autour du pivot choisi.

## Fonctionnement

```mermaid
graph TD
    Start([Début QuickSort]) --> Base{Taille <= 1?}
    Base -- Oui --> Return[Retourner]
    Base -- Non --> Pivot[Choisir un Pivot]
    Pivot --> Partition[Partitionner le tableau]
    Partition --> Left[Appeler QuickSort sur Gauche]
    Partition --> Right[Appeler QuickSort sur Droite]
    Left --> Join([Fin])
    Right --> Join
```

1. **Pivot :** Choisir un élément du tableau (souvent le dernier).
2. **Partitionnement :** Réorganiser le tableau de sorte que tous les éléments avec des valeurs inférieures au pivot soient placés avant le pivot, et tous les éléments avec des valeurs supérieures soient placés après.
3. **Récursion :** Appliquer récursivement les étapes ci-dessus aux sous-tableaux de gauche et de droite.

## Complexité

- **Temporelle (Pire cas) :** O(n²) (quand le pivot est toujours le plus petit ou le plus grand élément)
- **Temporelle (Moyenne/Meilleur cas) :** O(n log n)
- **Spatiale :** O(log n) en raison de la pile de récursion.
