package TrabalhoEstruturaDados;

public class q1 {

    public static void main(String[] args) {

        FilaSequencial fila = new FilaSequencial();

        fila.enqueue(10);
        fila.enqueue(20);
        fila.enqueue(30);
        fila.enqueue(40);
        fila.enqueue(50);

        fila.enqueue(60); 

        System.out.println("Removido: " + fila.dequeue());
    }
}

class FilaSequencial {

    private int[] fila = new int[5];
    private int tamanho = 0;

    public void enqueue(int valor) {

        if (tamanho == fila.length) {
            expand();
        }

        fila[tamanho] = valor;
        tamanho++;

        System.out.println("Inserido: " + valor);
    }

    public int dequeue() {

        if (tamanho == 0) {
            System.out.println("Fila vazia!");
            return -1;
        }

        int removido = fila[0];

        for (int i = 0; i < tamanho - 1; i++) {
            fila[i] = fila[i + 1];
        }

        tamanho--;

        return removido;
    }

    private void expand() {

        int[] novaFila = new int[fila.length * 2];

        for (int i = 0; i < fila.length; i++) {
            novaFila[i] = fila[i];
        }

        fila = novaFila;

        System.out.println("Fila expandida para " + fila.length);
    }
}