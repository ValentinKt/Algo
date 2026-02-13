# Problème du Cavalier (Knight's Tour)

## Description

Le problème du cavalier consiste à trouver un chemin sur un échiquier tel que le cavalier visite chaque case exactement une seule fois, en respectant ses règles de déplacement en "L".

## Fonctionnement

L'algorithme utilise le **backtracking** :

1. Commencer à la case de départ (souvent [0,0]).
2. Essayer l'un des 8 mouvements possibles du cavalier.
3. Si le mouvement mène à une case non visitée sur l'échiquier, marquer la case et passer récursivement au mouvement suivant.
4. Si aucun mouvement ne mène à une solution, annuler le marquage de la case actuelle (backtrack) et essayer un autre mouvement.
5. L'algorithme se termine quand toutes les cases (N*N) ont été visitées.

## Complexité

- **Temporelle :** O(8^(N*N)) - Très coûteux sans optimisation (comme la règle de Warnsdorff).
- **Spatiale :** O(N*N) - Pour la matrice représentant l'échiquier.
