import { useState } from 'react';
import { ALGORITHMS, type Algorithm } from './data/algorithms';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { ScrollArea } from '@/components/ui/scroll-area';
import { Code2, Info, Timer, Box, ChevronRight, Play, RefreshCw, Terminal } from 'lucide-react';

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
    <div className="min-h-screen bg-teal-50/30 p-4 md:p-8">
      <div className="max-w-7xl mx-auto space-y-8">
        {/* Header */}
        <header className="flex flex-col md:flex-row md:items-center justify-between gap-4 border-b border-teal-100 pb-8">
          <div>
            <h1 className="text-4xl font-bold text-teal-900 tracking-tight">Algo Visualizer</h1>
            <p className="text-teal-600 mt-2 text-lg">Exploration et test des algorithmes implémentés en Java</p>
          </div>
          <div className="flex gap-2">
            <Badge variant="outline" className="bg-white text-teal-700 border-teal-200 px-3 py-1">
              Java 25
            </Badge>
            <Badge variant="outline" className="bg-white text-teal-700 border-teal-200 px-3 py-1">
              React + Vite
            </Badge>
          </div>
        </header>

        <div className="grid grid-cols-1 lg:grid-cols-12 gap-8">
          {/* Sidebar - Algorithm List */}
          <aside className="lg:col-span-3 space-y-4">
            <h2 className="text-sm font-semibold text-teal-900 uppercase tracking-wider px-2">Algorithmes</h2>
            <ScrollArea className="h-[600px] rounded-xl border border-teal-100 bg-white p-2">
              <div className="space-y-1">
                {ALGORITHMS.map((algo) => (
                  <button
                    key={algo.id}
                    onClick={() => handleAlgoChange(algo)}
                    className={`w-full flex items-center justify-between p-3 rounded-lg text-sm transition-all duration-200 ${
                      selectedAlgo.id === algo.id
                        ? 'bg-teal-600 text-white shadow-md'
                        : 'text-teal-700 hover:bg-teal-50'
                    }`}
                  >
                    <span className="font-medium">{algo.name}</span>
                    <ChevronRight className={`w-4 h-4 ${selectedAlgo.id === algo.id ? 'opacity-100' : 'opacity-0'}`} />
                  </button>
                ))}
              </div>
            </ScrollArea>
          </aside>

          {/* Main Content */}
          <main className="lg:col-span-9 space-y-6">
            {/* Algorithm Info Card */}
            <Card className="border-teal-100 shadow-sm overflow-hidden">
              <CardHeader className="bg-teal-600 text-white">
                <div className="flex justify-between items-start">
                  <div>
                    <Badge variant="secondary" className="bg-teal-500/20 text-white border-none mb-2">
                      {selectedAlgo.category}
                    </Badge>
                    <CardTitle className="text-3xl font-bold">{selectedAlgo.name}</CardTitle>
                  </div>
                  <Button 
                    variant="secondary" 
                    className="bg-white text-teal-700 hover:bg-teal-50"
                    onClick={handleTestClick}
                  >
                    <Play className="w-4 h-4 mr-2" />
                    Tester l'Algo
                  </Button>
                </div>
              </CardHeader>
              <CardContent className="p-6">
                <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
                  <div className="md:col-span-2 space-y-4">
                    <div className="flex items-center gap-2 text-teal-900 font-semibold">
                      <Info className="w-5 h-5 text-teal-600" />
                      Description
                    </div>
                    <p className="text-teal-700 leading-relaxed">
                      {selectedAlgo.description}
                    </p>
                  </div>
                  <div className="space-y-4">
                    <div className="flex items-center gap-2 text-teal-900 font-semibold">
                      <Box className="w-5 h-5 text-teal-600" />
                      Complexité
                    </div>
                    <div className="space-y-3">
                      <div className="flex justify-between items-center p-3 bg-teal-50 rounded-lg border border-teal-100">
                        <span className="text-sm text-teal-600 flex items-center gap-2">
                          <Timer className="w-4 h-4" /> Temporelle
                        </span>
                        <code className="text-teal-900 font-bold">{selectedAlgo.complexity.time}</code>
                      </div>
                      <div className="flex justify-between items-center p-3 bg-teal-50 rounded-lg border border-teal-100">
                        <span className="text-sm text-teal-600 flex items-center gap-2">
                          <Box className="w-4 h-4" /> Spatiale
                        </span>
                        <code className="text-teal-900 font-bold">{selectedAlgo.complexity.space}</code>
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
              <TabsList className="grid w-full grid-cols-2 bg-teal-100/50 p-1">
                <TabsTrigger value="pseudo" className="data-[state=active]:bg-white data-[state=active]:text-teal-700">
                  <Code2 className="w-4 h-4 mr-2" /> Pseudo-code
                </TabsTrigger>
                <TabsTrigger value="test" className="data-[state=active]:bg-white data-[state=active]:text-teal-700">
                  <Play className="w-4 h-4 mr-2" /> Playground
                </TabsTrigger>
              </TabsList>
              <TabsContent value="pseudo" className="mt-4">
                <Card className="border-teal-100 shadow-sm">
                  <CardContent className="p-0">
                    <pre className="p-6 bg-teal-950 text-teal-100 rounded-lg overflow-x-auto font-mono text-sm leading-relaxed">
                      <code>{selectedAlgo.pseudoCode}</code>
                    </pre>
                  </CardContent>
                </Card>
              </TabsContent>
              <TabsContent value="test" className="mt-4">
                <Card className="border-teal-100 shadow-sm bg-white overflow-hidden">
                  <div className="p-6 space-y-6">
                    <div className="flex items-center justify-between">
                      <div className="space-y-1">
                        <h3 className="text-xl font-semibold text-teal-900">Console de Simulation</h3>
                        <p className="text-sm text-teal-600">Testez l'algorithme avec des paramètres par défaut</p>
                      </div>
                      <Button 
                        onClick={executeAlgorithm} 
                        disabled={isSimulating}
                        className="bg-teal-600 hover:bg-teal-700 text-white"
                      >
                        {isSimulating ? (
                          <RefreshCw className="w-4 h-4 mr-2 animate-spin" />
                        ) : (
                          <Play className="w-4 h-4 mr-2" />
                        )}
                        Lancer le test
                      </Button>
                    </div>

                    <div className="bg-teal-950 rounded-lg p-4 font-mono text-sm h-[250px] overflow-y-auto space-y-2">
                      <div className="flex items-center gap-2 text-teal-500 mb-2 border-b border-teal-900/50 pb-2">
                        <Terminal className="w-4 h-4" />
                        <span>output_log.txt</span>
                      </div>
                      {logs.length === 0 ? (
                        <div className="text-teal-700 italic">En attente de lancement...</div>
                      ) : (
                        logs.map((log, i) => (
                          <div key={i} className={log.startsWith('✓') ? 'text-emerald-400 font-bold' : 'text-teal-100'}>
                            {log}
                          </div>
                        ))
                      )}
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
