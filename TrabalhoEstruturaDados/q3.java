package TrabalhoEstruturaDados;

class PilhaSequencial {

    int[] pilha = new int[5];
    int topo = -1;

    public void push(int valor) {

        if (topo == pilha.length - 1) {
            expand();
        }

        topo++;
        pilha[topo] = valor;

        System.out.println("Empilhado: " + valor);
    }

    public void pop() {

        if (topo == -1) {
            System.out.println("Pilha vazia!");
            return;
        }

        System.out.println("Removido: " + pilha[topo]);
        topo--;
    }

    public int peek() {

        if (topo == -1) {
            System.out.println("Pilha vazia!");
            return -1;
        }

        return pilha[topo];
    }

    public boolean isEmpty() {
        return topo == -1;
    }

    private void expand() {

        int[] nova = new int[pilha.length * 2];

        for (int i = 0; i < pilha.length; i++) {
            nova[i] = pilha[i];
        }

        pilha = nova;

        System.out.println("Pilha expandida para " + pilha.length);
    }
}

public class q3 {

    public static void main(String[] args) {

        PilhaSequencial pilha = new PilhaSequencial();

        pilha.push(5);
        pilha.push(10);
        pilha.push(15);

        System.out.println("Topo: " + pilha.peek());

        pilha.pop();

        System.out.println("Está vazia? " + pilha.isEmpty());
    }
}