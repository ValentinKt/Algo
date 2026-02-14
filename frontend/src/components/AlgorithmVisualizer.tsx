import React, { useState, useEffect, useRef } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { webSocketService, type AlgorithmStep } from '../lib/websocket';
import ArrayVisualizer from './ArrayVisualizer';
import GridVisualizer from './GridVisualizer';
import GraphVisualizer from './GraphVisualizer';
import { Card, CardHeader, CardTitle, CardContent } from './ui/card';
import { Button } from './ui/button';
import { ScrollArea } from './ui/scroll-area';
import { Badge } from './ui/badge';
import { 
  RotateCcw, 
  ChevronRight, 
  Terminal as TerminalIcon, 
  Copy, 
  Trash2, 
  Cpu, 
  Activity, 
  Database, 
  Zap,
  Layers,
  BarChart3
} from 'lucide-react';

const StreamingText: React.FC<{ text: string; active: boolean }> = ({ text, active }) => {
  const [displayedText, setDisplayedText] = useState(active ? "" : text);
  
  useEffect(() => {
    if (!active) {
      setDisplayedText(text);
      return;
    }

    let i = 0;
    const interval = setInterval(() => {
      setDisplayedText(text.slice(0, i));
      i++;
      if (i > text.length) clearInterval(interval);
    }, 15); // Vitesse du streaming

    return () => clearInterval(interval);
  }, [text, active]);

  return <span>{displayedText}{active && <span className="animate-pulse">|</span>}</span>;
};

const AlgorithmVisualizer: React.FC = () => {
  const [steps, setSteps] = useState<AlgorithmStep[]>([]);
  const [currentStepIndex, setCurrentStepIndex] = useState(-1);
  const [isConnected, setIsConnected] = useState(false);
  const scrollRef = useRef<HTMLDivElement>(null);

  useEffect(() => {
    // Souscrire aux changements d'étapes via WebSocket
    webSocketService.connect((step) => {
      setSteps(prev => [...prev, step]);
      setCurrentStepIndex(prev => prev + 1);
      setIsConnected(true);
    });

    return () => {
      webSocketService.disconnect();
      setIsConnected(false);
    };
  }, []);

  // Défilement automatique vers le bas du terminal
  useEffect(() => {
    if (scrollRef.current) {
      scrollRef.current.scrollTo({
        top: scrollRef.current.scrollHeight,
        behavior: 'smooth'
      });
    }
  }, [steps]);

  const reset = () => {
    setSteps([]);
    setCurrentStepIndex(-1);
  };

  const currentStep = steps[currentStepIndex];
  const arrayState = (currentStep?.state ?? {}) as {
    array?: number[];
    comparing?: number[];
    swapping?: number[];
    current?: number;
    left?: number;
    right?: number;
    middle?: number;
  };
  const gridState = (currentStep?.state ?? {}) as {
    board?: number[][];
    n?: number;
    trying?: [number, number];
    placed?: [number, number];
    backtrack?: [number, number];
  };
  const graphState = (currentStep?.state ?? {}) as {
    matrix?: number[][];
    colors?: number[];
    currentNode?: string;
    nodeValues?: Record<string, string | number>;
    edgeValues?: Record<string, string | number>;
    nodeLabels?: Record<string, string>;
  };

  // Derive visitedNodes from colors if available (for graph coloring)
  const visitedNodes = React.useMemo(() => {
    if (!graphState.colors) return [];
    return graphState.colors
        .map((color, index) => color > 0 ? index.toString() : null)
        .filter((id): id is string => id !== null);
  }, [graphState.colors]);

  // Helper to get category color
  const getCategoryStyles = (category?: string) => {
    switch (category?.toUpperCase()) {
      case 'SORTING': return 'bg-amber-500/10 text-amber-400 border-amber-500/20';
      case 'SEARCHING': return 'bg-blue-500/10 text-blue-400 border-blue-500/20';
      case 'BACKTRACKING': return 'bg-purple-500/10 text-purple-400 border-purple-500/20';
      default: return 'bg-slate-500/10 text-slate-400 border-slate-500/20';
    }
  };

  return (
    <div className="min-h-screen bg-[#020617] text-slate-200 p-8 font-sans selection:bg-blue-500/30 relative overflow-hidden">
      {/* Background Glows */}
      <div className="absolute top-[-10%] left-[-10%] w-[40%] h-[40%] bg-blue-500/10 blur-[120px] rounded-full pointer-events-none animate-pulse" />
      <div className="absolute bottom-[-10%] right-[-10%] w-[40%] h-[40%] bg-emerald-500/10 blur-[120px] rounded-full pointer-events-none animate-pulse" style={{ animationDelay: '1s' }} />
      
      {/* Matrix-like background grid */}
      <div className="absolute inset-0 bg-[url('https://grainy-gradients.vercel.app/noise.svg')] opacity-20 pointer-events-none" />
      <div className="absolute inset-0 bg-[linear-gradient(to_right,#ffffff05_1px,transparent_1px),linear-gradient(to_bottom,#ffffff05_1px,transparent_1px)] bg-[size:40px_40px] [mask-image:radial-gradient(ellipse_60%_50%_at_50%_0%,#000_70%,transparent_100%)] pointer-events-none" />
      
      <div className="max-w-7xl mx-auto space-y-8 relative z-10">
        {/* Header Section */}
        <header className="flex flex-col md:flex-row justify-between items-start md:items-center gap-6 bg-slate-900/40 p-8 rounded-3xl border border-white/5 backdrop-blur-xl shadow-[0_0_50px_-12px_rgba(0,0,0,0.5)] relative overflow-hidden group">
          <div className="absolute inset-0 bg-gradient-to-r from-blue-500/5 to-emerald-500/5 opacity-0 group-hover:opacity-100 transition-opacity duration-500" />
          <div className="space-y-3 relative z-10">
            <div className="flex items-center gap-3">
              <div className="w-12 h-12 bg-gradient-to-br from-blue-500 to-emerald-500 rounded-2xl flex items-center justify-center shadow-[0_0_20px_rgba(59,130,246,0.4)] transform group-hover:rotate-6 transition-transform">
                <Zap className="w-7 h-7 text-white" />
              </div>
              <div>
                <h1 className="text-4xl font-black tracking-tight bg-gradient-to-r from-blue-400 via-emerald-400 to-blue-400 bg-clip-text text-transparent animate-gradient-x">
                  ALGO<span className="text-white/90">X</span>LAB
                </h1>
                <div className="h-1 w-full bg-gradient-to-r from-blue-500 to-emerald-500 rounded-full mt-1 transform scale-x-0 group-hover:scale-x-100 transition-transform origin-left duration-500" />
              </div>
            </div>
            <p className="text-slate-400 font-medium flex items-center gap-2 pl-1">
              <Activity className="w-4 h-4 text-emerald-500 animate-pulse" />
              Surveillance de l'exécution en temps réel
            </p>
          </div>
          
          <div className="flex items-center gap-5 relative z-10">
            <div className={`flex flex-col gap-1 items-end`}>
              <div className={`flex items-center gap-3 px-5 py-2.5 rounded-2xl border ${
                isConnected 
                  ? 'bg-emerald-500/5 border-emerald-500/20 text-emerald-400 shadow-[0_0_20px_-5px_rgba(16,185,129,0.3)]' 
                  : 'bg-red-500/5 border-red-500/20 text-red-400 shadow-[0_0_20px_-5px_rgba(239,68,68,0.3)]'
              } transition-all duration-500`}>
                <div className="relative">
                  <div className={`w-2 h-2 rounded-full ${isConnected ? 'bg-emerald-500' : 'bg-red-500'}`} />
                  {isConnected && <div className="absolute inset-0 w-2 h-2 rounded-full bg-emerald-500 animate-ping opacity-75" />}
                </div>
                <span className="text-[10px] font-black uppercase tracking-[0.2em]">
                  {isConnected ? 'System Online' : 'System Offline'}
                </span>
              </div>
              {isConnected && (
                <span className="text-[9px] font-bold text-slate-500 uppercase tracking-widest mr-2">
                  STOMP Protocol Active
                </span>
              )}
            </div>
            
            <Button 
              variant="outline" 
              size="lg" 
              onClick={reset}
              className="bg-slate-800/50 border-white/5 hover:bg-slate-700/50 hover:border-white/10 text-white transition-all rounded-2xl px-6 h-12 shadow-lg hover:shadow-blue-500/10"
            >
              <RotateCcw className="w-4 h-4 mr-2" />
              Réinitialiser
            </Button>
          </div>
        </header>

        <div className="grid grid-cols-1 lg:grid-cols-12 gap-8">
          {/* Main Visualizer Section */}
          <div className="lg:col-span-8 space-y-8">
            <Card className="bg-slate-900/40 border-white/5 rounded-3xl overflow-hidden backdrop-blur-xl shadow-2xl">
              <CardHeader className="border-b border-white/5 bg-white/[0.02] px-10 py-8">
                <div className="flex justify-between items-center">
                  <div className="flex items-center gap-5">
                    <div className="p-4 bg-blue-500/10 rounded-2xl border border-blue-500/20 shadow-inner">
                      <Cpu className="w-7 h-7 text-blue-400" />
                    </div>
                    <div className="space-y-1">
                      <div className="flex items-center gap-3">
                        <CardTitle className="text-2xl font-black text-white tracking-tight uppercase">
                          {currentStep?.algorithmId?.replace(/-/g, ' ') || "Prêt pour l'exécution"}
                        </CardTitle>
                        {currentStep?.type && (
                          <Badge variant="outline" className={`px-3 py-1 rounded-lg font-bold text-[10px] tracking-widest uppercase border ${getCategoryStyles(currentStep.type)}`}>
                            {currentStep.type}
                          </Badge>
                        )}
                      </div>
                      <p className="text-slate-500 text-sm font-medium flex items-center gap-2">
                        <Layers className="w-3.5 h-3.5" />
                        Étape {currentStepIndex + 1} sur {steps.length}
                      </p>
                    </div>
                  </div>
                  
                  {currentStep && (
                    <div className="flex gap-2">
                      <Badge variant="outline" className="bg-blue-500/5 border-blue-500/20 text-blue-400 px-4 py-1.5 rounded-xl font-bold">
                        ID: {currentStep.stepNumber}
                      </Badge>
                    </div>
                  )}
                </div>
              </CardHeader>

              <CardContent className="p-10 min-h-[500px] flex items-center justify-center relative">
                <AnimatePresence mode="wait">
                  {currentStep ? (
                    <motion.div
                      key={currentStepIndex}
                      initial={{ opacity: 0, scale: 0.95, y: 10 }}
                      animate={{ opacity: 1, scale: 1, y: 0 }}
                      exit={{ opacity: 0, scale: 1.05, y: -10 }}
                      transition={{ type: "spring", duration: 0.5 }}
                      className="w-full"
                    >
                      {currentStep.type === 'ARRAY' ? (
                        <ArrayVisualizer 
                          array={arrayState.array ?? []} 
                          comparingIndices={arrayState.comparing}
                          swappedIndices={arrayState.swapping}
                          currentIndex={arrayState.current}
                          left={arrayState.left}
                          right={arrayState.right}
                          middle={arrayState.middle}
                        />
                      ) : currentStep.type === 'GRAPH' ? (
                        <GraphVisualizer 
                           adjacencyMatrix={graphState.matrix}
                           colors={graphState.colors}
                           visitedNodes={visitedNodes}
                           currentNode={graphState.currentNode || null}
                           nodeValues={graphState.nodeValues}
                           edgeValues={graphState.edgeValues}
                           nodeLabels={graphState.nodeLabels}
                           className="w-full h-full min-h-[500px]"
                        />
                      ) : (
                        <GridVisualizer 
                          board={gridState.board ?? []}
                          n={gridState.n ?? 0}
                          trying={gridState.trying}
                          placed={gridState.placed}
                          backtrack={gridState.backtrack}
                        />
                      )}
                    </motion.div>
                  ) : (
                    <motion.div 
                      initial={{ opacity: 0 }}
                      animate={{ opacity: 1 }}
                      className="text-center space-y-6"
                    >
                      <div className="w-24 h-24 bg-slate-800/50 rounded-full flex items-center justify-center mx-auto border border-white/5 animate-pulse">
                        <Database className="w-10 h-10 text-slate-600" />
                      </div>
                      <div className="space-y-2">
                        <p className="text-slate-400 font-bold text-xl uppercase tracking-widest">En attente de données</p>
                        <p className="text-slate-600 font-medium">Lancez un algorithme depuis le backend pour visualiser son exécution</p>
                      </div>
                    </motion.div>
                  )}
                </AnimatePresence>
                
                {/* Visualizer Footer Info */}
                {currentStep && (
                  <div className="absolute bottom-6 left-10 right-10 flex justify-between items-center text-[10px] font-black tracking-[0.2em] text-slate-600 uppercase">
                    <div className="flex items-center gap-4">
                      <span className="flex items-center gap-2"><BarChart3 className="w-3 h-3" /> Complexité: O(log n)</span>
                      <span className="w-1 h-1 bg-slate-800 rounded-full" />
                      <span>Mémoire: O(1)</span>
                    </div>
                    <div className="flex items-center gap-2">
                      <div className="w-2 h-2 rounded-full bg-blue-500 animate-pulse" />
                      Live Stream Active
                    </div>
                  </div>
                )}
              </CardContent>
            </Card>

            {/* Terminal Section */}
            <Card className="bg-[#0f172a] border-white/5 rounded-3xl overflow-hidden shadow-2xl relative group">
              <div className="absolute inset-0 bg-gradient-to-b from-blue-500/[0.02] to-transparent pointer-events-none" />
              <CardHeader className="border-b border-white/5 bg-black/20 px-8 py-4 flex flex-row items-center justify-between">
                <div className="flex items-center gap-3">
                  <div className="flex gap-1.5">
                    <div className="w-3 h-3 rounded-full bg-[#ff5f56]" />
                    <div className="w-3 h-3 rounded-full bg-[#ffbd2e]" />
                    <div className="w-3 h-3 rounded-full bg-[#27c93f]" />
                  </div>
                  <div className="h-4 w-[1px] bg-white/10 mx-2" />
                  <div className="flex items-center gap-2 text-slate-400">
                    <TerminalIcon className="w-4 h-4" />
                    <span className="text-xs font-black tracking-widest uppercase">System.stdout</span>
                  </div>
                </div>
                <div className="flex gap-3">
                  <button className="p-2 hover:bg-white/5 rounded-lg transition-colors text-slate-500 hover:text-white">
                    <Copy className="w-4 h-4" />
                  </button>
                  <button onClick={reset} className="p-2 hover:bg-white/5 rounded-lg transition-colors text-slate-500 hover:text-red-400">
                    <Trash2 className="w-4 h-4" />
                  </button>
                </div>
              </CardHeader>
              <CardContent className="p-0">
                <ScrollArea className="h-[300px] w-full" viewportRef={scrollRef}>
                  <div className="p-6 font-mono text-sm leading-relaxed">
                    {steps.length === 0 ? (
                      <div className="flex flex-col items-center justify-center h-[200px] text-slate-600 gap-3">
                        <TerminalIcon className="w-8 h-8 opacity-20" />
                        <p className="text-[10px] font-black uppercase tracking-[0.2em]">Console vide - En attente d'initialisation...</p>
                      </div>
                    ) : (
                      <div className="flex flex-col">
                        {steps.map((step, idx) => (
                          <div 
                            key={idx} 
                            className={`group flex items-start py-0.5 transition-colors duration-150 ${
                              idx === currentStepIndex ? 'bg-blue-500/10 border-l-2 border-blue-500' : 'hover:bg-white/[0.02] border-l-2 border-transparent'
                            }`}
                          >
                            {/* Line Numbers */}
                            <div className="w-12 flex-shrink-0 text-right pr-4 py-0.5 border-r border-white/5 select-none">
                              <span className={`text-[10px] font-mono font-bold ${
                                idx === currentStepIndex ? 'text-blue-400' : 'text-slate-600'
                              }`}>
                                {idx + 1}
                              </span>
                            </div>

                            {/* Log Content */}
                            <div className="flex-1 px-4 py-1 flex items-start gap-3 overflow-hidden">
                              <div className="flex-shrink-0 mt-1">
                                {idx === currentStepIndex ? (
                                  <div className="w-1.5 h-1.5 rounded-full bg-blue-500 animate-pulse shadow-[0_0_8px_rgba(59,130,246,0.5)]" />
                                ) : (
                                  <ChevronRight className="w-3 h-3 text-slate-500" />
                                )}
                              </div>
                              
                              <div className="flex flex-wrap items-center gap-2 min-w-0">
                                <span className={`text-[10px] font-black tracking-widest uppercase flex-shrink-0 ${
                                  idx === currentStepIndex ? 'text-blue-400' : 'text-slate-400'
                                }`}>
                                  [{step.algorithmId}]
                                </span>
                                <span className={`text-xs font-mono font-medium leading-relaxed break-all ${
                                  idx === currentStepIndex 
                                    ? 'text-white' 
                                    : step.description.toLowerCase().includes('début') || step.description.toLowerCase().includes('start')
                                      ? 'text-blue-400'
                                      : step.description.toLowerCase().includes('phase')
                                        ? 'text-yellow-400'
                                        : 'text-slate-200'
                                }`}>
                                  <StreamingText text={step.description} active={idx === currentStepIndex} />
                                </span>
                              </div>

                              {idx === currentStepIndex && (
                                <motion.div 
                                  initial={{ opacity: 0 }}
                                  animate={{ opacity: 1 }}
                                  className="ml-auto flex items-center gap-2 flex-shrink-0"
                                >
                                  <span className="text-[9px] font-black text-blue-500/50 tracking-[0.2em] animate-pulse">
                                    PROCESSING
                                  </span>
                                  <div className="w-8 h-[1px] bg-blue-500/20" />
                                </motion.div>
                              )}
                            </div>
                          </div>
                        ))}
                      </div>
                    )}
                  </div>
                </ScrollArea>
              </CardContent>
            </Card>
          </div>

          {/* Sidebar / Stats Section */}
          <div className="lg:col-span-4 space-y-8">
            <Card className="bg-slate-900/40 border-white/5 rounded-3xl overflow-hidden backdrop-blur-xl shadow-2xl">
              <CardHeader className="border-b border-white/5 bg-white/[0.02] px-8 py-6">
                <CardTitle className="text-lg font-black text-white tracking-widest uppercase flex items-center gap-3">
                  <Activity className="w-5 h-5 text-emerald-400" />
                  Paramètres
                </CardTitle>
              </CardHeader>
              <CardContent className="p-8 space-y-6">
                <div className="space-y-4">
                  <div className="p-5 bg-black/20 rounded-2xl border border-white/5 space-y-3">
                    <p className="text-[10px] font-black text-slate-500 uppercase tracking-[0.2em]">Statut du Socket</p>
                    <div className="flex items-center justify-between">
                      <span className="text-sm font-bold text-slate-300">WebSocket</span>
                      <Badge className={isConnected ? "bg-emerald-500/10 text-emerald-400 border-emerald-500/20" : "bg-red-500/10 text-red-400 border-red-500/20"}>
                        {isConnected ? "ACTIVE" : "INACTIVE"}
                      </Badge>
                    </div>
                  </div>

                  <div className="p-5 bg-black/20 rounded-2xl border border-white/5 space-y-3">
                    <p className="text-[10px] font-black text-slate-500 uppercase tracking-[0.2em]">État Actuel</p>
                    <div className="grid grid-cols-2 gap-4">
                      <div className="space-y-1">
                        <span className="text-[10px] font-bold text-slate-600 block">ÉTAPE</span>
                        <span className="text-xl font-black text-white">{currentStepIndex + 1}</span>
                      </div>
                      <div className="space-y-1">
                        <span className="text-[10px] font-bold text-slate-600 block">TOTAL</span>
                        <span className="text-xl font-black text-white">{steps.length}</span>
                      </div>
                    </div>
                  </div>
                </div>

                <div className="pt-4 border-t border-white/5">
                  <p className="text-[10px] font-black text-slate-500 uppercase tracking-[0.2em] mb-4">Données de l'étape</p>
                  <ScrollArea className="h-[200px] w-full bg-black/30 rounded-2xl border border-white/5 p-4">
                    <pre className="text-[11px] text-blue-300/80 font-mono leading-relaxed">
                      {currentStep ? JSON.stringify(currentStep.state, null, 2) : "// Aucune donnée active"}
                    </pre>
                  </ScrollArea>
                </div>
              </CardContent>
            </Card>

            <div className="p-8 bg-gradient-to-br from-blue-600/10 to-emerald-600/10 rounded-3xl border border-white/5 backdrop-blur-xl relative overflow-hidden group">
              <div className="absolute top-0 right-0 p-4 opacity-10 group-hover:opacity-20 transition-opacity">
                <Zap className="w-16 h-16 text-white" />
              </div>
              <h3 className="text-white font-black text-sm uppercase tracking-widest mb-2">Conseil Pro</h3>
              <p className="text-slate-400 text-xs leading-relaxed font-medium">
                Utilisez les visualisations pour comprendre comment les structures de données évoluent à chaque étape de l'algorithme.
              </p>
            </div>
          </div>
        </div>
      </div>
      
      <style>{`
        @keyframes gradient-x {
          0%, 100% { background-position: 0% 50%; }
          50% { background-position: 100% 50%; }
        }
        .animate-gradient-x {
          background-size: 200% 200%;
          animation: gradient-x 15s ease infinite;
        }
      `}</style>
    </div>
  );
};

export default AlgorithmVisualizer;
