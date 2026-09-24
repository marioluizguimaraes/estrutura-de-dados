public class NoAVL extends No {

    // Fator de balanceamento: FB(v) = he(v) - hd(v)
    protected int fb;

    public NoAVL(int chave) {
        this.chave = chave;
        this.fb = 0;
    }

    public NoAVL(int chave, Object valor) {
        this.chave = chave;
        this.valor = valor;
        this.fb = 0;
    }

    public int getFb() {
        return fb;
    }

    public void setFb(int fb) {
        this.fb = fb;
    }

    @Override
    public String toString() {
        return getChave() + " [" + fb + "]";
    }
}
