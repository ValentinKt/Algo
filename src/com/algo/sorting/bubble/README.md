# Tri à Bulles (Bubble Sort)

## Description

Le tri à bulles est un algorithme de tri simple qui parcourt plusieurs fois la liste, compare les éléments adjacents et les échange s'ils sont dans le mauvais ordre. Le passage à travers la liste est répété jusqu'à ce qu'aucun échange ne soit nécessaire, ce qui signifie que la liste est triée.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> CheckSize{N < 2?}
    CheckSize -- Oui --> End
    CheckSize -- Non --> Loop1[Boucle i de 0 à N-2]
    Loop1 --> Loop2[Boucle j de 0 à N-i-2]
    Loop2 --> Compare{array[j] > array[j+1]?}
    Compare -- Oui --> Swap[Échanger array[j] et array[j+1]]
    Swap --> NextJ
    Compare -- Non --> NextJ[Continuer j]
    NextJ --> EndLoop2{Fin boucle j?}
    EndLoop2 -- Non --> Loop2
    EndLoop2 -- Oui --> EndLoop1{Fin boucle i?}
    EndLoop1 -- Non --> Loop1
    EndLoop1 -- Oui --> End([Fin])
```

## Pseudo-code

```text
procédure triBulle(Tableau T)
    n ← taille de T
    si n < 2 alors retourner
    pour i allant de 0 à n-2
        pour j allant de 0 à n-i-2
            si T[j] > T[j+1] alors
                échanger T[j] et T[j+1]
            fin si
        fin pour
    fin pour
fin procédure
```

1. On compare le premier et le deuxième élément. S'ils sont mal ordonnés, on les échange.
2. On passe ensuite au deuxième et au troisième élément, et ainsi de suite jusqu'à la fin de la liste.
3. À la fin de la première itération, le plus grand élément se trouve à la dernière position.
4. On recommence le processus pour le reste de la liste (n-1 éléments, puis n-2, etc.).

## Complexité

- **Temporelle (Pire cas) :** O(n²)
- **Temporelle (Meilleur cas) :** O(n) - si la liste est déjà triée
- **Spatiale :** O(1) - tri sur place (in-place)
