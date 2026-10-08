public class RNnode {

    protected int valor;
    protected String cor; //"rubro" ou "negro"
    protected RNnode pai;
    protected RNnode filhoEsquerda;
    protected RNnode filhoDireita;

    protected RNnode() {
    }

    public RNnode(int valor) {
        this.valor = valor;
    }

    public RNnode(int valor, String cor) {
        this.valor = valor;
        this.cor = cor;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public RNnode getPai() {
        return pai;
    }

    public void setPai(RNnode pai) {
        this.pai = pai;
    }

    public RNnode getFilhoEsquerda() {
        return filhoEsquerda;
    }

    public void setFilhoEsquerda(RNnode filhoEsquerda) {
        this.filhoEsquerda = filhoEsquerda;
    }

    public RNnode getFilhoDireita() {
        return filhoDireita;
    }

    public void setFilhoDireita(RNnode filhoDireita) {
        this.filhoDireita = filhoDireita;
    }

    public boolean isFilhoEsquerda() {
        return pai != null && pai.getFilhoEsquerda() == this;
    }

    public boolean isFilhoDireita() {
        return pai != null && pai.getFilhoDireita() == this;
    }

    public boolean isRubro() {
        return "rubro".equals(cor);
    }

    public boolean isNegro() {
        return "negro".equals(cor);
    }

    @Override
    public String toString() {
        return valor + " " + cor;
    }
}
