# Coloration de Graphe (Graph Coloring)

## Description

Le problème consiste à assigner une couleur à chaque sommet d'un graphe de telle sorte que deux sommets adjacents (reliés par une arête) ne partagent pas la même couleur, en utilisant au plus M couleurs.

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> CheckVertex{Tous sommets colorés?}
    CheckVertex -- Oui --> Found[Retourner true]
    CheckVertex -- Non --> LoopColors[Boucle couleur c de 1 à M]
    LoopColors --> IsSafe{c est-elle sûre?}
    IsSafe -- Oui --> Assign[Assigner c au sommet]
    Assign --> Recurse[Appel récursif sommet + 1]
    Recurse -- Succès --> Found
    Recurse -- Échec --> Unassign[Désassigner backtrack]
    Unassign --> NextColor[Essayer couleur suivante]
    IsSafe -- Non --> NextColor
    NextColor --> LoopColors
    LoopColors -- Fin boucle --> NotFound[Retourner false]
    Found --> End([Fin])
    NotFound --> End
```

L'algorithme utilise le **backtracking** :

1. Essayer d'assigner une couleur de 1 à M au premier sommet.
2. Vérifier si cette couleur est "sûre" (aucun sommet adjacent n'a déjà cette couleur).
3. Si c'est sûr, passer récursivement au sommet suivant.
4. Si aucune couleur ne fonctionne pour le sommet actuel, revenir en arrière (backtrack) et changer la couleur du sommet précédent.
5. Continuer jusqu'à ce que tous les sommets soient colorés ou que toutes les options soient épuisées.

## Complexité

- **Temporelle :** O(M^V) - Où V est le nombre de sommets et M le nombre de couleurs.
- **Spatiale :** O(V) - Pour stocker le tableau des couleurs assignées.
