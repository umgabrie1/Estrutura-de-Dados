import java.util.*;

public class Grafo {

    private Map<String, List<String>> grafo;

        public Grafo() {
            grafo = new HashMap <> ();
    }

        // 1. Adicionar vértice
        public void adicionarVertice(String vertice) {
        if (!grafo.containsKey(vertice)) {
            grafo.put(vertice, new ArrayList <> ());
        }
    }

        // 2. Adicionar aresta direcionada
        public void adicionarAresta(String origem, String destino) {
            adicionarVertice(origem);
        adicionarVertice(destino);
        grafo.get(origem).add(destino);
    }

        // Mostrar lista de adjacência
        public void mostrarGrafo() {
        for (String vertice : grafo.keySet()) {
            System.out.println(vertice + " -> " + grafo.get(vertice));
        }
    }

        // 2. Transformar em não-direcionado
        public void tornarNaoDirecionado() {
        for (String origem : grafo.keySet()) {
            for (String destino : grafo.get(origem)) {
                if (!grafo.get(destino).contains(origem)) {
            grafo.get(destino).add(origem);
                }
            }
        }
    }

        // 3. Mostrar vizinhos
        public void mostrarVizinhos(String vertice) {
        if (grafo.containsKey(vertice)) {
            System.out.println("Vizinhos de " + vertice + ": " + grafo.get(vertice));
        } else {
            System.out.println("Vértice não encontrado.");
        }
    }

        // 4. Verificar ligação
        public boolean existeLigacao(String origem, String destino) {
        return grafo.containsKey(origem) && grafo.get(origem).contains(destino);
    }

        // 5. Remover vértice
        public void removerVertice(String vertice) {
            grafo.remove(vertice);
        for (List<String> lista : grafo.values()) {
            lista.remove(vertice);
        }
    }

            // 6. Contar vértices e arestas
            public void contarVerticesEArestas() {
                int vertices = grafo.size();
            int arestas = 0;

            for (List<String> lista : grafo.values()) {
                arestas += lista.size();
        }

                System.out.println("Vertices: " + vertices);
                System.out.println("Arestas: " + arestas);
    }

                // 7. Vértices sem vizinhos
                public void verticesIsolados() {
        for (String v : grafo.keySet()) {
            if (grafo.get(v).isEmpty()) {
                    System.out.println("Isolado: " + v);
            }
        }
    }

                // 8. Remover aresta
                public void removerAresta(String origem, String destino) {
        if (grafo.containsKey(origem)) {
                    grafo.get(origem).remove(destino);
        }
    }

                // 9. Detectar ciclo (DFS simples)
                public boolean temCiclo() {
                    Set < String > visitados = new HashSet<>();
                        Set<String> pilha = new HashSet<>();

                            for (String vertice : grafo.keySet()) {
            if (dfsCiclo(vertice, visitados, pilha)) {
                return true;
            }
        }
                            return false;
    }

                            private boolean dfsCiclo(String atual, Set<String> visitados, Set<String> pilha) {
        if (pilha.contains(atual)) return true;
                                if (visitados.contains(atual)) return false;

                                visitados.add(atual);
                                pilha.add(atual);

                                for (String vizinho : grafo.get(atual)) {
            if (dfsCiclo(vizinho, visitados, pilha)) {
                return true;
            }
        }

                                pilha.remove(atual);
                                return false;
    }

                                // 10. DFS
                                public void dfs(String inicio) {
                                    Set < String > visitados = new HashSet<>();
                                        dfsRec(inicio, visitados);
                                        System.out.println();
    }

                                        private void dfsRec(String atual, Set<String> visitados) {
        if (!visitados.contains(atual)) {
                                            System.out.print(atual + " ");
                                        visitados.add(atual);

                                        for (String vizinho : grafo.get(atual)) {
                                            dfsRec(vizinho, visitados);
            }
        }
    }

                                        // 11. BFS
                                        public void bfs(String inicio) {
                                            Set < String > visitados = new HashSet<>();
                                                Queue<String> fila = new LinkedList<>();

                                                    fila.add(inicio);
                                                    visitados.add(inicio);

                                                    while (!fila.isEmpty()) {
                                                        String atual = fila.poll();
                                                    System.out.print(atual + " ");

                                                    for (String vizinho : grafo.get(atual)) {
                if (!visitados.contains(vizinho)) {
                                                        visitados.add(vizinho);
                                                    fila.add(vizinho);
                }
            }
        }
                                                    System.out.println();
    }

                                                    // MAIN (exemplo simples)
                                                    public static void main(String[] args) {
                                                        Grafo g = new Grafo();

                                                    g.adicionarAresta("A", "B");
                                                    g.adicionarAresta("A", "C");
                                                    g.adicionarAresta("B", "C");
                                                    g.adicionarAresta("C", "A");

                                                    g.mostrarGrafo();

                                                    g.mostrarVizinhos("A");

        System.out.println("Existe A -> C? " + g.existeLigacao("A", "C"));

                                                    g.contarVerticesEArestas();

                                                    System.out.println("Tem ciclo? " + g.temCiclo());

                                                    System.out.print("DFS: ");
                                                    g.dfs("A");

                                                    System.out.print("BFS: ");
                                                    g.bfs("A");
    }
}