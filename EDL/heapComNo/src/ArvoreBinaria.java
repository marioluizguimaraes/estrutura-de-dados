// TAD da árvore binária usado por baixo da fila de prioridade.
public interface ArvoreBinaria {

    int size();
    boolean isEmpty();

    No root();
    No parent(No n);
    No filhoEsq(No n);
    No filhoDir(No n);

    No inserir(No pai, int chave, Object valor);
    void removerFolha(No n);
    void troca(No a, No b);
}
