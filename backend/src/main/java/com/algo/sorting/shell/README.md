# Tri Shell (Shell Sort)

Ce module implémente l'algorithme de **Tri Shell**.

## Description
Le tri Shell est une généralisation du tri par insertion qui permet d'échanger des éléments très éloignés les uns des autres. L'idée est de trier le tableau en plusieurs passes, en utilisant un "écart" (gap) qui diminue à chaque étape. En triant d'abord des éléments distants, on déplace les éléments vers leur position finale plus rapidement qu'avec un tri par insertion classique.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Initialiser gap = n/2]
    B --> C{gap > 0 ?}
    C -- Non --> D[Fin]
    C -- Oui --> E[Parcourir de i = gap à n-1]
    E --> F[Stocker clé = T[i]]
    F --> G[Initialiser j = i]
    G --> H{j >= gap ET T[j-gap] > clé ?}
    H -- Oui --> I[T[j] = T[j-gap]]
    I --> J[j = j - gap]
    J --> H
    H -- Non --> K[T[j] = clé]
    K --> L{Fin boucle i ?}
    L -- Non --> E
    L -- Oui --> M[gap = gap / 2]
    M --> C
```

## Pseudo-code
```text
FONCTION triShell(tableau T):
    n = longueur(T)
    gap = n / 2
    
    TANT QUE gap > 0:
        POUR i de gap à n - 1:
            clé = T[i]
            j = i
            
            TANT QUE j >= gap ET T[j - gap] > clé:
                T[j] = T[j - gap]
                j = j - gap
                
            T[j] = clé
        gap = gap / 2
```

## Complexité
- **Temporelle** : 
    - Pire cas : $O(n^2)$ (pour la séquence de Shell $n/2, n/4, \dots$).
    - Meilleur cas : $O(n \log n)$.
    - Moyen : Dépend de la séquence d'écarts choisie (souvent environ $O(n^{1.5})$).
- **Spatiale** : $O(1)$ (tri sur place).
