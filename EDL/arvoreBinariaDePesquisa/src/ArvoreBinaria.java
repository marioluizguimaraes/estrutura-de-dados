import java.util.Iterator;

// TAD da árvore binária: junta o contrato genérico de árvore com o que é
// específico de binária (filho esquerdo/direito).
public interface ArvoreBinaria {

    // genéricos
    int size();
    boolean isEmpty();
    Iterator<Object> elements();
    Iterator<No> nos();

    // acesso
    No root();
    No parent(No n);
    Iterator<No> children(No n);
    No filhoEsq(No n);
    No filhoDir(No n);

    // consulta
    boolean isInterno(No n);
    boolean isExterno(No n);
    boolean isRoot(No n);
    boolean temEsq(No n);
    boolean temDir(No n);
    int profundidade(No n);
    int altura();

    // atualização
    Object replace(No n, Object novoValor);
}
