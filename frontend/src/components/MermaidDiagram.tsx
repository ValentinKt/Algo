import React, { useEffect, useRef, useState } from 'react';
import mermaid from 'mermaid';
import * as d3 from 'd3-selection';
import * as d3Zoom from 'd3-zoom';
import { ZoomIn, ZoomOut, Maximize, RotateCcw } from 'lucide-react';
import { Button } from './ui/button';
import { Tooltip, TooltipContent, TooltipProvider, TooltipTrigger } from './ui/tooltip';

interface MermaidDiagramProps {
  chart: string;
  activeStep?: number;
}

const MermaidDiagram: React.FC<MermaidDiagramProps> = ({ chart, activeStep = 0 }) => {
  const containerRef = useRef<HTMLDivElement>(null);
  const svgRef = useRef<SVGSVGElement | null>(null);
  const zoomRef = useRef<d3Zoom.ZoomBehavior<SVGSVGElement, unknown> | null>(null);
  const sequenceRef = useRef<SVGGElement[]>([]);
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
        curve: 'basis',
      },
    });
  }, []);

  const setupZoom = (svgElement: SVGSVGElement, gElement: SVGGElement) => {
    if (!containerRef.current) return;

    const svgD3 = d3.select(svgElement);
    const gD3 = d3.select(gElement);

    const zoom = d3Zoom.zoom<SVGSVGElement, unknown>()
      .scaleExtent([0.05, 20])
      .on('zoom', (event) => {
        gD3.attr('transform', event.transform);
      });

    zoomRef.current = zoom;
    svgD3.call(zoom);

    // Final Fit function
    const performFit = () => {
      if (!containerRef.current) return;
      const { width: containerWidth, height: containerHeight } = containerRef.current.getBoundingClientRect();
      const bbox = gElement.getBBox();
      
      // Use a fixed padding to prevent the graph from being too large and touching edges
      const padding = 60;
      const scale = Math.min(
        (containerWidth - padding) / bbox.width,
        (containerHeight - padding) / bbox.height
      );

      const tx = (containerWidth - bbox.width * scale) / 2 - bbox.x * scale;
      const ty = (containerHeight - bbox.height * scale) / 2 - bbox.y * scale;

      svgD3.transition().duration(0).call(
        zoom.transform,
        d3Zoom.zoomIdentity.translate(tx, ty).scale(scale)
      );
    };

    setTimeout(performFit, 100);
  };

  useEffect(() => {
    const renderDiagram = async () => {
      if (!containerRef.current || !chart) return;

      setIsRendering(true);
      try {
        containerRef.current.innerHTML = '';
        const id = `mermaid-${Math.random().toString(36).substring(2, 11)}`;
        const { svg } = await mermaid.render(id, chart.trim());
        containerRef.current.innerHTML = svg;

        const svgElement = containerRef.current.querySelector('svg');
        if (svgElement) {
          svgRef.current = svgElement;
          svgElement.setAttribute('width', '100%');
          svgElement.setAttribute('height', '100%');
          svgElement.setAttribute('preserveAspectRatio', 'xMidYMid meet');
          svgElement.style.maxWidth = '100%';
          svgElement.style.height = '100%';

          let gElement = svgElement.querySelector('g');
          if (!gElement) {
            gElement = document.createElementNS('http://www.w3.org/2000/svg', 'g');
            while (svgElement.firstChild) {
              gElement.appendChild(svgElement.firstChild);
            }
            svgElement.appendChild(gElement);
          }

          const existingStyle = svgElement.querySelector('style[data-algo]');
          if (existingStyle) {
            existingStyle.remove();
          }
          const style = document.createElementNS('http://www.w3.org/2000/svg', 'style');
          style.setAttribute('data-algo', '1');
          style.textContent = `
            g.algo-visited path,
            g.algo-visited rect,
            g.algo-visited polygon,
            g.algo-visited circle,
            g.algo-visited ellipse {
              stroke: #14b8a6 !important;
              stroke-width: 2.5 !important;
            }
            g.algo-visited rect,
            g.algo-visited polygon,
            g.algo-visited circle,
            g.algo-visited ellipse {
              fill: rgba(20, 184, 166, 0.15) !important;
            }
            g.algo-visited text {
              fill: #0f766e !important;
            }
            g.algo-active path,
            g.algo-active rect,
            g.algo-active polygon,
            g.algo-active circle,
            g.algo-active ellipse {
              stroke: #f59e0b !important;
              stroke-width: 3.5 !important;
            }
            g.algo-active rect,
            g.algo-active polygon,
            g.algo-active circle,
            g.algo-active ellipse {
              fill: rgba(245, 158, 11, 0.2) !important;
            }
            g.algo-active text {
              fill: #f59e0b !important;
              font-weight: 700 !important;
            }
          `;
          svgElement.prepend(style);

          const sequence = Array.from(svgElement.querySelectorAll('g.node, g.edgePath, g.edge')) as SVGGElement[];
          sequenceRef.current = sequence;
          
          setupZoom(svgElement, gElement as SVGGElement);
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

  useEffect(() => {
    const sequence = sequenceRef.current;
    if (!sequence.length) return;
    sequence.forEach((element) => {
      element.classList.remove('algo-visited');
      element.classList.remove('algo-active');
    });
    const cappedIndex = Math.min(activeStep, sequence.length);
    for (let i = 0; i < cappedIndex; i += 1) {
      sequence[i].classList.add('algo-visited');
    }
    if (cappedIndex > 0) {
      sequence[cappedIndex - 1].classList.add('algo-active');
    }
  }, [activeStep]);

  const handleZoomIn = () => {
    if (svgRef.current && zoomRef.current) {
      d3.select(svgRef.current).transition().duration(300).call(zoomRef.current.scaleBy, 1.4);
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
      const g = svg.select('g');
      if (g.empty()) return;

      const container = containerRef.current;
      const { width: containerWidth, height: containerHeight } = container.getBoundingClientRect();
      const bbox = (g.node() as SVGGElement).getBBox();
      
      const padding = 60;
      const scale = Math.min(
        (containerWidth - padding) / bbox.width,
        (containerHeight - padding) / bbox.height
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
