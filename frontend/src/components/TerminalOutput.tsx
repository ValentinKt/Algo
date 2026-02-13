import { useMemo } from 'react';
import Convert from 'ansi-to-html';

interface TerminalOutputProps {
  logs: string[];
}

const TerminalOutput = ({ logs }: TerminalOutputProps) => {
  const convert = useMemo(() => new Convert({
    fg: '#f1f5f9',
    bg: '#022c22',
    newline: true,
    escapeXML: true,
    stream: false
  }), []);

  if (logs.length === 0) {
    return <div className="text-teal-700 italic">En attente de lancement...</div>;
  }

  return (
    <div className="space-y-1">
      {logs.map((log, i) => (
        <div 
          key={i} 
          className="leading-relaxed break-all"
          dangerouslySetInnerHTML={{ __html: convert.toHtml(log) }}
        />
      ))}
    </div>
  );
};

export default TerminalOutput;
