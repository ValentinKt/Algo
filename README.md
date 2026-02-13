# Algorithmes en Java

Ce projet contient une collection d'algorithmes de tri et de recherche implémentés en Java, avec des visualisations console en couleur.

## Algorithmes de Tri

| Algorithme | Description | Complexité Temporelle (Moyenne) | Complexité Spatiale |
| :--- | :--- | :--- | :--- |
| **Tri Rapide (Quick Sort)** | Divise le tableau autour d'un pivot pour trier récursivement. | O(n log n) | O(log n) |
| **Tri Fusion (Merge Sort)** | Divise le tableau en deux, les trie et les fusionne. | O(n log n) | O(n) |
| **Tri par Tas (Heap Sort)** | Utilise une structure de tas binaire pour extraire les éléments. | O(n log n) | O(1) |
| **Tri à Bulles (Bubble Sort)** | Compare et échange les éléments adjacents répétitivement. | O(n²) | O(1) |
| **Tri par Comptage (Counting Sort)** | Trie en comptant les occurrences (non basé sur la comparaison). | O(n + k) | O(n + k) |
| **Tri Radix (Radix Sort)** | Trie les nombres chiffre par chiffre. | O(d * (n + b)) | O(n + b) |

## Algorithmes de Recherche

| Algorithme | Description | Complexité Temporelle | Complexité Spatiale |
| :--- | :--- | :--- | :--- |
| **Recherche Binaire (Binary Search)** | Cherche dans un tableau trié en divisant l'intervalle par deux. | O(log n) | O(1) |

## Structure du Projet

```text
src/com/algo/
├── searching/
│   └── binary/      # Recherche Binaire
├── sorting/
│   ├── bubble/      # Tri à Bulles
│   ├── counting/    # Tri par Comptage
│   ├── heap/        # Tri par Tas
│   ├── merge/       # Tri Fusion
│   ├── quick/       # Tri Rapide
│   └── radix/       # Tri Radix
└── utils/           # Utilitaires (Couleurs ANSI)
```

Chaque dossier d'algorithme contient un fichier `README.md` détaillé en français expliquant le fonctionnement spécifique de l'algorithme.
