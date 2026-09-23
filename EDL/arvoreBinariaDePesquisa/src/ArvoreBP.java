import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArvoreBP implements ArvoreBinaria {

    private No raiz;
    private int qtd;

    public boolean isEmpty() {
        return raiz == null;
    }

    public int size() {
        return qtd;
    }

    public No root() {
        if (raiz == null) {
            throw new IllegalStateException("A árvore está vazia");
        }
        return raiz;
    }

    public No parent(No n) {
        return n.pai;
    }

    public No filhoEsq(No n) {
        return n.esquerda;
    }

    public No filhoDir(No n) {
        return n.direita;
    }

    public boolean temEsq(No n) {
        return n.esquerda != null;
    }

    public boolean temDir(No n) {
        return n.direita != null;
    }

    public boolean isRoot(No n) {
        return n == raiz;
    }

    public boolean isInterno(No n) {
        return n.esquerda != null || n.direita != null;
    }

    public boolean isExterno(No n) {
        return n.esquerda == null && n.direita == null;
    }

    public int profundidade(No n) {
        if (n == raiz) {
            return 0;
        }
        return 1 + profundidade(n.pai);
    }

    public int altura() {
        return alturaDe(raiz);
    }

    public int alturaDe(No n) {
        if (n == null) {
            return -1;
        }
        return 1 + Math.max(alturaDe(n.esquerda), alturaDe(n.direita));
    }

    public Object replace(No n, Object novoValor) {
        Object antigo = n.valor;
        n.valor = novoValor;
        return antigo;
    }

    public Iterator<No> children(No n) {
        List<No> filhos = new ArrayList<>();
        if (n.esquerda != null) {
            filhos.add(n.esquerda);
        }
        if (n.direita != null) {
            filhos.add(n.direita);
        }
        return filhos.iterator();
    }

    public Iterator<Object> elements() {
        List<Object> lista = new ArrayList<>();
        coletarValores(raiz, lista);
        return lista.iterator();
    }

    private void coletarValores(No n, List<Object> lista) {
        if (n == null) {
            return;
        }
        coletarValores(n.esquerda, lista);
        lista.add(n.valor);
        coletarValores(n.direita, lista);
    }

    public Iterator<No> nos() {
        List<No> lista = new ArrayList<>();
        coletarNos(raiz, lista);
        return lista.iterator();
    }

    private void coletarNos(No n, List<No> lista) {
        if (n == null) {
            return;
        }
        coletarNos(n.esquerda, lista);
        lista.add(n);
        coletarNos(n.direita, lista);
    }

    public No find(int chave) {
        No atual = raiz;
        while (atual != null) {
            if (chave == atual.chave) {
                return atual;
            }
            atual = chave < atual.chave ? atual.esquerda : atual.direita;
        }
        return null;
    }

    public void insert(int chave, Object valor) {
        if (raiz == null) {
            raiz = new No(chave, valor);
            qtd++;
            return;
        }

        No atual = raiz;
        while (true) {
            if (chave == atual.chave) {
                atual.valor = valor;
                return;
            }
            if (chave < atual.chave) {
                if (atual.esquerda == null) {
                    atual.esquerda = new No(chave, valor, atual);
                    qtd++;
                    return;
                }
                atual = atual.esquerda;
            } else {
                if (atual.direita == null) {
                    atual.direita = new No(chave, valor, atual);
                    qtd++;
                    return;
                }
                atual = atual.direita;
            }
        }
    }

    public boolean remove(int chave) {
        No alvo = find(chave);
        if (alvo == null) {
            return false;
        }

        if (alvo.esquerda != null && alvo.direita != null) {
            No sucessor = alvo.direita;
            while (sucessor.esquerda != null) {
                sucessor = sucessor.esquerda;
            }
            alvo.chave = sucessor.chave;
            alvo.valor = sucessor.valor;
            alvo = sucessor;
        }

        No filho = alvo.esquerda != null ? alvo.esquerda : alvo.direita;
        ligarAoPai(alvo, filho);
        qtd--;
        return true;
    }

    private void ligarAoPai(No removido, No substituto) {
        if (substituto != null) {
            substituto.pai = removido.pai;
        }
        if (removido == raiz) {
            raiz = substituto;
        } else if (removido == removido.pai.esquerda) {
            removido.pai.esquerda = substituto;
        } else {
            removido.pai.direita = substituto;
        }
    }

    public void preOrdem() {
        StringBuilder sb = new StringBuilder();
        preOrdem(raiz, sb);
        System.out.println(sb.toString().trim());
    }

    private void preOrdem(No n, StringBuilder sb) {
        if (n == null) {
            return;
        }
        sb.append(n.chave).append(' ');
        preOrdem(n.esquerda, sb);
        preOrdem(n.direita, sb);
    }

    public void posOrdem() {
        StringBuilder sb = new StringBuilder();
        posOrdem(raiz, sb);
        System.out.println(sb.toString().trim());
    }

    private void posOrdem(No n, StringBuilder sb) {
        if (n == null) {
            return;
        }
        posOrdem(n.esquerda, sb);
        posOrdem(n.direita, sb);
        sb.append(n.chave).append(' ');
    }

    public void emOrdem() {
        StringBuilder sb = new StringBuilder();
        emOrdem(raiz, sb);
        System.out.println(sb.toString().trim());
    }

    private void emOrdem(No n, StringBuilder sb) {
        if (n == null) {
            return;
        }
        emOrdem(n.esquerda, sb);
        sb.append(n.chave).append(' ');
        emOrdem(n.direita, sb);
    }

    public void mostrar() {
        if (raiz == null) {
            System.out.println("(árvore vazia)");
            return;
        }

        int linhas = altura() + 1;
        String[][] matriz = new String[linhas][qtd];
        for (String[] linha : matriz) {
            for (int j = 0; j < linha.length; j++) {
                linha[j] = "";
            }
        }

        posicionar(raiz, matriz, new int[]{0});

        int largura = larguraColuna();
        for (String[] linha : matriz) {
            StringBuilder sb = new StringBuilder();
            for (String celula : linha) {
                sb.append(alinhar(celula, largura));
            }
            System.out.println(sb.toString());
        }
    }

    private void posicionar(No n, String[][] matriz, int[] coluna) {
        if (n == null) {
            return;
        }
        posicionar(n.esquerda, matriz, coluna);
        matriz[profundidade(n)][coluna[0]++] = String.valueOf(n.chave);
        posicionar(n.direita, matriz, coluna);
    }

    private int larguraColuna() {
        int maior = 0;
        for (Iterator<No> it = nos(); it.hasNext(); ) {
            int tam = String.valueOf(it.next().chave).length();
            if (tam > maior) {
                maior = tam;
            }
        }
        return maior + 2;
    }

    private String alinhar(String texto, int largura) {
        StringBuilder sb = new StringBuilder(texto);
        while (sb.length() < largura) {
            sb.append(' ');
        }
        return sb.toString();
    }
}
