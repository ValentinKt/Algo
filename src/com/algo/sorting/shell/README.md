# Tri Shell (Shell Sort)

## Description

Le tri Shell est une généralisation du tri par insertion. Il permet d'échanger des éléments très éloignés pour réduire rapidement le désordre avant d'appliquer un tri par insertion classique.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> InitGap[Initialiser Gap = N/2]
    InitGap --> LoopGap[Boucle tant que Gap > 0]
    LoopGap --> LoopI[Boucle i de Gap à N-1]
    LoopI --> Insert[Tri par insertion avec écart Gap]
    Insert --> NextI[Continuer i]
    NextI --> EndLoopI{Fin boucle i?}
    EndLoopI -- Non --> LoopI
    EndLoopI -- Oui --> ReduceGap[Gap /= 2]
    ReduceGap --> LoopGap
    LoopGap -- Fin --> End([Fin])
```

## Pseudo-code

```text
procédure triShell(Tableau T)
    n ← taille de T
    pour gap allant de n/2 à 1 par divisions successives par 2
        pour i allant de gap à n-1
            temp ← T[i]
            j ← i
            tant que j >= gap et T[j - gap] > temp
                T[j] ← T[j - gap]
                j ← j - gap
            fin tant que
            T[j] ← temp
        fin pour
    fin pour
fin procédure
```

1. On choisit une séquence d'écarts (gaps), par exemple en commençant par `n/2` et en divisant par 2 à chaque étape.
2. Pour chaque écart, on effectue un tri par insertion sur les éléments séparés par cet écart.
3. L'écart diminue jusqu'à atteindre 1, ce qui correspond à un tri par insertion final sur un tableau presque trié.

## Complexité

- **Temporelle :** Dépend de la séquence d'écarts choisie. Généralement O(n log² n) ou O(n^1.5).
- **Spatiale :** O(1)
