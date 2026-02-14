import React, { useCallback, useEffect, useMemo, useRef } from 'react';
import * as d3 from 'd3-selection';
import * as d3Zoom from 'd3-zoom';
import buildTree from 'fast-tree-builder';
import { ZoomIn, ZoomOut, RotateCcw } from 'lucide-react';
import { Button } from './ui/button';
import { Tooltip, TooltipContent, TooltipProvider, TooltipTrigger } from './ui/tooltip';

interface GraphVisualizerProps {
  graphData?: string; // Mermaid string
  adjacencyMatrix?: number[][]; // Adjacency Matrix
  colors?: number[]; // Colors for nodes
  visitedNodes?: string[];
  currentNode?: string | null;
  nodeValues?: Record<string, string | number>;
  edgeValues?: Record<string, string | number>;
  nodeLabels?: Record<string, string>;
  className?: string;
}

type GraphNode = {
  id: string;
  label: string;
  x: number;
  y: number;
  width: number;
  height: number;
  level: number;
  color?: number;
};

type GraphEdge = {
  id: string;
  from: string;
  to: string;
};

type GraphLayout = {
  nodes: GraphNode[];
  edges: GraphEdge[];
  bounds: { minX: number; minY: number; width: number; height: number };
};

interface TreeNode {
    value: { id: string; label: string; parentId: string | null };
    children?: TreeNode[];
}

// --- Parsing Logic ---

const parseMermaidData = (mermaid: string) => {
  const nodes = new Map<string, string>();
  const edges: Array<{ from: string; to: string }> = [];
  const order: string[] = [];
  const addedNodes = new Set<string>();
  const uniqueEdges = new Set<string>();

  const lines = mermaid.split('\n');
  lines.forEach(line => {
    const trimmed = line.trim();
    if (!trimmed || trimmed.startsWith('graph') || trimmed.startsWith('%%')) return;

    // Match patterns like: A((Label)) --- B((Label))
     // Or A --- B
     // We need to extract IDs and labels.
     
     // Split by --- or -->
    const parts = trimmed.split(/---|-->/);
    
    if (parts.length >= 2) {
       const fromPart = parts[0].trim();
       const toPart = parts[1].trim();
       
       const extractNode = (part: string) => {
           const match = /(\w+)(?:\(\(([^)]+)\)\))?/.exec(part);
           if (match) {
               const id = match[1];
               const label = match[2] || id;
               if (!addedNodes.has(id)) {
                   nodes.set(id, label);
                   order.push(id);
                   addedNodes.add(id);
               }
               return id;
           }
           return null;
       };

       const fromId = extractNode(fromPart);
       const toId = extractNode(toPart);

       if (fromId && toId) {
           const edgeKey = `${fromId}-${toId}`;
           const reverseKey = `${toId}-${fromId}`;
           if (!uniqueEdges.has(edgeKey) && !uniqueEdges.has(reverseKey)) {
               edges.push({ from: fromId, to: toId });
               uniqueEdges.add(edgeKey);
           }
       }
    }
  });

  return { nodes, edges, order };
};

const parseAdjacencyMatrix = (matrix: number[][]) => {
  const nodes = new Map<string, string>();
  const edges: Array<{ from: string; to: string }> = [];
  const order: string[] = [];

  matrix.forEach((row, i) => {
    const id = i.toString();
    const label = `Node ${id}`; // Or use color info
    nodes.set(id, label);
    order.push(id);
  });

  // Re-iterate for edges to ensure correct format for layout
  const uniqueEdges = new Set<string>();
  matrix.forEach((row, i) => {
      row.forEach((val, j) => {
          if (val === 1) {
             const edgeKey = `${i}-${j}`;
             if (!uniqueEdges.has(edgeKey)) {
                 edges.push({ from: i.toString(), to: j.toString() });
                 uniqueEdges.add(edgeKey);
             }
          }
      });
  });

  return { nodes, edges, order };
};

// --- Layout Logic using fast-tree-builder ---

const buildGraphLayout = (
  nodeIds: string[],
  nodes: Map<string, string>,
  edges: Array<{ from: string; to: string }>
): GraphLayout => {
  if (!nodeIds.length) {
    return { nodes: [], edges: [], bounds: { minX: 0, minY: 0, width: 0, height: 0 } };
  }

  // 1. Identify Parent-Child relationships for Tree construction (BFS for primary parent)
  const parentMap = new Map<string, string | null>();
  const adjacency = new Map<string, string[]>();
  const incoming = new Map<string, number>();
  
  edges.forEach(({ from, to }) => {
    if (!adjacency.has(from)) adjacency.set(from, []);
    adjacency.get(from)!.push(to);
    incoming.set(to, (incoming.get(to) ?? 0) + 1);
    if (!incoming.has(from)) incoming.set(from, incoming.get(from) ?? 0);
  });

  const roots = nodeIds.filter((id) => (incoming.get(id) ?? 0) === 0);
  const startNodes = roots.length ? roots : [nodeIds[0]];
  
  const visited = new Set<string>();
  const queue = [...startNodes];
  startNodes.forEach(id => {
      visited.add(id);
      parentMap.set(id, null);
  });

  while (queue.length) {
      const u = queue.shift()!;
      const neighbors = adjacency.get(u) ?? [];
      neighbors.forEach(v => {
          if (!visited.has(v)) {
              visited.add(v);
              parentMap.set(v, u); // u is primary parent of v
              queue.push(v);
          }
      });
  }

  // Handle disconnected components or missed nodes
  nodeIds.forEach(id => {
      if (!visited.has(id)) {
          parentMap.set(id, null);
          visited.add(id);
      }
  });

  // 2. Build Tree using fast-tree-builder
  const treeItems = nodeIds.map(id => ({
      id,
      parentId: parentMap.get(id) ?? null,
      label: nodes.get(id) ?? id
  }));

  const { roots: treeRoots } = buildTree(treeItems, {
    id: 'id',
    parentId: 'parentId',
    valueKey: 'value',
    parentKey: false,
    childrenKey: 'children',
    includeEmptyChildrenArray: true,
  });

  // 3. Calculate Coordinates (Simple Tree Layout)
  const layoutNodes: GraphNode[] = [];
  const levelGap = 120;
  const siblingGap = 180;
  const baseWidth = 140;
  const baseHeight = 50;

  // Helper to assign positions
  const assignPositions = (node: TreeNode, level: number, startX: number): number => {
      // Returns the width occupied by this subtree
      
      const children = node.children || [];
      const width = Math.min(220, Math.max(baseWidth, (node.value.label.length || 0) * 8 + 40));
      
      if (children.length === 0) {
          layoutNodes.push({
              id: node.value.id,
              label: node.value.label,
              x: startX,
              y: level * levelGap + 50,
              width,
              height: baseHeight,
              level
          });
          return siblingGap;
      }

      let currentX = startX;
      let totalWidth = 0;

      children.forEach((child) => {
          const w = assignPositions(child, level + 1, currentX);
          currentX += w;
          totalWidth += w;
      });

      // Position parent centered above children
      const childrenCenterX = startX + totalWidth / 2 - siblingGap / 2;
      
      layoutNodes.push({
          id: node.value.id,
          label: node.value.label,
          x: childrenCenterX,
          y: level * levelGap + 50,
          width,
          height: baseHeight,
          level
      });

      return totalWidth;
  };

  let currentRootX = 0;
  (treeRoots as TreeNode[]).forEach((root) => {
      const w = assignPositions(root, 0, currentRootX);
      currentRootX += w + siblingGap;
  });

  // 4. Calculate Bounds
  let minX = Infinity, minY = Infinity, maxX = -Infinity, maxY = -Infinity;
  layoutNodes.forEach(node => {
    minX = Math.min(minX, node.x - node.width/2);
    minY = Math.min(minY, node.y - node.height/2);
    maxX = Math.max(maxX, node.x + node.width/2);
    maxY = Math.max(maxY, node.y + node.height/2);
  });

  // Add padding
  const padding = 100;
  const bounds = {
    minX: minX - padding,
    minY: minY - padding,
    width: (maxX - minX) + padding * 2,
    height: (maxY - minY) + padding * 2,
  };

  const layoutEdges = edges.map(edge => ({
    id: `${edge.from}->${edge.to}`,
    from: edge.from,
    to: edge.to
  }));

  return { nodes: layoutNodes, edges: layoutEdges, bounds };
};

const COLOR_PALETTE = [
  '#ffffff', // 0: None
  '#ef4444', // 1: Red
  '#22c55e', // 2: Green
  '#3b82f6', // 3: Blue
  '#eab308', // 4: Yellow
  '#a855f7', // 5: Purple
  '#06b6d4', // 6: Cyan
];

const GraphVisualizer: React.FC<GraphVisualizerProps> = ({ 
    graphData,
    adjacencyMatrix,
    colors,
    visitedNodes = [], 
    currentNode = null,
    nodeValues = {},
    edgeValues = {},
    nodeLabels = {},
    className 
}) => {
  const containerRef = useRef<HTMLDivElement>(null);
  const svgRef = useRef<SVGSVGElement | null>(null);
  const gRef = useRef<SVGGElement | null>(null);
  const zoomRef = useRef<d3Zoom.ZoomBehavior<SVGSVGElement, unknown> | null>(null);

  const parsed = useMemo(() => {
    let result = { nodes: new Map<string, string>(), edges: [] as Array<{ from: string; to: string }>, order: [] as string[] };

    if (adjacencyMatrix) {
        result = parseAdjacencyMatrix(adjacencyMatrix);
    } else if (graphData) {
        result = parseMermaidData(graphData);
    }

    // Override labels if provided
    if (nodeLabels) {
        Object.entries(nodeLabels).forEach(([id, label]) => {
            // Only update if node exists (structure comes from matrix/mermaid)
            if (result.nodes.has(id)) {
                result.nodes.set(id, label);
            }
        });
    }

    return result;
  }, [adjacencyMatrix, graphData, nodeLabels]);

  const nodeIds = useMemo(() => Array.from(parsed.nodes.keys()), [parsed.nodes]);
  
  const layout = useMemo(
    () => buildGraphLayout(nodeIds, parsed.nodes, parsed.edges),
    [nodeIds, parsed.nodes, parsed.edges]
  );

  // Helper sets for fast lookup
  const visitedSet = useMemo(() => new Set(visitedNodes), [visitedNodes]);

  const performFit = useCallback(() => {
    if (!containerRef.current || !svgRef.current || !zoomRef.current || layout.nodes.length === 0) return;
    
    const { width: containerWidth, height: containerHeight } = containerRef.current.getBoundingClientRect();
    const { width: graphWidth, height: graphHeight, minX, minY } = layout.bounds;
    
    if (graphWidth === 0 || graphHeight === 0 || containerWidth === 0 || containerHeight === 0) return;

    const scale = Math.min(
        containerWidth / graphWidth, 
        containerHeight / graphHeight
    ) * 0.9;
    
    const tx = (containerWidth - graphWidth * scale) / 2 - minX * scale;
    const ty = (containerHeight - graphHeight * scale) / 2 - minY * scale;

    const svgD3 = d3.select(svgRef.current);
    svgD3.call(zoomRef.current.transform, d3Zoom.zoomIdentity.translate(tx, ty).scale(scale));
  }, [layout]);

  useEffect(() => {
    if (!svgRef.current || !gRef.current) return;

    const svgD3 = d3.select(svgRef.current);
    const gD3 = d3.select(gRef.current);

    const zoom = d3Zoom.zoom<SVGSVGElement, unknown>()
      .scaleExtent([0.1, 4]) 
      .on('zoom', (event) => {
        gD3.attr('transform', event.transform);
      });

    zoomRef.current = zoom;
    svgD3.call(zoom);
    
    // Initial fit
    requestAnimationFrame(performFit);

  }, [performFit]);

  // Resize Observer
  useEffect(() => {
      if (!containerRef.current) return;
      
      const ro = new ResizeObserver(() => {
          requestAnimationFrame(performFit);
      });
      
      ro.observe(containerRef.current);
      
      return () => ro.disconnect();
  }, [performFit]);

  const handleZoomIn = () => svgRef.current && zoomRef.current && d3.select(svgRef.current).call(zoomRef.current.scaleBy, 1.3);
  const handleZoomOut = () => svgRef.current && zoomRef.current && d3.select(svgRef.current).call(zoomRef.current.scaleBy, 0.7);
  const handleReset = () => performFit();

  return (
    <div className={`relative w-full h-full flex flex-col bg-white dark:bg-slate-900 rounded-xl overflow-hidden shadow-inner border border-slate-200 dark:border-slate-800 ${className}`}>
      {/* Controls */}
      <div className="absolute top-4 right-4 z-10 flex flex-col gap-2">
        <TooltipProvider>
          <div className="flex flex-col bg-white/90 dark:bg-slate-800/90 backdrop-blur-md border border-slate-200 dark:border-slate-700 rounded-lg p-1 shadow-lg">
            <Tooltip>
              <TooltipTrigger asChild>
                <Button variant="ghost" size="icon" onClick={handleZoomIn} className="h-8 w-8 hover:bg-slate-100 dark:hover:bg-slate-700">
                  <ZoomIn className="h-4 w-4 text-slate-600 dark:text-slate-300" />
                </Button>
              </TooltipTrigger>
              <TooltipContent side="left">Zoomer</TooltipContent>
            </Tooltip>
            <Tooltip>
              <TooltipTrigger asChild>
                <Button variant="ghost" size="icon" onClick={handleZoomOut} className="h-8 w-8 hover:bg-slate-100 dark:hover:bg-slate-700">
                  <ZoomOut className="h-4 w-4 text-slate-600 dark:text-slate-300" />
                </Button>
              </TooltipTrigger>
              <TooltipContent side="left">Dézoomer</TooltipContent>
            </Tooltip>
            <div className="h-px bg-slate-200 dark:bg-slate-700 my-1 mx-1" />
            <Tooltip>
              <TooltipTrigger asChild>
                <Button variant="ghost" size="icon" onClick={handleReset} className="h-8 w-8 hover:bg-slate-100 dark:hover:bg-slate-700">
                  <RotateCcw className="h-4 w-4 text-slate-600 dark:text-slate-300" />
                </Button>
              </TooltipTrigger>
              <TooltipContent side="left">Réinitialiser</TooltipContent>
            </Tooltip>
          </div>
        </TooltipProvider>
      </div>

      {/* Graph Area */}
      <div ref={containerRef} className="flex-1 w-full h-full overflow-hidden cursor-move">
        {layout.nodes.length === 0 ? (
          <div className="flex items-center justify-center h-full text-slate-400 gap-3">
            <span className="text-sm font-medium">Aucun graphe disponible</span>
          </div>
        ) : (
          <svg
            ref={svgRef}
            width="100%"
            height="100%"
            preserveAspectRatio="xMidYMid meet"
            className="w-full h-full"
          >
            <defs>
              <marker id="arrow-default" viewBox="0 0 10 10" refX="9" refY="5" markerWidth="6" markerHeight="6" orient="auto">
                <path d="M 0 0 L 10 5 L 0 10 z" fill="#94a3b8" />
              </marker>
              <marker id="arrow-visited" viewBox="0 0 10 10" refX="9" refY="5" markerWidth="6" markerHeight="6" orient="auto">
                <path d="M 0 0 L 10 5 L 0 10 z" fill="#10b981" />
              </marker>
              <marker id="arrow-active" viewBox="0 0 10 10" refX="9" refY="5" markerWidth="8" markerHeight="8" orient="auto">
                <path d="M 0 0 L 10 5 L 0 10 z" fill="#f59e0b" />
              </marker>
            </defs>
            
            <g ref={gRef}>
              {/* Edges */}
              {layout.edges.map((edge) => {
                const from = layout.nodes.find((n) => n.id === edge.from);
                const to = layout.nodes.find((n) => n.id === edge.to);
                if (!from || !to) return null;

                const isVisited = visitedSet.has(edge.from) && visitedSet.has(edge.to); 
                const edgeValue = edgeValues[`${edge.from}-${edge.to}`] || edgeValues[`${edge.to}-${edge.from}`];

                const midX = (from.x + to.x) / 2;
                const midY = (from.y + from.height/2 + to.y - to.height/2) / 2;
                
                return (
                  <g key={edge.id}>
                    <path
                      d={`M ${from.x} ${from.y + from.height/2} C ${from.x} ${from.y + from.height/2 + 50}, ${to.x} ${to.y - to.height/2 - 50}, ${to.x} ${to.y - to.height/2}`}
                      fill="none"
                      stroke={isVisited ? '#10b981' : '#cbd5e1'}
                      strokeWidth={isVisited ? 2.5 : 1.5}
                      markerEnd={isVisited ? 'url(#arrow-visited)' : 'url(#arrow-default)'}
                      opacity={0.8}
                      className="transition-all duration-500"
                    />
                    {edgeValue && (
                      <text
                        x={midX}
                        y={midY}
                        textAnchor="middle"
                        fill="#64748b"
                        fontSize="11"
                        className="bg-white"
                        style={{ textShadow: '0 0 4px white' }}
                      >
                        {edgeValue}
                      </text>
                    )}
                  </g>
                );
              })}

              {/* Nodes */}
              {layout.nodes.map((node) => {
                const isVisited = visitedSet.has(node.id);
                const isCurrent = currentNode === node.id;
                const nodeValue = nodeValues[node.id];
                
                // Determine color
                let fillColor = isCurrent ? '#fef3c7' : isVisited ? '#ecfdf5' : '#ffffff';
                let strokeColor = isCurrent ? '#f59e0b' : isVisited ? '#10b981' : '#e2e8f0';
                let textColor = isCurrent ? '#b45309' : isVisited ? '#047857' : '#475569';
                
                // If colors prop is provided, override
                if (colors) {
                    const colorIndex = colors[parseInt(node.id)];
                    if (colorIndex && colorIndex > 0) {
                        fillColor = COLOR_PALETTE[colorIndex % COLOR_PALETTE.length];
                        strokeColor = '#0f172a'; // Dark border for colored nodes
                        textColor = '#ffffff'; // White text
                    }
                }

                return (
                  <g 
                    key={node.id} 
                    transform={`translate(${node.x - node.width / 2}, ${node.y - node.height / 2})`}
                    className="transition-all duration-500"
                  >
                    <rect
                      width={node.width}
                      height={node.height}
                      rx="12"
                      ry="12"
                      fill={fillColor}
                      stroke={strokeColor}
                      strokeWidth={isCurrent ? 3 : isVisited ? 2 : 1}
                      className="transition-all duration-300 shadow-sm"
                      filter={isCurrent ? 'drop-shadow(0 0 10px rgba(245, 158, 11, 0.4))' : ''}
                    />
                    <text
                      x={node.width / 2}
                      y={node.height / 2 + (nodeValue ? -2 : 5)}
                      textAnchor="middle"
                      fontSize="13"
                      fontWeight={isCurrent || isVisited ? 700 : 500}
                      fill={textColor}
                      className="pointer-events-none select-none"
                    >
                      {node.label}
                    </text>
                    {nodeValue && (
                        <text
                            x={node.width / 2}
                            y={node.height / 2 + 14}
                            textAnchor="middle"
                            fontSize="11"
                            fontWeight="600"
                            fill={textColor}
                            className="pointer-events-none select-none opacity-80"
                        >
                            {nodeValue}
                        </text>
                    )}
                  </g>
                );
              })}
            </g>
          </svg>
        )}
      </div>
    </div>
  );
};

export default GraphVisualizer;