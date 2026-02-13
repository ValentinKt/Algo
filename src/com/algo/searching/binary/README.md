# Recherche Binaire (Binary Search)

## Description

La recherche binaire est un algorithme de recherche efficace pour trouver un élément dans une liste triée. Elle fonctionne en divisant répétitivement de moitié l'intervalle de recherche.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> Range[Intervalle = [0, N-1]]
    Range --> Loop{Intervalle vide?}
    Loop -- Non --> Mid[Calculer milieu mid]
    Mid --> Compare{array[mid] == Cible?}
    Compare -- Oui --> Found[Retourner mid]
    Compare -- Non --> Greater{array[mid] < Cible?}
    Greater -- Oui --> Upper[Intervalle = [mid+1, High]]
    Greater -- Non --> Lower[Intervalle = [Low, mid-1]]
    Upper --> Loop
    Lower --> Loop
    Loop -- Oui --> NotFound[Retourner -1]
    Found --> End([Fin])
    NotFound --> End
```

## Pseudo-code

```text
fonction rechercheBinaire(Tableau T, cible)
    bas ← 0
    haut ← taille de T - 1
    
    tant que bas <= haut
        milieu ← bas + (haut - bas) / 2
        si T[milieu] == cible alors
            retourner milieu
        sinon si T[milieu] < cible alors
            bas ← milieu + 1
        sinon
            haut ← milieu - 1
        fin si
    fin tant que
    retourner -1
fin fonction
```

1. Commencer par l'intervalle couvrant toute la liste triée.
2. Si la valeur de l'élément à chercher est inférieure à l'élément au milieu de l'intervalle, restreindre l'intervalle à la moitié inférieure.
3. Sinon, si la valeur est supérieure, restreindre l'intervalle à la moitié supérieure.
4. Répéter jusqu'à ce que la valeur soit trouvée ou que l'intervalle soit vide.

## Complexité

- **Temporelle :** O(log n)
- **Spatiale :** O(1) pour l'implémentation itérative.
