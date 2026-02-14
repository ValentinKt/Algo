export interface Algorithm {
  id: string;
  name: string;
  category: 'Sorting' | 'Searching' | 'Backtracking';
  description: string;
  complexity: {
    time: string;
    space: string;
  };
  pseudoCode: string;
  mermaid?: string;
}
