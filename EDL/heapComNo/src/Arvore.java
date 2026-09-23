public class Arvore implements ArvoreBinaria {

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

    public No inserir(No pai, int chave, Object valor) {
        No novo = new No(chave, valor, pai);
        if (pai == null) {
            raiz = novo;
        } else if (pai.esquerda == null) {
            pai.esquerda = novo;
        } else {
            pai.direita = novo;
        }
        qtd++;
        return novo;
    }

    // só remove folha de propósito: no heap o único nó que sai da árvore é o último
    public void removerFolha(No n) {
        if (n.esquerda != null || n.direita != null) {
            throw new IllegalStateException("Só é possível remover uma folha");
        }
        if (n == raiz) {
            raiz = null;
        } else if (n == n.pai.esquerda) {
            n.pai.esquerda = null;
        } else {
            n.pai.direita = null;
        }
        qtd--;
    }

    public void troca(No a, No b) {
        int chaveTmp = a.chave;
        Object valorTmp = a.valor;

        a.chave = b.chave;
        a.valor = b.valor;
        b.chave = chaveTmp;
        b.valor = valorTmp;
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

        int largura = larguraColuna(raiz) + 2;
        for (String[] linha : matriz) {
            StringBuilder sb = new StringBuilder();
            for (String celula : linha) {
                sb.append(alinhar(celula, largura));
            }
            System.out.println(sb.toString());
        }
    }

    private int altura() {
        return alturaDe(raiz);
    }

    private int alturaDe(No n) {
        if (n == null) {
            return -1;
        }
        return 1 + Math.max(alturaDe(n.esquerda), alturaDe(n.direita));
    }

    private int profundidade(No n) {
        if (n == raiz) {
            return 0;
        }
        return 1 + profundidade(n.pai);
    }

    private void posicionar(No n, String[][] matriz, int[] coluna) {
        if (n == null) {
            return;
        }
        posicionar(n.esquerda, matriz, coluna);
        matriz[profundidade(n)][coluna[0]++] = String.valueOf(n.chave);
        posicionar(n.direita, matriz, coluna);
    }

    private int larguraColuna(No n) {
        if (n == null) {
            return 0;
        }
        int aqui = String.valueOf(n.chave).length();
        return Math.max(aqui, Math.max(larguraColuna(n.esquerda), larguraColuna(n.direita)));
    }

    private String alinhar(String texto, int largura) {
        StringBuilder sb = new StringBuilder(texto);
        while (sb.length() < largura) {
            sb.append(' ');
        }
        return sb.toString();
    }
}
