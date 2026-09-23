package Fila;

public class FilaEncadeada implements Fila {

    private No inicio;   // primeiro nó — de onde se desenfileira
    private No fim;      // último nó — onde se enfileira
    private int tamanho;

    public FilaEncadeada() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    @Override
    public int size() {
        return tamanho;
    }

    @Override
    public boolean isEmpty() {
        return tamanho == 0;
    }

    /* Insere um elemento no fim da fila. O(1). */
    @Override
    public void enqueue(Object o) {
        No novo = new No(o, null);

        if (isEmpty()) {
            // fila vazia: o novo nó é ao mesmo tempo início e fim
            inicio = novo;
        } else {
            // liga o antigo último nó ao novo
            fim.setProximo(novo);
        }

        fim = novo;
        tamanho++;
    }

    /* Remove e retorna o elemento do início da fila. O(1). */
    @Override
    public Object dequeue() throws EFilaVazia {
        if (isEmpty()) {
            throw new EFilaVazia("A fila está vazia");
        }

        Object o = inicio.getElemento();
        inicio = inicio.getProximo();
        tamanho--;

        // se a fila ficou vazia, o ponteiro de fim também precisa ser limpo
        if (isEmpty()) {
            fim = null;
        }

        return o;
    }

    /* Retorna o elemento do início sem removê-lo. O(1). */
    @Override
    public Object first() throws EFilaVazia {
        if (isEmpty()) {
            throw new EFilaVazia("A fila está vazia");
        }

        return inicio.getElemento();
    }
}