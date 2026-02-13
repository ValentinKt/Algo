import { ReactFlow, Background, Controls, MiniMap, Handle, Position, type Node, type Edge } from '@xyflow/react';
import '@xyflow/react/dist/style.css';
import { ALGORITHMS } from '../data/algorithms';
import { useMemo } from 'react';
import { Card } from './ui/card';
import { Badge } from './ui/badge';

interface AlgorithmGraphProps {
  onSelectAlgorithm: (id: string) => void;
  selectedId?: string;
}

interface CategoryNodeData {
  label: string;
}

interface AlgoNodeData {
  label: string;
  complexity: string;
}

const CategoryNode = ({ data }: { data: CategoryNodeData }) => (
  <div className="px-4 py-2 shadow-md rounded-md bg-teal-600 border-2 border-teal-700 text-white min-w-[120px] text-center">
    <Handle type="target" position={Position.Top} className="w-2 h-2 !bg-teal-400" />
    <div className="font-bold text-sm">{data.label}</div>
    <Handle type="source" position={Position.Bottom} className="w-2 h-2 !bg-teal-400" />
  </div>
);

const AlgoNode = ({ data, selected }: { data: AlgoNodeData; selected: boolean }) => (
  <div className={`px-4 py-2 shadow-sm rounded-md border-2 transition-all duration-300 ${
    selected 
      ? 'bg-white border-teal-500 ring-2 ring-teal-500/20 scale-105' 
      : 'bg-white border-zinc-200 hover:border-zinc-300'
  } min-w-[140px]`}>
    <Handle type="target" position={Position.Top} className="w-2 h-2 !bg-zinc-400" />
    <div className="flex flex-col gap-1">
      <div className={`font-semibold text-xs text-center ${selected ? 'text-teal-700' : 'text-zinc-700'}`}>
        {data.label}
      </div>
      <div className="flex justify-center">
        <Badge variant="outline" className="text-[8px] px-1 py-0 h-3 border-zinc-200 text-zinc-400 uppercase">
          {data.complexity}
        </Badge>
      </div>
    </div>
  </div>
);

const nodeTypes = {
  category: CategoryNode,
  algo: AlgoNode,
};

export function AlgorithmGraph({ onSelectAlgorithm, selectedId }: AlgorithmGraphProps) {
  const { nodes, edges } = useMemo(() => {
    const nodes: Node[] = [];
    const edges: Edge[] = [];

    const categories = Array.from(new Set(ALGORITHMS.map((a) => a.category)));
    
    categories.forEach((category, idx) => {
      const categoryId = `cat-${category.toLowerCase()}`;
      nodes.push({
        id: categoryId,
        type: 'category',
        data: { label: category },
        position: { x: idx * 250, y: 0 },
      });

      const catAlgos = ALGORITHMS.filter((a) => a.category === category);
      catAlgos.forEach((algo, algoIdx) => {
        nodes.push({
          id: algo.id,
          type: 'algo',
          data: { 
            label: algo.name,
            complexity: algo.complexity.time
          },
          position: { x: idx * 250, y: (algoIdx + 1) * 80 },
        });

        edges.push({
          id: `e-${categoryId}-${algo.id}`,
          source: categoryId,
          target: algo.id,
          animated: true,
          style: { stroke: 'hsl(var(--primary) / 0.3)', strokeWidth: 1.5 },
        });
      });
    });

    return { nodes, edges };
  }, [selectedId]);

  const onNodeClick = (_: React.MouseEvent, node: Node) => {
    if (node.type === 'algo') {
      onSelectAlgorithm(node.id);
    }
  };

  return (
    <Card className="w-full h-[450px] overflow-hidden border border-zinc-200 bg-zinc-50/30 rounded-3xl shadow-inner">
      <ReactFlow
        nodes={nodes}
        edges={edges}
        onNodeClick={onNodeClick}
        nodeTypes={nodeTypes}
        fitView
        colorMode="light"
        defaultEdgeOptions={{
          type: 'smoothstep',
        }}
      >
        <Background gap={20} color="#e5e7eb" />
        <Controls />
        <MiniMap 
          nodeColor={(n) => n.type === 'category' ? '#0d9488' : '#fff'}
          maskColor="rgba(244, 244, 245, 0.7)"
          className="!bg-white !border-zinc-200 !rounded-xl"
        />
      </ReactFlow>
    </Card>
  );
}
