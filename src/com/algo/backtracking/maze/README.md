# Rat dans un Labyrinthe (Rat in a Maze)

## Description

Le but est d'aider un rat à traverser un labyrinthe (matrice N×N) du point de départ [0,0] au point d'arrivée [N-1,N-1]. Certaines cases sont bloquées (0) et d'autres sont libres (1).

## Fonctionnement

```mermaid
graph TD
    Start([Début]) --> IsEnd{Destination atteinte?}
    IsEnd -- Oui --> Found[Retourner true]
    IsEnd -- Non --> IsValid{Case valide et libre?}
    IsValid -- Oui --> Mark[Marquer dans chemin]
    Mark --> Down[Aller vers le bas]
    Down -- Succès --> Found
    Down -- Échec --> Right[Aller vers la droite]
    Right -- Succès --> Found
    Right -- Échec --> Backtrack[Démarquer case]
    Backtrack --> NotFound[Retourner false]
    IsValid -- Non --> NotFound
    Found --> End([Fin])
    NotFound --> End
```

L'algorithme utilise le **backtracking** :

1. Si le rat atteint la destination, retourner true.
2. Marquer la case actuelle comme faisant partie du chemin.
3. Tenter de se déplacer vers le bas.
4. Si le déplacement vers le bas ne fonctionne pas, tenter de se déplacer vers la droite.
5. Si aucun mouvement ne mène à la sortie, décocher la case actuelle (backtrack) et retourner false.

## Complexité

- **Temporelle :** O(2^(N*N)) - Car chaque case peut avoir au plus 2 directions (droite et bas dans notre version simple).
- **Spatiale :** O(N*N) - Pour la matrice de solution.
