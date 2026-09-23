public class FilaPrioridade {

    private Arvore arvore;
    private No ultimo;

    public FilaPrioridade() {
        arvore = new Arvore();
        ultimo = null;
    }

    public int size() {
        return arvore.size();
    }

    public boolean isEmpty() {
        return arvore.isEmpty();
    }

    public No min() {
        if (isEmpty()) {
            throw new IllegalStateException("A fila de prioridade está vazia.");
        }
        return arvore.root();
    }

    public void mostrar() {
        arvore.mostrar();
    }

    public void insert(int chave, Object valor) {
        No pai = null;
        if (!isEmpty()) {
            pai = proximoLocal();
        }

        ultimo = arvore.inserir(pai, chave, valor);
        upHeap(ultimo);
    }

    public Object removeMin() {
        if (isEmpty()) {
            throw new IllegalStateException("A fila de prioridade está vazia.");
        }

        No raiz = arvore.root();
        Object menor = raiz.valor;

        arvore.troca(ultimo, raiz);

        No saindo = ultimo;
        ultimo = ultimoAnterior(saindo);
        arvore.removerFolha(saindo);

        if (!arvore.isEmpty()) {
            downHeap(arvore.root());
        }

        return menor;
    }


    private No proximoLocal() {
        return subindoPelaEsquerda(ultimo);
    }

    private No subindoPelaEsquerda(No n) {
        No pai = arvore.parent(n);

        if (pai == null) {
            return descePelaEsquerda(arvore.root());
        }

        if (n == arvore.filhoEsq(pai)) {
            No irmao = arvore.filhoDir(pai);
            if (irmao == null) {
                return pai;
            }
            return descePelaEsquerda(irmao);
        }

        return subindoPelaEsquerda(pai);
    }

    private No descePelaEsquerda(No n) {
        while (arvore.filhoEsq(n) != null) {
            n = arvore.filhoEsq(n);
        }
        return n;
    }

    private No ultimoAnterior(No n) {
        No pai = arvore.parent(n);

        if (pai == null) {
            return descePelaDireita(arvore.root());
        }

        if (n == arvore.filhoDir(pai)) {
            No irmao = arvore.filhoEsq(pai);
            if (irmao == null) {
                return pai;
            }
            return descePelaDireita(irmao);
        }

        return ultimoAnterior(pai);
    }

    private No descePelaDireita(No n) {
        while (arvore.filhoDir(n) != null) {
            n = arvore.filhoDir(n);
        }
        return n;
    }

    private void upHeap(No no) {
        while (arvore.parent(no) != null && no.chave < arvore.parent(no).chave) {
            No pai = arvore.parent(no);
            arvore.troca(no, pai);
            no = pai;
        }
    }

    private void downHeap(No no) {
        while (arvore.filhoEsq(no) != null) {
            No menorFilho = arvore.filhoEsq(no);
            No direita = arvore.filhoDir(no);

            if (direita != null && direita.chave < menorFilho.chave) {
                menorFilho = direita;
            }

            if (no.chave <= menorFilho.chave) {
                break;
            }

            arvore.troca(no, menorFilho);
            no = menorFilho;
        }
    }
}