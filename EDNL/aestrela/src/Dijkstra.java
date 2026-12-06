import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Algoritmo de Dijkstra conforme o slide 46 (Grafos 2):
 *
 *   S = {v0}; D[v0] = 0;
 *   para cada v em V - {v0}: D[v] = L(v0, v);
 *   enquanto (S <> V) {
 *       escolha o vértice w em V - S tal que D[w] seja mínimo e congele o antecessor
 *       coloque w em S, isto é, S = S U {w}
 *       para cada v em V - S:
 *           se (D[w] + L(w,v) < D[v]) { D[v] = D[w] + L(w,v); antecessor[v] = w; }
 *   }
 *
 * Adaptação ao labirinto: para assim que a saída escolhida como w entra em S
 * (é a saída mais próxima, pois tem o menor D).
 */
public class Dijkstra {

    private static final int INFINITO = Integer.MAX_VALUE;

    private final Labirinto labirinto;
    private int[] D;
    private boolean[] S;
    private int[] antecessor;
    private int saida;
    private long tempo;

    public Dijkstra(Labirinto labirinto) {
        this.labirinto = labirinto;
    }

    public void executar() {
        long inicio = System.nanoTime();

        int n = labirinto.getTotalVertices();
        int v0 = labirinto.getPartida();
        D = new int[n];
        S = new boolean[n];
        antecessor = new int[n];
        Arrays.fill(D, INFINITO);
        Arrays.fill(antecessor, -1);

        // S = {v0}; D[v0] = 0; D[v] = L(v0, v)  (infinito se não há aresta)
        S[v0] = true;
        D[v0] = 0;
        for (int v : labirinto.vizinhos(v0)) {
            D[v] = labirinto.custo(v0, v);
            antecessor[v] = v0;
        }

        saida = -1;
        while (true) {
            // escolha w em V - S tal que D[w] seja mínimo
            int w = -1;
            for (int v = 0; v < n; v++) {
                if (!S[v] && D[v] != INFINITO && (w == -1 || D[v] < D[w])) {
                    w = v;
                }
            }
            if (w == -1) {
                break; // nenhum vértice alcançável fora de S: não há caminho
            }

            // S = S U {w}
            S[w] = true;
            if (labirinto.ehSaida(w)) {
                saida = w;
                break;
            }

            // para cada v em V - S: se D[w] + L(w,v) < D[v], atualiza D[v] e o antecessor
            for (int v : labirinto.vizinhos(w)) {
                if (!S[v] && D[w] + labirinto.custo(w, v) < D[v]) {
                    D[v] = D[w] + labirinto.custo(w, v);
                    antecessor[v] = w;
                }
            }
        }

        tempo = System.nanoTime() - inicio;
    }

    /** Caminho da partida até a saída, seguindo os antecessores (vazio se não há caminho). */
    public List<Integer> getCaminho() {
        List<Integer> caminho = new ArrayList<>();
        if (saida != -1) {
            for (int v = saida; v != -1; v = antecessor[v]) {
                caminho.add(v);
            }
            Collections.reverse(caminho);
        }
        return caminho;
    }

    public int getCusto() {
        return saida == -1 ? -1 : D[saida];
    }

    public long getTempo() {
        return tempo;
    }
}
