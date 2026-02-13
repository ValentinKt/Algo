import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

export interface AlgorithmStep {
  algorithmId: string;
  stepNumber: number;
  description: string;
  state: any;
  type: 'ARRAY' | 'GRID' | 'TREE';
}

class WebSocketService {
  private client: Client | null = null;
  private onStepReceived: ((step: AlgorithmStep) => void) | null = null;

  connect(onStep: (step: AlgorithmStep) => void) {
    this.onStepReceived = onStep;
    
    const socket = new SockJS('http://localhost:8080/ws-algo');
    this.client = new Client({
      webSocketFactory: () => socket,
      debug: (str) => console.log(str),
      onConnect: () => {
        console.log('Connected to WebSocket');
        this.client?.subscribe('/topic/steps', (message) => {
          if (this.onStepReceived) {
            this.onStepReceived(JSON.parse(message.body));
          }
        });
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
  }
}

export const webSocketService = new WebSocketService();
