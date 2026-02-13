# Tri par Base (Radix Sort)

Ce module implémente l'algorithme de **Tri par Base**.

## Description
Le tri par base est un algorithme de tri non comparatif. Il trie les nombres en traitant chaque chiffre individuellement, en commençant généralement par le chiffre le moins significatif (unités) jusqu'au plus significatif (dizaines, centaines, etc.). Pour chaque position de chiffre, il utilise un algorithme de tri stable (généralement le tri par comptage) pour réorganiser les éléments.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Trouver la valeur maximale Max]
    B --> C[Initialiser exposant exp = 1]
    C --> D{Max / exp > 0 ?}
    D -- Oui --> E[Appliquer Tri par Comptage stable selon le chiffre à l'exposant exp]
    E --> F[exp = exp * 10]
    F --> D
    D -- Non --> G[Fin]
```

## Pseudo-code
```text
FONCTION triParBase(T):
    max = trouverMax(T)
    exp = 1
    
    TANT QUE max / exp > 0:
        triParComptageStable(T, exp)
        exp = exp * 10

FONCTION triParComptageStable(T, exp):
    n = longueur(T)
    sortie = tableau de taille n
    comptage = tableau de taille 10 initialisé à 0
    
    // Compter les occurrences des chiffres
    POUR i de 0 à n-1:
        chiffre = (T[i] / exp) % 10
        comptage[chiffre] = comptage[chiffre] + 1
        
    // Cumuler les positions
    POUR i de 1 à 9:
        comptage[i] = comptage[i] + comptage[i-1]
        
    // Construire le tableau de sortie (en partant de la fin pour la stabilité)
    POUR i de n-1 à 0:
        chiffre = (T[i] / exp) % 10
        sortie[comptage[chiffre] - 1] = T[i]
        comptage[chiffre] = comptage[chiffre] - 1
        
    Copier sortie vers T
```

## Complexité
- **Temporelle** : $O(d \cdot (n + k))$, où $d$ est le nombre de chiffres du maximum, $n$ le nombre d'éléments et $k$ la base (généralement 10).
- **Spatiale** : $O(n + k)$ pour le tableau de sortie et le tableau de comptage.
