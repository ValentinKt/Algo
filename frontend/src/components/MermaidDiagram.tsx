import React, { useEffect, useRef, useState } from 'react';
import mermaid from 'mermaid';
import * as d3 from 'd3-selection';
import * as d3Zoom from 'd3-zoom';
import { ZoomIn, ZoomOut, Maximize, RotateCcw } from 'lucide-react';
import { Button } from './ui/button';
import { Tooltip, TooltipContent, TooltipProvider, TooltipTrigger } from './ui/tooltip';

interface MermaidDiagramProps {
  chart: string;
}

const MermaidDiagram: React.FC<MermaidDiagramProps> = ({ chart }) => {
  const containerRef = useRef<HTMLDivElement>(null);
  const svgRef = useRef<SVGSVGElement | null>(null);
  const zoomRef = useRef<d3Zoom.ZoomBehavior<SVGSVGElement, unknown> | null>(null);
  const [isRendering, setIsRendering] = useState(false);

  useEffect(() => {
    mermaid.initialize({
      startOnLoad: false,
      theme: 'default',
      securityLevel: 'loose',
      fontFamily: 'inherit',
      flowchart: {
        useMaxWidth: false,
        htmlLabels: true,
        padding: 0,
      },
    });
  }, []);

  useEffect(() => {
    const renderDiagram = async () => {
      if (!containerRef.current || !chart) return;

      setIsRendering(true);
      try {
        containerRef.current.innerHTML = '';
        const id = `mermaid-${Math.random().toString(36).substring(2, 11)}`;
        
        // Clean the chart string to avoid potential issues
        const cleanChart = chart.trim();
        
        const { svg } = await mermaid.render(id, cleanChart);
        containerRef.current.innerHTML = svg;

        const svgElement = containerRef.current.querySelector('svg');
        if (svgElement) {
          svgRef.current = svgElement;
          
          // setupZoom inline to avoid dependency issues
          const svgD3 = d3.select(svgElement);
          svgD3.attr('width', '100%').attr('height', '100%');
          
          let g = svgD3.select('g');
          if (g.empty()) {
              const children = svgD3.node()?.childNodes;
              if (children) {
                  g = svgD3.append('g');
                  Array.from(children).forEach(child => {
                      if (child !== g.node()) g.node()?.appendChild(child);
                  });
              }
          }

          const zoom = d3Zoom.zoom<SVGSVGElement, unknown>()
            .scaleExtent([0.1, 10])
            .on('zoom', (event) => {
              g.attr('transform', event.transform);
            });

          zoomRef.current = zoom;
          svgD3.call(zoom);

          // Initial fit with a small delay to ensure accurate bbox
          setTimeout(() => {
            if (!containerRef.current) return;
            const container = containerRef.current;
            const { width: containerWidth, height: containerHeight } = container.getBoundingClientRect();
            const bbox = (g.node() as SVGGElement).getBBox();
            
            const scale = Math.min(
              (containerWidth - 20) / bbox.width,
              (containerHeight - 20) / bbox.height
            );

            const tx = (containerWidth - bbox.width * scale) / 2 - bbox.x * scale;
            const ty = (containerHeight - bbox.height * scale) / 2 - bbox.y * scale;

            svgD3.call(
              zoom.transform,
              d3Zoom.zoomIdentity.translate(tx, ty).scale(scale)
            );
          }, 50);
        }
      } catch (error) {
        console.error('Failed to render mermaid diagram:', error);
        containerRef.current.innerHTML = '<div class="text-red-500 p-4 border border-red-200 rounded-lg bg-red-50">Erreur lors du rendu du diagramme.</div>';
      } finally {
        setIsRendering(false);
      }
    };

    renderDiagram();
  }, [chart]);

  const handleZoomIn = () => {
    if (svgRef.current && zoomRef.current) {
      d3.select(svgRef.current).transition().duration(300).call(zoomRef.current.scaleBy, 1.3);
    }
  };

  const handleZoomOut = () => {
    if (svgRef.current && zoomRef.current) {
      d3.select(svgRef.current).transition().duration(300).call(zoomRef.current.scaleBy, 0.7);
    }
  };

  const handleReset = () => {
    if (svgRef.current && zoomRef.current && containerRef.current) {
      const svg = d3.select(svgRef.current);
      const container = containerRef.current;
      
      const { width: containerWidth, height: containerHeight } = container.getBoundingClientRect();
      
      // Get the actual content size from the SVG viewBox or bounding box
      const bbox = (svg.select('g').node() as SVGGElement).getBBox();
      
      const scale = Math.min(
        (containerWidth - 20) / bbox.width,
        (containerHeight - 20) / bbox.height
      );

      const tx = (containerWidth - bbox.width * scale) / 2 - bbox.x * scale;
      const ty = (containerHeight - bbox.height * scale) / 2 - bbox.y * scale;

      svg.transition().duration(750).call(
        zoomRef.current.transform,
        d3Zoom.zoomIdentity.translate(tx, ty).scale(scale)
      );
    }
  };

  const handleCenter = () => {
    handleReset();
  };

  return (
    <div className="relative w-full h-full flex flex-col bg-white dark:bg-zinc-900 rounded-xl overflow-hidden shadow-inner border border-zinc-100 dark:border-zinc-800">
      {/* Controls Overlay */}
      <div className="absolute top-4 right-4 z-10 flex flex-col gap-2">
        <TooltipProvider>
          <div className="flex flex-col bg-white/80 dark:bg-zinc-800/80 backdrop-blur-md border border-zinc-200 dark:border-zinc-700 rounded-lg p-1 shadow-lg">
            <Tooltip>
              <TooltipTrigger asChild>
                <Button variant="ghost" size="icon" onClick={handleZoomIn} className="h-8 w-8 text-zinc-600 dark:text-zinc-400">
                  <ZoomIn className="h-4 w-4" />
                </Button>
              </TooltipTrigger>
              <TooltipContent side="left">Zoomer</TooltipContent>
            </Tooltip>
            
            <Tooltip>
              <TooltipTrigger asChild>
                <Button variant="ghost" size="icon" onClick={handleZoomOut} className="h-8 w-8 text-zinc-600 dark:text-zinc-400">
                  <ZoomOut className="h-4 w-4" />
                </Button>
              </TooltipTrigger>
              <TooltipContent side="left">Dézoomer</TooltipContent>
            </Tooltip>

            <div className="h-px bg-zinc-200 dark:bg-zinc-700 my-1 mx-1" />

            <Tooltip>
              <TooltipTrigger asChild>
                <Button variant="ghost" size="icon" onClick={handleCenter} className="h-8 w-8 text-zinc-600 dark:text-zinc-400">
                  <Maximize className="h-4 w-4" />
                </Button>
              </TooltipTrigger>
              <TooltipContent side="left">Ajuster à la vue</TooltipContent>
            </Tooltip>

            <Tooltip>
              <TooltipTrigger asChild>
                <Button variant="ghost" size="icon" onClick={handleReset} className="h-8 w-8 text-zinc-600 dark:text-zinc-400">
                  <RotateCcw className="h-4 w-4" />
                </Button>
              </TooltipTrigger>
              <TooltipContent side="left">Réinitialiser</TooltipContent>
            </Tooltip>
          </div>
        </TooltipProvider>
      </div>

      {/* Mermaid Content */}
      <div 
        ref={containerRef} 
        className={`flex-1 w-full h-full cursor-grab active:cursor-grabbing ${isRendering ? 'opacity-0' : 'opacity-100 transition-opacity duration-300'}`}
      />
      
      {isRendering && (
        <div className="absolute inset-0 flex items-center justify-center bg-white/50 dark:bg-zinc-900/50 backdrop-blur-sm">
          <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-teal-500" />
        </div>
      )}
    </div>
  );
};

export default MermaidDiagram;
