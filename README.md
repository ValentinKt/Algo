# Algorithmes en Java

Ce projet contient une collection d'algorithmes de tri et de recherche implémentés en Java, avec des visualisations console en couleur.

## Algorithmes de Tri

| Algorithme | Description | Complexité Temporelle (Moyenne) | Complexité Spatiale |
| :--- | :--- | :--- | :--- |
| **Tri Rapide (Quick Sort)** | Divise le tableau autour d'un pivot pour trier récursivement. | O(n log n) | O(log n) |
| **Tri Fusion (Merge Sort)** | Divise le tableau en deux, les trie et les fusionne. | O(n log n) | O(n) |
| **Tri par Tas (Heap Sort)** | Utilise une structure de tas binaire pour extraire les éléments. | O(n log n) | O(1) |
| **Tri par Insertion (Insertion Sort)** | Insère chaque élément à sa place dans la partie triée. | O(n²) | O(1) |
| **Tri par Sélection (Selection Sort)** | Sélectionne le minimum et le place au début. | O(n²) | O(1) |
| **Tri Shell (Shell Sort)** | Version améliorée du tri par insertion avec des écarts. | O(n log² n) | O(1) |
| **Tri par Comptage (Counting Sort)** | Trie en comptant les occurrences (non-comparaison). | O(n + k) | O(n + k) |
| **Tri Radix (Radix Sort)** | Trie les nombres chiffre par chiffre. | O(d * (n + b)) | O(n + b) |
| **Tri à Bulles (Bubble Sort)** | Compare et échange les éléments adjacents répétitivement. | O(n²) | O(1) |

## Algorithmes de Recherche

| Algorithme | Description | Complexité Temporelle | Complexité Spatiale |
| :--- | :--- | :--- | :--- |
| **Recherche Binaire (Binary Search)** | Cherche dans un tableau trié en divisant l'intervalle. | O(log n) | O(1) |
| **Recherche par Saut (Jump Search)** | Saute des blocs de taille fixe dans un tableau trié. | O(√n) | O(1) |
| **Recherche Linéaire (Linear Search)** | Parcourt tous les éléments un par un. | O(n) | O(1) |

## Structure du Projet

```text
src/com/algo/
├── searching/
│   ├── binary/      # Recherche Binaire
│   ├── jump/        # Recherche par Saut
│   └── linear/      # Recherche Linéaire
├── sorting/
│   ├── bubble/      # Tri à Bulles
│   ├── counting/    # Tri par Comptage
│   ├── heap/        # Tri par Tas
│   ├── insertion/   # Tri par Insertion
│   ├── merge/       # Tri Fusion
│   ├── quick/       # Tri Rapide
│   ├── radix/       # Tri Radix
│   ├── selection/   # Tri par Sélection
│   └── shell/       # Tri Shell
└── utils/           # Utilitaires (Couleurs ANSI)
```

Chaque dossier d'algorithme contient un fichier `README.md` détaillé en français expliquant le fonctionnement spécifique de l'algorithme.
