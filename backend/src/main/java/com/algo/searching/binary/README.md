# Recherche Binaire (Binary Search)

## Description
La recherche binaire est un algorithme de recherche efficace qui trouve la position d'une valeur cible dans un tableau **trié**. Elle fonctionne en divisant répétitivement l'intervalle de recherche par deux. Si la valeur de l'élément au milieu de l'intervalle est inférieure à la cible, l'intervalle est réduit à sa moitié supérieure. Sinon, il est réduit à sa moitié inférieure.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Initialiser Gauche = 0, Droite = N-1]
    B --> C{Gauche <= Droite?}
    C -- Non --> D[Cible non trouvée]
    C -- Oui --> E[Milieu = Gauche + Droite-Gauche / 2]
    E --> F{Tableau[Milieu] == Cible?}
    F -- Oui --> G[Retourner Milieu]
    F -- Non --> H{Tableau[Milieu] < Cible?}
    H -- Oui --> I[Gauche = Milieu + 1]
    H -- Non --> J[Droite = Milieu - 1]
    I --> C
    J --> C
    D --> K[Fin]
    G --> K
```

## Pseudo-code
```text
procedure rechercheBinaire(tableau, cible)
    gauche = 0
    droite = longueur(tableau) - 1
    
    tant que gauche <= droite
        milieu = gauche + (droite - gauche) / 2
        si tableau[milieu] == cible
            retourner milieu
        sinon si tableau[milieu] < cible
            gauche = milieu + 1
        sinon
            droite = milieu - 1
    
    retourner -1 // Non trouvé
fin procedure
```

## Complexité
- **Temporelle** : `O(log n)` - La taille de l'intervalle est divisée par deux à chaque étape.
- **Spatiale** : `O(1)` - Seules quelques variables d'index sont nécessaires.
