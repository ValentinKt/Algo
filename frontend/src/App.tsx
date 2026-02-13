import { useState } from 'react';
import { ALGORITHMS, type Algorithm } from './data/algorithms';
import { Card } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { ScrollArea } from '@/components/ui/scroll-area';
import { 
  Code2, Timer, Box, ChevronRight, Play, RefreshCw, 
  Terminal, Sparkles, Search, Menu, 
  Settings2, Database, Share2, Cpu, History
} from 'lucide-react';
import TerminalOutput from './components/TerminalOutput';
import MermaidDiagram from './components/MermaidDiagram';
import { toast } from "sonner";
import {
  Sheet,
  SheetContent,
  SheetDescription,
  SheetHeader,
  SheetTitle,
  SheetTrigger,
} from "@/components/ui/sheet";
import {
  Tooltip,
  TooltipContent,
  TooltipProvider,
  TooltipTrigger,
} from "@/components/ui/tooltip";
import { Separator } from "@/components/ui/separator";

function App() {
  const [selectedAlgo, setSelectedAlgo] = useState<Algorithm>(ALGORITHMS[0]);
  const [activeTab, setActiveTab] = useState<string>("pseudo");
  const [isSimulating, setIsSimulating] = useState(false);
  const [logs, setLogs] = useState<string[]>([]);
  const [searchQuery, setSearchQuery] = useState("");

  const filteredAlgorithms = ALGORITHMS.filter(algo => 
    algo.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
    algo.category.toLowerCase().includes(searchQuery.toLowerCase())
  );

  const handleAlgoChange = (algo: Algorithm) => {
    setSelectedAlgo(algo);
    setLogs([]);
    setIsSimulating(false);
    toast.info(`Chargement de l'algorithme : ${algo.name}`);
  };

  const executeAlgorithm = async () => {
    setIsSimulating(true);
    setLogs([]); // Reset logs for new execution
    const startTime = Date.now();
    
    toast.promise(
      async () => {
        const response = await fetch(`http://localhost:8080/api/algorithms/${selectedAlgo.id}/execute`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ input: [64, 34, 25, 12, 22, 11, 90] }),
        });

        if (!response.ok) throw new Error(`Erreur serveur: ${response.status}`);
        const results = await response.json();
        setLogs(results);
        return results;
      },
      {
        loading: 'Exécution de l\'algorithme en cours...',
        success: () => {
          const duration = Date.now() - startTime;
          return `Exécution terminée en ${duration}ms !`;
        },
        error: 'Erreur lors de l\'exécution.',
      }
    );
    
    setIsSimulating(false);
  };

  return (
    <TooltipProvider>
      <div className="min-h-screen bg-[#fafafa] dark:bg-zinc-950 font-sans selection:bg-teal-100 selection:text-teal-900">
      {/* Top Navigation */}
      <nav className="sticky top-0 z-50 w-full border-b bg-white/80 backdrop-blur-xl dark:bg-zinc-950/80">
        <div className="max-w-screen-2xl mx-auto flex h-16 items-center justify-between px-6">
          <div className="flex items-center gap-6">
            <div className="flex items-center gap-3 group">
              <div className="bg-teal-600 p-2 rounded-xl shadow-lg shadow-teal-200 group-hover:rotate-12 transition-transform duration-300">
                <Cpu className="w-6 h-6 text-white" />
              </div>
              <span className="text-xl font-bold tracking-tight text-zinc-900 dark:text-zinc-50">
                AlgoLab <span className="text-teal-600">Pro</span>
              </span>
            </div>
            <Separator orientation="vertical" className="h-6" />
            <div className="hidden md:flex items-center gap-4">
              <Badge variant="secondary" className="bg-teal-50 text-teal-700 hover:bg-teal-100 border-none px-3 py-1 font-medium">
                Java 25 (Spring 4.0.2)
              </Badge>
              <Badge variant="outline" className="text-zinc-500 font-medium">
                v1.0.0
              </Badge>
            </div>
          </div>

          <div className="flex items-center gap-3">
            <div className="relative hidden sm:block">
              <Search className="absolute left-3 top-1/2 h-4 w-4 -translate-y-1/2 text-zinc-400" />
              <input
                type="text"
                placeholder="Rechercher un algo..."
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
                className="h-10 w-64 rounded-full border border-zinc-200 bg-zinc-50 pl-10 pr-4 text-sm transition-all focus:w-80 focus:border-teal-500 focus:outline-none focus:ring-4 focus:ring-teal-500/10"
              />
            </div>
            <Tooltip>
              <TooltipTrigger asChild>
                <Button variant="ghost" size="icon" className="rounded-full">
                  <Settings2 className="h-5 w-5 text-zinc-500" />
                </Button>
              </TooltipTrigger>
              <TooltipContent>Paramètres</TooltipContent>
            </Tooltip>
            <Tooltip>
              <TooltipTrigger asChild>
                <Button variant="ghost" size="icon" className="rounded-full">
                  <Share2 className="h-5 w-5 text-zinc-500" />
                </Button>
              </TooltipTrigger>
              <TooltipContent>Partager</TooltipContent>
            </Tooltip>
          </div>
        </div>
      </nav>

      <div className="max-w-screen-2xl mx-auto grid grid-cols-1 lg:grid-cols-[280px_1fr] min-h-[calc(100-4rem)]">
        {/* Sidebar */}
        <aside className="hidden lg:flex flex-col border-r bg-zinc-50/50 p-6 space-y-8">
          <div className="space-y-4">
            <div className="flex items-center justify-between px-2">
              <h2 className="text-xs font-bold text-zinc-400 uppercase tracking-widest">Algorithmes</h2>
              <Badge className="bg-zinc-200 text-zinc-700 hover:bg-zinc-200 border-none">{filteredAlgorithms.length}</Badge>
            </div>
            <ScrollArea className="h-[calc(100vh-200px)]">
              <div className="space-y-1.5 pr-4">
                {filteredAlgorithms.map((algo) => (
                  <button
                    key={algo.id}
                    onClick={() => handleAlgoChange(algo)}
                    className={`w-full group flex items-center gap-3 p-3 rounded-xl text-sm font-medium transition-all duration-200 ${
                      selectedAlgo.id === algo.id
                        ? 'bg-white text-teal-700 shadow-sm ring-1 ring-zinc-200'
                        : 'text-zinc-600 hover:bg-white hover:shadow-sm'
                    }`}
                  >
                    <div className={`h-2 w-2 rounded-full transition-all ${
                      selectedAlgo.id === algo.id ? 'bg-teal-500 scale-125' : 'bg-zinc-300 group-hover:bg-zinc-400'
                    }`} />
                    {algo.name}
                    <ChevronRight className={`ml-auto h-4 w-4 transition-transform duration-200 ${
                      selectedAlgo.id === algo.id ? 'translate-x-0 opacity-100' : '-translate-x-2 opacity-0'
                    }`} />
                  </button>
                ))}
              </div>
            </ScrollArea>
          </div>
        </aside>

        {/* Mobile Nav Trigger */}
        <div className="lg:hidden p-4 border-b bg-white">
          <Sheet>
            <SheetTrigger asChild>
              <Button variant="outline" className="w-full justify-start gap-2 rounded-xl">
                <Menu className="h-4 w-4" />
                Menu des algorithmes
              </Button>
            </SheetTrigger>
            <SheetContent side="left" className="w-[300px] p-0">
              <div className="p-6 border-b">
                <SheetHeader>
                  <SheetTitle>Algorithmes</SheetTitle>
                  <SheetDescription>Sélectionnez un algorithme à visualiser</SheetDescription>
                </SheetHeader>
              </div>
              <ScrollArea className="h-[calc(100vh-100px)] p-4">
                <div className="space-y-1.5">
                  {ALGORITHMS.map((algo) => (
                    <button
                      key={algo.id}
                      onClick={() => handleAlgoChange(algo)}
                      className={`w-full flex items-center gap-3 p-3 rounded-xl text-sm font-medium transition-all ${
                        selectedAlgo.id === algo.id ? 'bg-teal-50 text-teal-700' : 'text-zinc-600'
                      }`}
                    >
                      {algo.name}
                    </button>
                  ))}
                </div>
              </ScrollArea>
            </SheetContent>
          </Sheet>
        </div>

        {/* Main Content */}
        <main className="p-6 lg:p-10 space-y-8 overflow-y-auto">
          {/* Hero Section */}
          <div className="flex flex-col md:flex-row justify-between items-start md:items-end gap-6">
            <div className="space-y-3">
              <div className="flex items-center gap-2">
                <Badge className="bg-teal-600/10 text-teal-700 hover:bg-teal-600/10 border-none font-bold uppercase tracking-widest text-[10px]">
                  {selectedAlgo.category}
                </Badge>
                <span className="text-zinc-300">•</span>
                <div className="flex items-center gap-1 text-zinc-400 text-xs">
                  <History className="h-3 w-3" /> Dernière mise à jour : Java 25
                </div>
              </div>
              <h1 className="text-5xl font-black tracking-tighter text-zinc-900 leading-none">
                {selectedAlgo.name}
              </h1>
              <p className="text-zinc-500 text-lg max-w-2xl font-medium leading-relaxed">
                {selectedAlgo.description}
              </p>
            </div>
            <div className="flex items-center gap-3">
              <Button 
                onClick={executeAlgorithm}
                disabled={isSimulating}
                className="h-14 px-8 rounded-2xl bg-teal-600 hover:bg-teal-700 text-white shadow-xl shadow-teal-600/20 font-bold text-lg transition-all hover:scale-[1.02] active:scale-95"
              >
                {isSimulating ? (
                  <RefreshCw className="mr-3 h-5 w-5 animate-spin" />
                ) : (
                  <Play className="mr-3 h-5 w-5 fill-current" />
                )}
                Visualiser
              </Button>
            </div>
          </div>

          <div className="grid grid-cols-1 xl:grid-cols-3 gap-8">
            <div className="xl:col-span-2 space-y-8">
              {/* Flow Diagram Section */}
              <div className="space-y-4">
                <div className="flex items-center gap-2">
                  <div className="bg-teal-100 p-2 rounded-lg">
                    <Share2 className="w-4 h-4 text-teal-700" />
                  </div>
                  <h3 className="text-sm font-bold text-zinc-900 dark:text-zinc-100 uppercase tracking-wider">Flux Logique</h3>
                </div>
                <Card className="h-[600px] border-zinc-200/60 shadow-sm overflow-hidden bg-white/50 backdrop-blur-sm">
                  {selectedAlgo.mermaid ? (
                    <MermaidDiagram chart={selectedAlgo.mermaid} />
                  ) : (
                    <div className="flex flex-col items-center justify-center h-full text-zinc-400 gap-4">
                      <Share2 className="w-12 h-12 opacity-20" />
                      <p className="text-sm font-medium">Aucun diagramme de flux disponible</p>
                    </div>
                  )}
                </Card>
              </div>

              {/* Complexities Grid */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <Card className="border-none bg-white shadow-sm ring-1 ring-zinc-200/60 rounded-3xl p-6">
                  <div className="flex items-center gap-4">
                    <div className="h-12 w-12 rounded-2xl bg-amber-50 flex items-center justify-center">
                      <Timer className="h-6 w-6 text-amber-600" />
                    </div>
                    <div>
                      <p className="text-xs font-bold text-zinc-400 uppercase tracking-widest">Complexité Temporelle</p>
                      <p className="text-2xl font-black text-zinc-900">{selectedAlgo.complexity.time}</p>
                    </div>
                  </div>
                </Card>
                <Card className="border-none bg-white shadow-sm ring-1 ring-zinc-200/60 rounded-3xl p-6">
                  <div className="flex items-center gap-4">
                    <div className="h-12 w-12 rounded-2xl bg-blue-50 flex items-center justify-center">
                      <Box className="h-6 w-6 text-blue-600" />
                    </div>
                    <div>
                      <p className="text-xs font-bold text-zinc-400 uppercase tracking-widest">Complexité Spatiale</p>
                      <p className="text-2xl font-black text-zinc-900">{selectedAlgo.complexity.space}</p>
                    </div>
                  </div>
                </Card>
              </div>

              {/* Tabs Section */}
              <Tabs value={activeTab} onValueChange={setActiveTab} className="w-full">
                <TabsList className="bg-zinc-100/50 p-1 rounded-2xl h-14 border mb-6">
                  <TabsTrigger value="pseudo" className="rounded-xl text-sm font-bold data-[state=active]:bg-white data-[state=active]:text-teal-700 data-[state=active]:shadow-sm px-8 transition-all">
                    <Code2 className="h-4 w-4 mr-2" /> Pseudo-code
                  </TabsTrigger>
                  <TabsTrigger value="test" className="rounded-xl text-sm font-bold data-[state=active]:bg-white data-[state=active]:text-teal-700 data-[state=active]:shadow-sm px-8 transition-all">
                    <Terminal className="h-4 w-4 mr-2" /> Playground
                  </TabsTrigger>
                </TabsList>
                
                <TabsContent value="pseudo" className="animate-in fade-in slide-in-from-bottom-2 duration-500">
                  <div className="rounded-3xl border border-zinc-200 bg-[#0d1117] overflow-hidden shadow-2xl">
                    <div className="flex items-center justify-between px-6 py-4 border-b border-zinc-800 bg-zinc-900/50">
                      <div className="flex items-center gap-2">
                        <div className="flex gap-1.5">
                          <div className="h-3 w-3 rounded-full bg-rose-500/80" />
                          <div className="h-3 w-3 rounded-full bg-amber-500/80" />
                          <div className="h-3 w-3 rounded-full bg-emerald-500/80" />
                        </div>
                        <Separator orientation="vertical" className="h-4 mx-2 bg-zinc-800" />
                        <span className="text-[10px] font-bold text-zinc-500 uppercase tracking-[0.2em]">logic.java</span>
                      </div>
                    </div>
                    <pre className="p-8 text-sm font-mono leading-relaxed text-zinc-300 overflow-x-auto scrollbar-thin scrollbar-thumb-zinc-800">
                      <code>{selectedAlgo.pseudoCode}</code>
                    </pre>
                  </div>
                </TabsContent>

                <TabsContent value="test" className="animate-in fade-in slide-in-from-bottom-2 duration-500 h-[600px]">
                  <div className="rounded-3xl border border-zinc-200 bg-[#0f172a] overflow-hidden shadow-2xl h-full flex flex-col">
                    <div className="flex items-center justify-between px-6 py-4 border-b border-slate-800 bg-slate-900/50 backdrop-blur-md shrink-0">
                      <div className="flex items-center gap-3">
                        <div className="h-8 w-8 rounded-lg bg-blue-500/20 flex items-center justify-center">
                          <Terminal className="h-4 w-4 text-blue-400" />
                        </div>
                        <span className="text-xs font-bold text-slate-400 uppercase tracking-widest">stdout</span>
                      </div>
                      <div className="flex items-center gap-3">
                        <div className="flex items-center gap-2 px-3 py-1 rounded-full bg-slate-800/50 border border-slate-700/50">
                          <div className="h-1.5 w-1.5 rounded-full bg-emerald-500 animate-pulse" />
                          <span className="text-[10px] font-bold text-emerald-500/80 uppercase tracking-widest">Connected</span>
                        </div>
                      </div>
                    </div>
                    <div className="flex-1 p-8 overflow-hidden">
                      <TerminalOutput logs={logs} onClear={() => setLogs([])} />
                    </div>
                  </div>
                </TabsContent>
              </Tabs>
            </div>

            {/* Sidebar Stats */}
            <div className="space-y-6">
              <Card className="border-none bg-gradient-to-br from-teal-600 to-emerald-700 text-white rounded-3xl p-8 shadow-xl shadow-teal-900/20 relative overflow-hidden group">
                <Sparkles className="absolute -top-4 -right-4 h-32 w-32 opacity-10 group-hover:scale-125 transition-transform duration-700" />
                <div className="relative z-10 space-y-6">
                  <h3 className="text-2xl font-black tracking-tight leading-none">Statistiques de Simulation</h3>
                  <div className="space-y-4">
                    <div className="flex justify-between items-center py-3 border-b border-white/10">
                      <span className="text-teal-100 text-sm font-medium">Appels API</span>
                      <span className="font-black text-xl">124</span>
                    </div>
                    <div className="flex justify-between items-center py-3 border-b border-white/10">
                      <span className="text-teal-100 text-sm font-medium">Réussite</span>
                      <span className="font-black text-xl text-emerald-300">98.2%</span>
                    </div>
                    <div className="flex justify-between items-center py-3">
                      <span className="text-teal-100 text-sm font-medium">Temps moyen</span>
                      <span className="font-black text-xl">42ms</span>
                    </div>
                  </div>
                  <Button className="w-full h-12 rounded-xl bg-white text-teal-700 hover:bg-teal-50 font-bold border-none shadow-lg">
                    Voir le rapport détaillé
                  </Button>
                </div>
              </Card>

              <Card className="border-none bg-white shadow-sm ring-1 ring-zinc-200/60 rounded-3xl p-8 space-y-6">
                <h3 className="text-lg font-black tracking-tight text-zinc-900">Ressources Java 25</h3>
                <div className="space-y-3">
                  <a href="#" className="group flex items-center gap-3 p-3 rounded-2xl hover:bg-zinc-50 transition-colors border border-transparent hover:border-zinc-100">
                    <div className="h-10 w-10 rounded-xl bg-zinc-100 flex items-center justify-center group-hover:bg-teal-50 transition-colors">
                      <Database className="h-5 w-5 text-zinc-500 group-hover:text-teal-600" />
                    </div>
                    <div className="flex flex-col">
                      <span className="text-sm font-bold text-zinc-900">Documentation API</span>
                      <span className="text-[10px] text-zinc-400 font-bold uppercase tracking-widest">Swagger / OpenAPI</span>
                    </div>
                  </a>
                  <a href="#" className="group flex items-center gap-3 p-3 rounded-2xl hover:bg-zinc-50 transition-colors border border-transparent hover:border-zinc-100">
                    <div className="h-10 w-10 rounded-xl bg-zinc-100 flex items-center justify-center group-hover:bg-teal-50 transition-colors">
                      <Code2 className="h-5 w-5 text-zinc-500 group-hover:text-teal-600" />
                    </div>
                    <div className="flex flex-col">
                      <span className="text-sm font-bold text-zinc-900">Source GitHub</span>
                      <span className="text-[10px] text-zinc-400 font-bold uppercase tracking-widest">Version Open Source</span>
                    </div>
                  </a>
                </div>
              </Card>
            </div>
          </div>
        </main>
      </div>
      </div>
    </TooltipProvider>
  );
}

export default App;
