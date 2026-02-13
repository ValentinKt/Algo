import { useState } from 'react';
import { ALGORITHMS, type Algorithm } from './data/algorithms';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { ScrollArea } from '@/components/ui/scroll-area';
import { Code2, Info, Timer, Box, ChevronRight, Play, RefreshCw, Terminal, Sparkles, LayoutDashboard } from 'lucide-react';
import TerminalOutput from './components/TerminalOutput';

function App() {
  const [selectedAlgo, setSelectedAlgo] = useState<Algorithm>(ALGORITHMS[0]);
  const [activeTab, setActiveTab] = useState<string>("pseudo");
  const [isSimulating, setIsSimulating] = useState(false);
  const [logs, setLogs] = useState<string[]>([]);

  const handleAlgoChange = (algo: Algorithm) => {
    setSelectedAlgo(algo);
    setLogs([]);
    setIsSimulating(false);
  };

  const handleTestClick = () => {
    setActiveTab("test");
  };

  const executeAlgorithm = async () => {
    setIsSimulating(true);
    setLogs(prev => [...prev, `> Appel au backend Spring Boot (Java 25)...`]);
    
    try {
      const response = await fetch(`http://localhost:8080/api/algorithms/${selectedAlgo.id}/execute`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          input: [64, 34, 25, 12, 22, 11, 90] // Default input for now
        }),
      });

      if (!response.ok) {
        throw new Error(`Erreur serveur: ${response.status}`);
      }

      const results = await response.json();
      setLogs(results);
    } catch (error) {
      setLogs(prev => [...prev, `❌ Erreur : ${error instanceof Error ? error.message : 'Impossible de contacter le backend'}`]);
      setLogs(prev => [...prev, `💡 Assurez-vous que le backend Spring Boot est lancé sur le port 8080.`]);
    } finally {
      setIsSimulating(false);
    }
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-teal-50 via-white to-emerald-50 p-4 md:p-8">
      <div className="max-w-7xl mx-auto space-y-8">
        {/* Header */}
        <header className="flex flex-col md:flex-row md:items-center justify-between gap-6 border-b border-teal-100 pb-8 animate-in fade-in slide-in-from-top-4 duration-700">
          <div className="space-y-2">
            <div className="flex items-center gap-3">
              <div className="bg-teal-600 p-2 rounded-xl shadow-lg shadow-teal-200">
                <LayoutDashboard className="w-8 h-8 text-white" />
              </div>
              <h1 className="text-4xl font-extrabold text-teal-950 tracking-tight flex items-center gap-3">
                Algo Visualizer
                <Sparkles className="w-6 h-6 text-amber-400 animate-pulse" />
              </h1>
            </div>
            <p className="text-teal-600 text-lg font-medium">
              Exploration interactive et test des algorithmes implémentés en Java 25
            </p>
          </div>
          <div className="flex gap-3">
            <Badge variant="outline" className="bg-white/80 backdrop-blur-sm text-teal-700 border-teal-200 px-4 py-1.5 text-sm font-semibold shadow-sm">
              <span className="w-2 h-2 rounded-full bg-teal-500 mr-2 animate-ping" />
              Java 25 (Spring 4.0.2)
            </Badge>
            <Badge variant="outline" className="bg-white/80 backdrop-blur-sm text-teal-700 border-teal-200 px-4 py-1.5 text-sm font-semibold shadow-sm">
              React 19 + Tailwind
            </Badge>
          </div>
        </header>

        <div className="grid grid-cols-1 lg:grid-cols-12 gap-8">
          {/* Sidebar - Algorithm List */}
          <aside className="lg:col-span-3 space-y-4 animate-in fade-in slide-in-from-left-4 duration-700 delay-200">
            <div className="flex items-center gap-2 px-2">
              <Terminal className="w-4 h-4 text-teal-600" />
              <h2 className="text-xs font-bold text-teal-900 uppercase tracking-[0.2em]">Bibliothèque</h2>
            </div>
            <ScrollArea className="h-[600px] rounded-2xl border border-teal-100 bg-white/50 backdrop-blur-md p-2 shadow-inner">
              <div className="space-y-1.5">
                {ALGORITHMS.map((algo) => (
                  <button
                    key={algo.id}
                    onClick={() => handleAlgoChange(algo)}
                    className={`w-full flex items-center justify-between p-3.5 rounded-xl text-sm transition-all duration-300 group ${
                      selectedAlgo.id === algo.id
                        ? 'bg-teal-600 text-white shadow-lg shadow-teal-200 scale-[1.02]'
                        : 'text-teal-700 hover:bg-white hover:shadow-md hover:scale-[1.01]'
                    }`}
                  >
                    <span className="font-semibold tracking-tight">{algo.name}</span>
                    <ChevronRight className={`w-4 h-4 transition-transform duration-300 ${
                      selectedAlgo.id === algo.id ? 'translate-x-0 opacity-100' : '-translate-x-2 opacity-0 group-hover:opacity-50 group-hover:translate-x-0'
                    }`} />
                  </button>
                ))}
              </div>
            </ScrollArea>
          </aside>

          {/* Main Content */}
          <main className="lg:col-span-9 space-y-6 animate-in fade-in slide-in-from-right-4 duration-700 delay-300">
            {/* Algorithm Info Card */}
            <Card className="border-teal-100 shadow-xl shadow-teal-900/5 overflow-hidden rounded-3xl group">
              <CardHeader className="bg-gradient-to-r from-teal-600 to-emerald-600 text-white p-8 relative overflow-hidden">
                <div className="absolute top-0 right-0 p-8 opacity-10 group-hover:scale-110 transition-transform duration-700">
                  <Code2 className="w-32 h-32" />
                </div>
                <div className="relative z-10 flex flex-col md:flex-row justify-between items-start md:items-center gap-6">
                  <div>
                    <Badge variant="secondary" className="bg-white/20 text-white border-none mb-3 px-3 py-1 backdrop-blur-md">
                      {selectedAlgo.category}
                    </Badge>
                    <CardTitle className="text-4xl font-black tracking-tight drop-shadow-sm">
                      {selectedAlgo.name}
                    </CardTitle>
                  </div>
                  <Button 
                    variant="secondary" 
                    className="bg-white text-teal-700 hover:bg-teal-50 shadow-xl shadow-black/10 px-6 py-6 rounded-2xl font-bold transition-all hover:scale-105 active:scale-95"
                    onClick={handleTestClick}
                  >
                    <Play className="w-5 h-5 mr-2 fill-current" />
                    Tester l'Algo
                  </Button>
                </div>
              </CardHeader>
              <CardContent className="p-8">
                <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
                  <div className="md:col-span-2 space-y-6">
                    <div className="flex items-center gap-3 text-teal-950 font-bold text-lg">
                      <div className="p-2 bg-teal-50 rounded-lg">
                        <Info className="w-5 h-5 text-teal-600" />
                      </div>
                      Description
                    </div>
                    <p className="text-teal-700 leading-relaxed text-lg">
                      {selectedAlgo.description}
                    </p>
                  </div>
                  <div className="space-y-6">
                    <div className="flex items-center gap-3 text-teal-950 font-bold text-lg">
                      <div className="p-2 bg-teal-50 rounded-lg">
                        <Box className="w-5 h-5 text-teal-600" />
                      </div>
                      Complexité
                    </div>
                    <div className="space-y-4">
                      <div className="group/item flex justify-between items-center p-4 bg-teal-50/50 rounded-2xl border border-teal-100 transition-colors hover:bg-teal-50">
                        <span className="text-sm font-semibold text-teal-600 flex items-center gap-3">
                          <Timer className="w-4 h-4" /> Temporelle
                        </span>
                        <code className="text-teal-900 font-black text-base">{selectedAlgo.complexity.time}</code>
                      </div>
                      <div className="group/item flex justify-between items-center p-4 bg-teal-50/50 rounded-2xl border border-teal-100 transition-colors hover:bg-teal-50">
                        <span className="text-sm font-semibold text-teal-600 flex items-center gap-3">
                          <Box className="w-4 h-4" /> Spatiale
                        </span>
                        <code className="text-teal-900 font-black text-base">{selectedAlgo.complexity.space}</code>
                      </div>
                    </div>
                  </div>
                </div>
              </CardContent>
            </Card>

            {/* Implementation Details */}
            <Tabs 
              value={activeTab} 
              onValueChange={setActiveTab} 
              className="w-full"
            >
              <TabsList className="grid w-full grid-cols-2 bg-teal-100/30 p-1.5 rounded-2xl backdrop-blur-sm h-14">
                <TabsTrigger value="pseudo" className="rounded-xl text-base font-bold data-[state=active]:bg-white data-[state=active]:text-teal-700 data-[state=active]:shadow-lg transition-all">
                  <Code2 className="w-5 h-5 mr-2" /> Pseudo-code
                </TabsTrigger>
                <TabsTrigger value="test" className="rounded-xl text-base font-bold data-[state=active]:bg-white data-[state=active]:text-teal-700 data-[state=active]:shadow-lg transition-all">
                  <Play className="w-5 h-5 mr-2" /> Playground
                </TabsTrigger>
              </TabsList>
              
              <TabsContent value="pseudo" className="mt-6 animate-in fade-in zoom-in-95 duration-500">
                <Card className="border-teal-100 shadow-xl shadow-teal-900/5 rounded-3xl overflow-hidden">
                  <CardContent className="p-0">
                    <div className="flex items-center justify-between px-6 py-4 bg-teal-950/95 border-b border-teal-900">
                      <div className="flex gap-1.5">
                        <div className="w-3 h-3 rounded-full bg-rose-500" />
                        <div className="w-3 h-3 rounded-full bg-amber-500" />
                        <div className="w-3 h-3 rounded-full bg-emerald-500" />
                      </div>
                      <span className="text-xs font-mono text-teal-500 uppercase tracking-widest">pseudo_code.txt</span>
                    </div>
                    <pre className="p-8 bg-teal-950 text-teal-50 overflow-x-auto font-mono text-sm leading-relaxed scrollbar-thin scrollbar-thumb-teal-800">
                      <code>{selectedAlgo.pseudoCode}</code>
                    </pre>
                  </CardContent>
                </Card>
              </TabsContent>

              <TabsContent value="test" className="mt-6 animate-in fade-in zoom-in-95 duration-500">
                <Card className="border-teal-100 shadow-xl shadow-teal-900/5 bg-white rounded-3xl overflow-hidden">
                  <div className="p-8 space-y-8">
                    <div className="flex flex-col sm:flex-row items-start sm:items-center justify-between gap-6">
                      <div className="space-y-1">
                        <h3 className="text-2xl font-bold text-teal-950 tracking-tight">Console de Simulation</h3>
                        <p className="text-teal-600 font-medium">Visualisez l'exécution pas à pas de l'algorithme</p>
                      </div>
                      <Button 
                        onClick={executeAlgorithm} 
                        disabled={isSimulating}
                        size="lg"
                        className="bg-teal-600 hover:bg-teal-700 text-white shadow-xl shadow-teal-600/20 px-8 py-7 rounded-2xl font-bold transition-all hover:scale-105 active:scale-95 disabled:opacity-50"
                      >
                        {isSimulating ? (
                          <RefreshCw className="w-5 h-5 mr-3 animate-spin" />
                        ) : (
                          <Play className="w-5 h-5 mr-3 fill-current" />
                        )}
                        {isSimulating ? 'Calcul en cours...' : 'Exécuter maintenant'}
                      </Button>
                    </div>

                    <div className="bg-[#022c22] rounded-3xl p-6 font-mono text-[13px] h-[400px] overflow-y-auto shadow-2xl relative border border-white/5">
                      <div className="flex items-center justify-between text-teal-500 mb-6 border-b border-teal-900/50 pb-4 sticky top-0 bg-[#022c22]/95 backdrop-blur-md z-10">
                        <div className="flex items-center gap-3">
                          <Terminal className="w-5 h-5" />
                          <span className="font-bold tracking-tight">logs@algo-visualizer: ~</span>
                        </div>
                        <div className="flex gap-2">
                          <div className="px-2 py-0.5 rounded bg-teal-900/50 text-[10px] uppercase font-bold tracking-widest text-teal-400">bash</div>
                          <div className="px-2 py-0.5 rounded bg-teal-900/50 text-[10px] uppercase font-bold tracking-widest text-teal-400">utf-8</div>
                        </div>
                      </div>
                      
                      <TerminalOutput logs={logs} />
                    </div>
                  </div>
                </Card>
              </TabsContent>
            </Tabs>
          </main>
        </div>
      </div>
    </div>
  );
}

export default App;
