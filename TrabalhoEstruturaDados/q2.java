package TrabalhoEstruturaDados;
class NoFila {
    int valor;
    int prioridade;
    NoFila prox;

    NoFila(int valor, int prioridade) {
        this.valor = valor;
        this.prioridade = prioridade;
        this.prox = null;
    }
}

class FilaPrioridade {

    NoFila inicio;

    public void enqueue(int valor, int prioridade) {

        NoFila novo = new NoFila(valor, prioridade);

        if (inicio == null || prioridade > inicio.prioridade) {
            novo.prox = inicio;
            inicio = novo;
        } else {

            NoFila atual = inicio;

            while (atual.prox != null && atual.prox.prioridade >= prioridade) {
                atual = atual.prox;
            }

            novo.prox = atual.prox;
            atual.prox = novo;
        }

        System.out.println("Inserido: " + valor + " prioridade: " + prioridade);
    }

    public void dequeue() {

        if (inicio == null) {
            System.out.println("Fila vazia!");
            return;
        }

        System.out.println("Removido: " + inicio.valor);
        inicio = inicio.prox;
    }

    public int count() {

        int contador = 0;
        NoFila atual = inicio;

        while (atual != null) {
            contador++;
            atual = atual.prox;
        }

        return contador;
    }

    public void display() {

        NoFila atual = inicio;

        while (atual != null) {
            System.out.println("Valor: " + atual.valor + " | prioridade: " + atual.prioridade);
            atual = atual.prox;
        }
    }
}

public class q2 {

    public static void main(String[] args) {

        FilaPrioridade fila = new FilaPrioridade();

        fila.enqueue(10, 3);
        fila.enqueue(20, 9);
        fila.enqueue(30, 5);

        System.out.println("\nFila:");
        fila.display();

        fila.dequeue();

        System.out.println("Quantidade: " + fila.count());
    }
}