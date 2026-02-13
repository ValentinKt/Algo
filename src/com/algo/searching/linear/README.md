# Recherche Linéaire (Linear Search)

## Description

La recherche linéaire est la méthode de recherche la plus simple. Elle consiste à parcourir tous les éléments d'une liste un par un jusqu'à trouver l'élément recherché.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> Loop[Boucle i de 0 à N-1]
    Loop --> Compare{array[i] == Cible?}
    Compare -- Oui --> Found[Retourner i]
    Compare -- Non --> NextI[Incrémenter i]
    NextI --> EndLoop{Fin tableau?}
    EndLoop -- Non --> Loop
    EndLoop -- Oui --> NotFound[Retourner -1]
    Found --> End([Fin])
    NotFound --> End
```

## Pseudo-code

```text
fonction rechercheLineaire(Tableau T, cible)
    n ← taille de T
    pour i allant de 0 à n-1
        si T[i] == cible alors
            retourner i
        fin si
    fin pour
    retourner -1
fin fonction
```

1. On commence par le premier élément du tableau.
2. On compare l'élément actuel avec la valeur recherchée.
3. Si les valeurs correspondent, on renvoie l'index actuel.
4. Sinon, on passe à l'élément suivant.
5. Si on arrive à la fin du tableau sans trouver de correspondance, on renvoie -1.

## Complexité

- **Temporelle (Pire cas) :** O(n)
- **Temporelle (Meilleur cas) :** O(1) - l'élément est au début
- **Spatiale :** O(1)
