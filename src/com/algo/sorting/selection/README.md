# Tri par Sélection (Selection Sort)

## Description

Le tri par sélection est un algorithme de tri par comparaison. Il est simple mais généralement inefficace sur de grands ensembles de données.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> LoopI[Boucle i de 0 à N-2]
    LoopI --> Min[minIdx = i]
    Min --> LoopJ[Boucle j de i+1 à N-1]
    LoopJ --> Compare{array[j] < array[minIdx]?}
    Compare -- Oui --> UpdateMin[minIdx = j]
    UpdateMin --> NextJ
    Compare -- Non --> NextJ[Continuer j]
    NextJ --> EndLoopJ{Fin boucle j?}
    EndLoopJ -- Non --> LoopJ
    EndLoopJ -- Oui --> Swap[Échanger array[minIdx] et array[i]]
    Swap --> NextI[Continuer i]
    NextI --> EndLoopI{Fin boucle i?}
    EndLoopI -- Non --> LoopI
    EndLoopI -- Oui --> End([Fin])
```

## Pseudo-code

```text
procédure triSelection(Tableau T)
    n ← taille de T
    pour i allant de 0 à n-2
        minIdx ← i
        pour j allant de i+1 à n-1
            si T[j] < T[minIdx] alors
                minIdx ← j
            fin si
        fin pour
        échanger T[minIdx] et T[i]
    fin pour
fin procédure
```

1. On divise le tableau en deux parties : la partie triée (vide au début) et la partie non triée (tout le tableau).
2. On cherche le plus petit élément dans la partie non triée.
3. On l'échange avec le premier élément de la partie non triée.
4. On déplace la frontière entre les deux parties d'un élément vers la droite.
5. On répète jusqu'à ce que tout le tableau soit trié.

## Complexité

- **Temporelle (Tous les cas) :** O(n²)
- **Spatiale :** O(1) - tri sur place
