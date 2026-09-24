import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArvoreBinariaPesquisa {

    protected No raiz;
    protected int qtd;

    // verifica se a árvore está vazia
    public boolean isEmpty() {
        return raiz == null;
    }

    // retorna a quantidade de nós
    public int size() {
        return qtd;
    }

    // retorna a raiz (erro se a árvore estiver vazia)
    public No root() {
        if (isEmpty()) {
            throw new IllegalStateException("A árvore está vazia");
        }
        return raiz;
    }

    // retorna o pai do nó
    public No pai(No node) {
        return node.getPai();
    }

    // retorna o filho esquerdo do nó
    public No filhoEsq(No node) {
        return node.getFilhoEsquerdo();
    }

    // retorna o filho direito do nó
    public No filhoDir(No node) {
        return node.getFilhoDireito();
    }

    // verifica se o nó tem filho esquerdo
    public boolean temEsq(No node) {
        return node.getFilhoEsquerdo() != null;
    }

    // verifica se o nó tem filho direito
    public boolean temDir(No node) {
        return node.getFilhoDireito() != null;
    }

    // verifica se o nó é a raiz
    public boolean isRaiz(No node) {
        return node == raiz;
    }

    // verifica se o nó tem pelo menos um filho
    public boolean isInterno(No node) {
        return node.getFilhoEsquerdo() != null || node.getFilhoDireito() != null;
    }

    // verifica se o nó não tem filhos (folha)
    public boolean isFolha(No node) {
        return node.getFilhoEsquerdo() == null && node.getFilhoDireito() == null;
    }

    // retorna a profundidade do nó (distância até a raiz)
    public int profundidade(No node) {
        if (node == raiz) {
            return 0;
        }
        return 1 + profundidade(node.getPai());
    }

    // retorna a altura da árvore
    public int altura() {
        return alturaDe(raiz);
    }

    // retorna a altura da subárvore do nó (vazia = -1)
    public int alturaDe(No node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(alturaDe(node.getFilhoEsquerdo()), alturaDe(node.getFilhoDireito()));
    }

    // troca o valor do nó e retorna o valor antigo
    public Object replace(No node, Object novoValor) {
        Object antigo = node.getValor();
        node.setValor(novoValor);
        return antigo;
    }

    // retorna os filhos do nó
    public Iterator<No> filhos(No node) {
        List<No> filhos = new ArrayList<>();
        if (node.getFilhoEsquerdo() != null) {
            filhos.add(node.getFilhoEsquerdo());
        }
        if (node.getFilhoDireito() != null) {
            filhos.add(node.getFilhoDireito());
        }
        return filhos.iterator();
    }

    // retorna os valores de todos os nós em ordem
    public Iterator<Object> elements() {
        List<Object> lista = new ArrayList<>();
        coletarValores(raiz, lista);
        return lista.iterator();
    }

    // adiciona na lista os valores da subárvore em ordem
    private void coletarValores(No node, List<Object> lista) {
        if (node == null) {
            return;
        }
        coletarValores(node.getFilhoEsquerdo(), lista);
        lista.add(node.getValor());
        coletarValores(node.getFilhoDireito(), lista);
    }

    // retorna todos os nós em ordem
    public Iterator<No> nos() {
        List<No> lista = new ArrayList<>();
        coletarNos(raiz, lista);
        return lista.iterator();
    }

    // adiciona na lista os nós da subárvore em ordem
    private void coletarNos(No node, List<No> lista) {
        if (node == null) {
            return;
        }
        coletarNos(node.getFilhoEsquerdo(), lista);
        lista.add(node);
        coletarNos(node.getFilhoDireito(), lista);
    }

    // busca o nó com essa chave (null se não existir)
    public No buscar(int chave) {
        return buscar(raiz, chave);
    }

    // desce recursivamente pela subárvore procurando a chave
    private No buscar(No node, int chave) {
        if (node == null || chave == node.getChave()) {
            return node;
        }
        if (chave < node.getChave()) {
            return buscar(node.getFilhoEsquerdo(), chave);
        }
        return buscar(node.getFilhoDireito(), chave);
    }

    // insere o nó com essa chave (se já existir, atualiza o valor)
    public void insert(int chave, Object valor) {
        if (raiz == null) {
            raiz = new No(chave, valor);
            qtd++;
            return;
        }
        insert(raiz, chave, valor);
    }

    // desce recursivamente até achar a posição vazia e pendura o novo nó ali
    private void insert(No atual, int chave, Object valor) {
        if (chave == atual.getChave()) {
            atual.setValor(valor);
            return;
        }
        if (chave < atual.getChave()) {
            if (atual.getFilhoEsquerdo() == null) {
                atual.setFilhoEsquerdo(new No(chave, valor));
                atual.getFilhoEsquerdo().setPai(atual);
                qtd++;
                return;
            }
            insert(atual.getFilhoEsquerdo(), chave, valor);
        } else {
            if (atual.getFilhoDireito() == null) {
                atual.setFilhoDireito(new No(chave, valor));
                atual.getFilhoDireito().setPai(atual);
                qtd++;
                return;
            }
            insert(atual.getFilhoDireito(), chave, valor);
        }
    }

    // remove o nó com essa chave (false se não existir)
    public boolean remove(int chave) {
        No alvo = buscar(chave);
        if (alvo == null) {
            return false;
        }

        if (alvo.getFilhoEsquerdo() != null && alvo.getFilhoDireito() != null) {
            No sucessor = alvo.getFilhoDireito();
            while (sucessor.getFilhoEsquerdo() != null) {
                sucessor = sucessor.getFilhoEsquerdo();
            }
            alvo.setChave(sucessor.getChave());
            alvo.setValor(sucessor.getValor());
            alvo = sucessor;
        }

        No filho = alvo.getFilhoEsquerdo() != null ? alvo.getFilhoEsquerdo() : alvo.getFilhoDireito();
        ligarAoPai(alvo, filho);
        qtd--;
        return true;
    }

    // coloca o substituto no lugar do nó removido, ligando ao pai dele
    protected void ligarAoPai(No removido, No substituto) {
        if (substituto != null) {
            substituto.setPai(removido.getPai());
        }
        if (removido == raiz) {
            raiz = substituto;
        } else if (removido == removido.getPai().getFilhoEsquerdo()) {
            removido.getPai().setFilhoEsquerdo(substituto);
        } else {
            removido.getPai().setFilhoDireito(substituto);
        }
    }

    // imprime as chaves em pré-ordem
    public void preOrdem() {
        StringBuilder sb = new StringBuilder();
        preOrdem(raiz, sb);
        System.out.println(sb.toString().trim());
    }

    // percorre a subárvore em pré-ordem
    private void preOrdem(No node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        sb.append(node.getChave()).append(' ');
        preOrdem(node.getFilhoEsquerdo(), sb);
        preOrdem(node.getFilhoDireito(), sb);
    }

    // imprime as chaves em pós-ordem
    public void posOrdem() {
        StringBuilder sb = new StringBuilder();
        posOrdem(raiz, sb);
        System.out.println(sb.toString().trim());
    }

    // percorre a subárvore em pós-ordem
    private void posOrdem(No node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        posOrdem(node.getFilhoEsquerdo(), sb);
        posOrdem(node.getFilhoDireito(), sb);
        sb.append(node.getChave()).append(' ');
    }

    // imprime as chaves em ordem
    public void emOrdem() {
        StringBuilder sb = new StringBuilder();
        emOrdem(raiz, sb);
        System.out.println(sb.toString().trim());
    }

    // percorre a subárvore em ordem
    private void emOrdem(No node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        emOrdem(node.getFilhoEsquerdo(), sb);
        sb.append(node.getChave()).append(' ');
        emOrdem(node.getFilhoDireito(), sb);
    }

    // imprime a árvore: cada linha é um nível e cada coluna a posição do nó em ordem
    // usa o toString do nó, então na AVL aparece "chave [fb]"
    public void mostrar() {
        if (raiz == null) {
            System.out.println("(árvore vazia)");
            return;
        }

        String[][] matriz = new String[altura() + 1][qtd];
        posicionar(raiz, 0, matriz, new int[]{0});

        int largura = 0;
        for (Iterator<No> it = nos(); it.hasNext(); ) {
            largura = Math.max(largura, it.next().toString().length());
        }
        largura += 2;

        for (String[] linha : matriz) {
            StringBuilder sb = new StringBuilder();
            for (String celula : linha) {
                sb.append(String.format("%-" + largura + "s", celula == null ? "" : celula));
            }
            System.out.println(sb.toString().stripTrailing());
        }
    }

    // coloca cada nó da subárvore na matriz: linha = nível, coluna = ordem do percurso em ordem
    private void posicionar(No node, int nivel, String[][] matriz, int[] coluna) {
        if (node == null) {
            return;
        }
        posicionar(node.getFilhoEsquerdo(), nivel + 1, matriz, coluna);
        matriz[nivel][coluna[0]++] = node.toString();
        posicionar(node.getFilhoDireito(), nivel + 1, matriz, coluna);
    }
}
