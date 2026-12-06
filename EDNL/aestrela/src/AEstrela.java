import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Algoritmo A* conforme os slides 52 e 53 (Grafos 2):
 *
 *   f(n) = g(n) + h(n)
 *     g(n): custo do caminho percorrido da partida até n
 *     h(n): heurística, estimativa de n até o destino (aqui: distância Manhattan)
 *     f(n): custo total estimado passando por n
 *
 *   1) adicione o quadrado inicial à lista aberta
 *   2) repita:
 *      a. procure o quadrado com menor F na lista aberta (quadrado corrente)
 *      b. mova-o para a lista fechada
 *      c. para cada quadrado adjacente ao corrente:
 *         - se não é passável ou está na lista fechada, ignore; senão:
 *         - se não está na lista aberta: adicione, o corrente vira o pai, grave F, G e H
 *         - se já está na lista aberta: se o G por este caminho for menor,
 *           o corrente vira o pai e G e F são recalculados
 *      d. pare quando o alvo for para a lista fechada (caminho achado)
 *         ou quando a lista aberta ficar vazia (não há caminho)
 *   3) salve o caminho: do alvo, vá de pai em pai até o quadrado inicial
 *
 * Adaptação ao labirinto: como pode haver várias saídas, h(n) é a distância
 * Manhattan até a saída mais próxima.
 */
public class AEstrela {

    private final Labirinto labirinto;
    private List<Integer> listaAberta;
    private boolean[] listaFechada;
    private int[] F;
    private int[] G;
    private int[] H;
    private int[] pai;
    private int saida;
    private long tempo;

    public AEstrela(Labirinto labirinto) {
        this.labirinto = labirinto;
    }

    public void executar() {
        long inicio = System.nanoTime();

        int n = labirinto.getTotalVertices();
        listaAberta = new ArrayList<>();
        listaFechada = new boolean[n];
        F = new int[n];
        G = new int[n];
        H = new int[n];
        pai = new int[n];

        // 1) adicione o quadrado inicial à lista aberta
        int inicial = labirinto.getPartida();
        G[inicial] = 0;
        H[inicial] = manhattan(inicial);
        F[inicial] = G[inicial] + H[inicial];
        pai[inicial] = -1;
        listaAberta.add(inicial);

        saida = -1;
        // 2) repita (d.ii: para quando a lista aberta estiver vazia)
        while (!listaAberta.isEmpty()) {
            // a. quadrado com menor F na lista aberta
            int corrente = listaAberta.get(0);
            for (int q : listaAberta) {
                if (F[q] < F[corrente]) {
                    corrente = q;
                }
            }

            // b. mova-o para a lista fechada
            listaAberta.remove(Integer.valueOf(corrente));
            listaFechada[corrente] = true;

            // d.i. o alvo foi para a lista fechada: caminho achado
            if (labirinto.ehSaida(corrente)) {
                saida = corrente;
                break;
            }

            // c. para cada quadrado adjacente (vizinhos() já ignora os não passáveis)
            for (int adj : labirinto.vizinhos(corrente)) {
                if (listaFechada[adj]) {
                    continue;
                }
                int novoG = G[corrente] + labirinto.custo(corrente, adj);
                if (!listaAberta.contains(adj)) {
                    // 1. não está na lista aberta: adiciona, define o pai e grava F, G e H
                    listaAberta.add(adj);
                    pai[adj] = corrente;
                    G[adj] = novoG;
                    H[adj] = manhattan(adj);
                    F[adj] = G[adj] + H[adj];
                } else if (novoG < G[adj]) {
                    // 2. já está na lista aberta e este caminho é melhor: troca o pai e recalcula G e F
                    pai[adj] = corrente;
                    G[adj] = novoG;
                    F[adj] = G[adj] + H[adj];
                }
            }
        }

        tempo = System.nanoTime() - inicio;
    }

    /** h(n): distância Manhattan |linha1 - linha2| + |coluna1 - coluna2| até a saída mais próxima. */
    private int manhattan(int v) {
        int colunas = labirinto.getColunas();
        int menor = Integer.MAX_VALUE;
        for (int s : labirinto.getSaidas()) {
            int distancia = Math.abs(v / colunas - s / colunas) + Math.abs(v % colunas - s % colunas);
            menor = Math.min(menor, distancia);
        }
        return menor;
    }

    /** 3) caminho: do alvo, vá de pai em pai até o quadrado inicial (vazio se não há caminho). */
    public List<Integer> getCaminho() {
        List<Integer> caminho = new ArrayList<>();
        if (saida != -1) {
            for (int v = saida; v != -1; v = pai[v]) {
                caminho.add(v);
            }
            Collections.reverse(caminho);
        }
        return caminho;
    }

    public int getCusto() {
        return saida == -1 ? -1 : G[saida];
    }

    public long getTempo() {
        return tempo;
    }
}
