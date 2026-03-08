package TrabalhoEstruturaDados;

class NoPilha {
    int valor;
    int prioridade;
    NoPilha prox;

    NoPilha(int valor, int prioridade) {
        this.valor = valor;
        this.prioridade = prioridade;
        this.prox = null;
    }
}

class PilhaMonotonica {

    NoPilha topo;

    public void push(int valor, int prioridade) {

        if (topo != null && prioridade < topo.prioridade) {
            System.out.println("Inserção rejeitada! Prioridade menor que a do topo.");
            return;
        }

        NoPilha novo = new NoPilha(valor, prioridade);

        novo.prox = topo;
        topo = novo;

        System.out.println("Inserido: " + valor + " prioridade: " + prioridade);
    }

    public void pop() {

        if (topo == null) {
            System.out.println("Pilha vazia!");
            return;
        }

        System.out.println("Removido: " + topo.valor);
        topo = topo.prox;
    }

    public void peek() {

        if (topo == null) {
            System.out.println("Pilha vazia!");
            return;
        }

        System.out.println("Topo: " + topo.valor + " prioridade: " + topo.prioridade);
    }

    public boolean isEmpty() {
        return topo == null;
    }

    public int count() {

        int contador = 0;
        NoPilha atual = topo;

        while (atual != null) {
            contador++;
            atual = atual.prox;
        }

        return contador;
    }

    public void display() {

        NoPilha atual = topo;

        while (atual != null) {
            System.out.println("Valor: " + atual.valor + " prioridade: " + atual.prioridade);
            atual = atual.prox;
        }
    }
}

public class q4 {

    public static void main(String[] args) {

        PilhaMonotonica pilha = new PilhaMonotonica();

        pilha.push(10, 5); // aceita
        pilha.push(20, 7); // aceita
        pilha.push(30, 4); // rejeita

        System.out.println("\nPilha:");
        pilha.display();

        pilha.pop();

        pilha.peek();
    }
}

    

