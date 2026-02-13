import React, { useState, useEffect } from 'react';
import { webSocketService, AlgorithmStep } from '../lib/websocket';
import ArrayVisualizer from './ArrayVisualizer';
import GridVisualizer from './GridVisualizer';
import { Card, CardHeader, CardTitle, CardContent } from './ui/card';
import { Button } from './ui/button';
import { ScrollArea } from './ui/scroll-area';
import { Badge } from './ui/badge';
import { Play, RotateCcw, ChevronRight } from 'lucide-react';

const AlgorithmVisualizer: React.FC = () => {
  const [steps, setSteps] = useState<AlgorithmStep[]>([]);
  const [currentStepIndex, setCurrentStepIndex] = useState(-1);
  const [isConnected, setIsConnected] = useState(false);

  useEffect(() => {
    webSocketService.connect((step) => {
      setSteps((prev) => [...prev, step]);
      setCurrentStepIndex((prev) => prev + 1);
    });
    setIsConnected(true);

    return () => {
      webSocketService.disconnect();
    };
  }, []);

  const reset = () => {
    setSteps([]);
    setCurrentStepIndex(-1);
  };

  const currentStep = steps[currentStepIndex];

  return (
    <div className="container mx-auto p-6 space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-3xl font-bold">Visualisation en temps réel</h1>
        <div className="flex gap-2">
          <Badge variant={isConnected ? "default" : "destructive"}>
            {isConnected ? "Connecté" : "Déconnecté"}
          </Badge>
          <Button variant="outline" size="sm" onClick={reset}>
            <RotateCcw className="w-4 h-4 mr-2" />
            Réinitialiser
          </Button>
        </div>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        <Card className="lg:col-span-2">
          <CardHeader>
            <CardTitle>
              {currentStep?.algorithmId || "En attente d'exécution..."}
            </CardTitle>
          </CardHeader>
          <CardContent>
            {!currentStep ? (
              <div className="h-64 flex flex-col items-center justify-center border-2 border-dashed rounded-lg text-muted-foreground">
                <Play className="w-12 h-12 mb-4 opacity-20" />
                <p>Lancez un algorithme depuis le backend ou l'interface</p>
              </div>
            ) : (
              <div className="space-y-4">
                {currentStep.type === 'ARRAY' && (
                  <ArrayVisualizer 
                    array={currentStep.state.array} 
                    comparingIndices={currentStep.state.comparing}
                    swappedIndices={currentStep.state.swapping}
                    currentIndex={currentStep.state.current}
                    left={currentStep.state.left}
                    right={currentStep.state.right}
                    middle={currentStep.state.middle}
                  />
                )}
                {currentStep.type === 'GRID' && (
                  <GridVisualizer 
                    board={currentStep.state.board}
                    n={currentStep.state.n}
                    trying={currentStep.state.trying}
                    placed={currentStep.state.placed}
                    backtrack={currentStep.state.backtrack}
                  />
                )}
                <div className="p-4 bg-muted rounded-lg">
                  <h3 className="font-semibold mb-2 flex items-center">
                    <ChevronRight className="w-4 h-4 mr-1" />
                    Étape {currentStep.stepNumber}
                  </h3>
                  <p className="text-sm">{currentStep.description}</p>
                </div>
              </div>
            )}
          </CardContent>
        </Card>

        <Card>
          <CardHeader>
            <CardTitle>Historique des étapes</CardTitle>
          </CardHeader>
          <CardContent>
            <ScrollArea className="h-[400px] pr-4">
              <div className="space-y-2">
                {steps.map((step, idx) => (
                  <div 
                    key={idx}
                    className={`p-2 rounded text-xs cursor-pointer transition-colors ${
                      idx === currentStepIndex ? 'bg-primary text-primary-foreground' : 'bg-muted hover:bg-accent'
                    }`}
                    onClick={() => setCurrentStepIndex(idx)}
                  >
                    <div className="font-bold">Étape {step.stepNumber}</div>
                    <div className="truncate">{step.description}</div>
                  </div>
                ))}
                {steps.length === 0 && (
                  <p className="text-center text-muted-foreground py-8">
                    Aucune étape enregistrée
                  </p>
                )}
              </div>
            </ScrollArea>
          </CardContent>
        </Card>
      </div>
    </div>
  );
};

export default AlgorithmVisualizer;
