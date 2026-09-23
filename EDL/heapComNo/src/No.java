public class No {
    int chave;
    Object valor;
    No pai;
    No esquerda;
    No direita;

    No(int chave, Object valor) {
        this.chave = chave;
        this.valor = valor;
    }

    No(int chave, Object valor, No pai) {
        this.chave = chave;
        this.valor = valor;
        this.pai = pai;
    }
}
