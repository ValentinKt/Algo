import { useMemo, useRef, useEffect } from 'react';
import Convert from 'ansi-to-html';
import { Copy, Trash2, Check, Terminal } from 'lucide-react';
import { Button } from './ui/button';
import { useState } from 'react';
import { toast } from 'sonner';

interface TerminalOutputProps {
  logs: string[];
  onClear?: () => void;
}

const TerminalOutput = ({ logs, onClear }: TerminalOutputProps) => {
  const [copied, setCopied] = useState(false);
  const scrollRef = useRef<HTMLDivElement>(null);

  const convert = useMemo(() => new Convert({
    fg: '#f8fafc',
    bg: '#0f172a',
    newline: true,
    escapeXML: false,
    stream: false,
    colors: {
      0: '#94a3b8', // black -> slate-400 (readable gray)
      1: '#f87171', // red -> red-400 (brighter)
      2: '#4ade80', // green -> green-400 (brighter)
      3: '#facc15', // yellow -> yellow-400 (brighter)
      4: '#60a5fa', // blue -> blue-400 (brighter)
      5: '#c084fc', // magenta -> purple-400 (brighter)
      6: '#22d3ee', // cyan -> cyan-400 (brighter)
      7: '#f8fafc', // white
    }
  }), []);

  useEffect(() => {
    if (scrollRef.current) {
      scrollRef.current.scrollTop = scrollRef.current.scrollHeight;
    }
  }, [logs]);

  const handleCopy = () => {
    const ansi = String.fromCharCode(27);
    const text = logs.join('\n').replace(new RegExp(`${ansi}\\[[0-9;]*m`, 'g'), '');
    navigator.clipboard.writeText(text);
    setCopied(true);
    toast.success("Logs copiés dans le presse-papier");
    setTimeout(() => setCopied(false), 2000);
  };

  if (logs.length === 0) {
    return (
      <div className="flex flex-col items-center justify-center h-full text-slate-500 space-y-4 animate-in fade-in duration-700">
        <div className="p-4 rounded-full bg-slate-900/50 ring-1 ring-slate-800">
          <Terminal className="h-8 w-8 opacity-20" />
        </div>
        <p className="text-sm font-medium tracking-wide">En attente d'exécution...</p>
      </div>
    );
  }

  return (
    <div className="relative group h-full flex flex-col">
      <div className="absolute right-4 top-0 z-10 flex gap-2 opacity-0 group-hover:opacity-100 transition-opacity duration-300">
        <Button
          variant="ghost"
          size="icon"
          onClick={handleCopy}
          className="h-8 w-8 rounded-lg bg-slate-800/50 hover:bg-slate-700 text-slate-400 hover:text-white border border-slate-700/50 backdrop-blur-sm"
        >
          {copied ? <Check className="h-4 w-4 text-emerald-400" /> : <Copy className="h-4 w-4" />}
        </Button>
        {onClear && (
          <Button
            variant="ghost"
            size="icon"
            onClick={onClear}
            className="h-8 w-8 rounded-lg bg-slate-800/50 hover:bg-slate-700 text-slate-400 hover:text-white border border-slate-700/50 backdrop-blur-sm"
          >
            <Trash2 className="h-4 w-4" />
          </Button>
        )}
      </div>

      <div 
        ref={scrollRef}
        className="flex-1 overflow-y-auto pr-4 scrollbar-thin scrollbar-thumb-slate-800 scrollbar-track-transparent"
      >
        <div 
            className="space-y-1.5 font-mono text-sm leading-relaxed"
            style={{ fontFamily: 'Menlo, Monaco, Consolas, "Liberation Mono", "Courier New", monospace' }}
        >
          {logs.map((log, i) => (
            <div key={i} className="flex gap-4 group/line">
              <span className="w-8 text-right text-slate-600 select-none shrink-0 font-bold opacity-50 group-hover/line:opacity-100 transition-opacity">
                {i + 1}
              </span>
              <div 
                className="flex-1 break-words selection:bg-blue-500/30"
                dangerouslySetInnerHTML={{ __html: convert.toHtml(log) }}
              />
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};

export default TerminalOutput;
