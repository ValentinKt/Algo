# Recherche par Saut (Jump Search)

## Description

La recherche par saut est un algorithme de recherche pour les tableaux triés. Elle vérifie moins d'éléments que la recherche linéaire en sautant des étapes fixes.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> Init[Taille saut m = √N]
    Init --> Jump[Sauter au bloc suivant]
    Jump --> Check{array[m] >= Cible?}
    Check -- Non --> Jump
    Check -- Oui --> Linear[Recherche linéaire dans le bloc]
    Linear --> Found{Trouvé?}
    Found -- Oui --> ReturnIdx[Retourner index]
    Found -- Non --> ReturnNull[Retourner -1]
    ReturnIdx --> End([Fin])
    ReturnNull --> End
```

## Pseudo-code

```text
fonction rechercheSaut(Tableau T, cible)
    n ← taille de T
    m ← √n
    précédent ← 0
    
    tant que T[min(m, n)-1] < cible
        précédent ← m
        m ← m + √n
        si précédent >= n alors retourner -1
    fin tant que
    
    tant que T[précédent] < cible
        précédent ← précédent + 1
        si précédent == min(m, n) alors retourner -1
    fin tant que
    
    si T[précédent] == cible alors retourner précédent
    retourner -1
fin fonction
```

1. On détermine une taille de saut `m` (généralement `√n`).
2. On saute de `m` en `m` jusqu'à trouver un bloc où l'élément final est supérieur ou égal à la valeur recherchée.
3. On effectue ensuite une recherche linéaire à l'intérieur de ce bloc pour trouver l'élément exact.

## Complexité

- **Temporelle :** O(√n)
- **Spatiale :** O(1)
