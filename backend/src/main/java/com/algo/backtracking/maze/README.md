# Rat dans un Labyrinthe (Rat In A Maze)

## Description
Le problème du "Rat dans un Labyrinthe" consiste à trouver un chemin pour un rat du coin supérieur gauche `(0,0)` au coin inférieur droit `(n-1,n-1)` d'une grille. Certaines cases sont des murs (bloquées) et d'autres sont libres. L'algorithme utilise le **backtracking** pour explorer les directions possibles (droite, bas) et revient en arrière si une direction mène à une impasse.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début (0,0)] --> B{Est-ce la Sortie?}
    B -- Oui --> C[Retourner Succès]
    B -- Non --> D{Mouvement Valide?}
    D -- Oui --> E[Marquer Case comme Chemin]
    E --> F[Essayer Droite]
    F --> G{Réussite?}
    G -- Oui --> C
    G -- Non --> H[Essayer Bas]
    H --> I{Réussite?}
    I -- Oui --> C
    I -- Non --> J[Démousser / Backtrack]
    J --> K[Retourner Faux]
    D -- Non --> K
```

## Pseudo-code
```text
procedure resoudreLabyrinthe(x, y)
    si x, y est la destination
        retourner vrai
        
    si estValide(x, y)
        marquer_solution(x, y)
        
        si resoudreLabyrinthe(x + 1, y) // Bas
            retourner vrai
            
        si resoudreLabyrinthe(x, y + 1) // Droite
            retourner vrai
            
        demarquer_solution(x, y) // Backtrack
        
    retourner faux
fin procedure
```

## Complexité
- **Temporelle** : `O(2^(N²))` - Dans le pire des cas, l'algorithme explore deux directions pour chaque case.
- **Spatiale** : `O(N²)` - Pour stocker la matrice de solution et la pile d'appels.
