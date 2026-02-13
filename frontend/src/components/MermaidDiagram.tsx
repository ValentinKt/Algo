import React, { useEffect, useRef } from 'react';
import mermaid from 'mermaid';

interface MermaidDiagramProps {
  chart: string;
}

const MermaidDiagram: React.FC<MermaidDiagramProps> = ({ chart }) => {
  const elementRef = useRef<HTMLDivElement>(null);

  useEffect(() => {
    mermaid.initialize({
      startOnLoad: true,
      theme: 'default',
      securityLevel: 'loose',
      fontFamily: 'inherit',
    });

    const renderDiagram = async () => {
      if (elementRef.current && chart) {
        try {
          elementRef.current.innerHTML = '';
          const id = `mermaid-${Math.random().toString(36).substr(2, 9)}`;
          const { svg } = await mermaid.render(id, chart);
          elementRef.current.innerHTML = svg;
        } catch (error) {
          console.error('Failed to render mermaid diagram:', error);
          elementRef.current.innerHTML = '<div class="text-red-500 p-4 border border-red-200 rounded-lg bg-red-50">Erreur lors du rendu du diagramme.</div>';
        }
      }
    };

    renderDiagram();
  }, [chart]);

  return (
    <div 
      ref={elementRef} 
      className="flex justify-center items-center w-full h-full overflow-auto bg-white dark:bg-zinc-900 rounded-xl p-8 shadow-inner border border-zinc-100 dark:border-zinc-800"
    />
  );
};

export default MermaidDiagram;
