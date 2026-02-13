# Recherche Linéaire (Linear Search)

## Description
La recherche linéaire est l'algorithme de recherche le plus simple. Il parcourt séquentiellement chaque élément d'une liste ou d'un tableau et le compare à la valeur cible jusqu'à ce que celle-ci soit trouvée ou que la fin de la liste soit atteinte. Cet algorithme ne nécessite pas que le tableau soit trié.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Initialiser Index = 0]
    B --> C{Index < Longueur?}
    C -- Non --> D[Non trouvé]
    C -- Oui --> E{Tableau[Index] == Cible?}
    E -- Oui --> F[Retourner Index]
    E -- Non --> G[Index = Index + 1]
    G --> C
    D --> H[Fin]
    F --> H
```

## Pseudo-code
```text
procedure rechercheLineaire(tableau, cible)
    pour chaque index de 0 à longueur(tableau) - 1
        si tableau[index] == cible
            retourner index
    retourner -1 // Non trouvé
fin procedure
```

## Complexité
- **Temporelle** : `O(n)` - Dans le pire des cas, on doit vérifier tous les éléments.
- **Spatiale** : `O(1)` - Aucune structure de données supplémentaire n'est requise.
