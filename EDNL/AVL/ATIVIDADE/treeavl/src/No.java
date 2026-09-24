public class No {

    protected Object valor;
    protected int chave;
    protected No pai;
    protected No filhoEsquerdo;
    protected No filhoDireito;

    // Usado apenas pelas subclasses (NoAVL), que inicializam os campos com this.
    protected No() {
    }

    public No(int chave) {
        this.chave = chave;
    }

    public No(int chave, Object valor) {
        this.chave = chave;
        this.valor = valor;
    }

    public int getChave() {
        return chave;
    }

    public void setChave(int chave) {
        this.chave = chave;
    }

    public Object getValor() {
        return valor;
    }

    public void setValor(Object valor) {
        this.valor = valor;
    }

    public No getPai() {
        return pai;
    }

    public void setPai(No pai) {
        this.pai = pai;
    }

    public No getFilhoEsquerdo() {
        return filhoEsquerdo;
    }

    public void setFilhoEsquerdo(No filhoEsquerdo) {
        this.filhoEsquerdo = filhoEsquerdo;
    }

    public No getFilhoDireito() {
        return filhoDireito;
    }

    public void setFilhoDireito(No filhoDireito) {
        this.filhoDireito = filhoDireito;
    }

    public boolean isFilhoEsquerdo() {
        return pai != null && pai.getFilhoEsquerdo() == this;
    }

    public boolean isFilhoDireito() {
        return pai != null && pai.getFilhoDireito() == this;
    }

    public boolean isRaiz() {
        return pai == null;
    }

    public boolean isFolha() {
        return filhoEsquerdo == null && filhoDireito == null;
    }

    @Override
    public String toString() {
        return String.valueOf(chave + (valor != null ? " (" + valor + ")" : ""));
    }
}
