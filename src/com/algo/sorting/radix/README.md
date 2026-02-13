# Tri Radix (Radix Sort)

## Description

Le tri Radix est un algorithme de tri non basé sur des comparaisons qui trie les nombres en traitant les chiffres individuels. Les nombres sont triés chiffre par chiffre, en commençant par le chiffre le moins significatif (LSD) jusqu'au plus significatif (MSD).

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> FindMax[Trouver Max]
    FindMax --> Loop[Boucle sur chaque chiffre exp]
    Loop --> CountingSort[Appliquer CountingSort sur exp]
    CountingSort --> NextExp[exp *= 10]
    NextExp --> EndLoop{Plus de chiffres?}
    EndLoop -- Non --> Loop
    EndLoop -- Oui --> End([Fin])
```

## Pseudo-code

```text
procédure triRadix(Tableau T)
    max ← trouverMax(T)
    pour exp allant de 1, 10, 100... tant que max/exp > 0
        triComptageParChiffre(T, exp)
    fin pour
fin procédure
```

1. Trouver le nombre maximum pour connaître le nombre de chiffres.
2. Pour chaque position de chiffre (unités, dizaines, centaines, etc.) :
   - Effectuer un tri stable (généralement le tri par comptage) sur les éléments en fonction de ce chiffre.
3. Après avoir trié sur le chiffre le plus significatif, le tableau est entièrement trié.

## Complexité

- **Temporelle :** O(d * (n + b)), où `d` est le nombre de chiffres, `n` est le nombre d'éléments, et `b` est la base (ex: 10).
- **Spatiale :** O(n + b).
