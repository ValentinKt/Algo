import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

export interface AlgorithmStep {
  algorithmId: string;
  stepNumber: number;
  description: string;
  state: Record<string, unknown>;
  type: 'ARRAY' | 'GRID' | 'TREE' | 'GRAPH';
}

export interface StepsComplete {
  algorithmId: string;
  lastStep: number;
}

class WebSocketService {
  private client: Client | null = null;
  private onStepReceived: ((step: AlgorithmStep) => void) | null = null;
  private onStdoutReceived: ((line: string) => void) | null = null;
  private onCompleteReceived: ((completion: StepsComplete) => void) | null = null;

  connect(
    onStep?: (step: AlgorithmStep) => void,
    onStdout?: (line: string) => void,
    onComplete?: (completion: StepsComplete) => void
  ) {
    this.onStepReceived = onStep ?? null;
    this.onStdoutReceived = onStdout ?? null;
    this.onCompleteReceived = onComplete ?? null;
    
    const socket = new SockJS('http://localhost:8080/ws-algo');
    this.client = new Client({
      webSocketFactory: () => socket,
      debug: (str) => console.log(str),
      onConnect: () => {
        console.log('Connected to WebSocket');
        if (this.onStepReceived) {
          this.client?.subscribe('/topic/steps', (message) => {
            if (this.onStepReceived) {
              this.onStepReceived(JSON.parse(message.body));
            }
          });
        }
        if (this.onStdoutReceived) {
          this.client?.subscribe('/topic/stdout', (message) => {
            if (this.onStdoutReceived) {
              this.onStdoutReceived(message.body);
            }
          });
        }
        if (this.onCompleteReceived) {
          this.client?.subscribe('/topic/steps-complete', (message) => {
            if (this.onCompleteReceived) {
              this.onCompleteReceived(JSON.parse(message.body));
            }
          });
        }
      },
      onStompError: (frame) => {
        console.error('Broker reported error: ' + frame.headers['message']);
        console.error('Additional details: ' + frame.body);
      },
    });

    this.client.activate();
  }

  disconnect() {
    if (this.client) {
      this.client.deactivate();
    }
    this.onStepReceived = null;
    this.onStdoutReceived = null;
    this.onCompleteReceived = null;
  }
}

export const webSocketService = new WebSocketService();
