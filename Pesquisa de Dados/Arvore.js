class ArvoreBinaria {
  constructor() {
    this.raiz = null;
  }

  inserir(valor) {
    const novo = new Node(valor);

    if (!this.raiz) {
      this.raiz = novo;
      return;
    }

    let atual = this.raiz;

    while (true) {
      if (valor < atual.valor) {
        if (!atual.esquerda) {
          atual.esquerda = novo;
          return;
        }
        atual = atual.esquerda;
      } else {
        if (!atual.direita) { 
          atual.direita = novo;
          return;
        }
        atual = atual.direita;
      }
    }
  }
}