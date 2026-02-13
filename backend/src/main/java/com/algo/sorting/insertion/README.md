# Tri par Insertion (Insertion Sort)

Ce module implémente l'algorithme de **Tri par Insertion**.

## Description
Le tri par insertion est un algorithme de tri simple qui construit le tableau final un élément à la fois. À chaque étape, il prend un élément du tableau non trié et l'insère à sa position correcte parmi les éléments déjà triés. C'est une méthode similaire à la façon dont on trie des cartes à jouer dans ses mains.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Prendre l'élément index i = 1]
    B --> C[Stocker valeur T[i] dans 'clé']
    C --> D[Prendre j = i - 1]
    D --> E{j >= 0 ET T[j] > clé ?}
    E -- Oui --> F[Décaler T[j] vers T[j+1]]
    F --> G[j = j - 1]
    G --> E
    E -- Non --> H[Placer 'clé' à T[j+1]]
    H --> I{i < n-1 ?}
    I -- Oui --> J[i = i + 1]
    J --> C
    I -- Non --> K[Fin]
```

## Pseudo-code
```text
FONCTION triParInsertion(tableau T):
    n = longueur(T)
    POUR i de 1 à n - 1:
        clé = T[i]
        j = i - 1
        
        TANT QUE j >= 0 ET T[j] > clé:
            T[j + 1] = T[j]
            j = j - 1
            
        T[j + 1] = clé
```

## Complexité
- **Temporelle** :
    - Pire cas : $O(n^2)$ (tableau trié à l'envers).
    - Meilleur cas : $O(n)$ (tableau déjà trié).
    - Moyen : $O(n^2)$.
- **Spatiale** : $O(1)$ (tri sur place).
