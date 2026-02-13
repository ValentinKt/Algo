# Tri Rapide (Quick Sort)

Ce module implémente l'algorithme de **Tri Rapide**.

## Description
Le tri rapide est un algorithme de tri efficace basé sur le paradigme "diviser pour régner". Il fonctionne en choisissant un élément appelé "pivot" et en partitionnant le tableau autour de ce pivot, de sorte que tous les éléments inférieurs au pivot soient placés à sa gauche et tous les éléments supérieurs à sa droite. Le pivot est alors à sa position finale triée. Le processus est ensuite répété récursivement pour les sous-tableaux gauche et droit.

## Flux Logique (Mermaid)
```mermaid
graph TD
    A[Début] --> B[Est-ce que bas < haut ?]
    B -- Non --> C[Retourner]
    B -- Oui --> D[Choisir un Pivot]
    D --> E[Partitionner le tableau]
    E --> F[Pivot à sa place finale P]
    F --> G[Appel récursif : triRapide segment gauche bas..P-1]
    G --> H[Appel récursif : triRapide segment droit P+1..haut]
    H --> I[Fin]
```

## Pseudo-code
```text
FONCTION triRapide(T, bas, haut):
    SI bas < haut:
        p = partitionner(T, bas, haut)
        triRapide(T, bas, p - 1)
        triRapide(T, p + 1, haut)

FONCTION partitionner(T, bas, haut):
    pivot = T[haut]
    i = bas - 1
    
    POUR j de bas à haut - 1:
        SI T[j] < pivot:
            i = i + 1
            Echanger T[i] et T[j]
            
    Echanger T[i + 1] et T[haut]
    RETOURNER i + 1
```

## Complexité
- **Temporelle** :
    - Moyen / Meilleur : $O(n \log n)$.
    - Pire cas : $O(n^2)$ (quand le pivot est systématiquement le plus petit ou le plus grand élément).
- **Spatiale** : $O(\log n)$ en moyenne pour la pile d'appels récursifs.
