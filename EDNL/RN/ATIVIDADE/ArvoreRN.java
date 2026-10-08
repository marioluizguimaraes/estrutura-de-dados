public class ArvoreRN {

    protected RNnode raiz;
    protected RNnode nulo;

    public ArvoreRN() {
        this.nulo = new RNnode();
        this.nulo.setCor("negro");
        this.raiz = nulo;
    }

    public RNnode aRaiz() {
        if (raiz == nulo) {
            return null;
        }
        return raiz;
    }

    public boolean eFolha(RNnode no) {
        return no.getFilhoEsquerda() == nulo && no.getFilhoDireita() == nulo;
    }

    public void inserir(int v) throws EArvoreRN {
        if (raiz == nulo) {
            RNnode novo = new RNnode(v, "negro");
            novo.setPai(nulo);
            novo.setFilhoEsquerda(nulo);
            novo.setFilhoDireita(nulo);
            raiz = novo;
        }
        else {
            RNnode p = raiz;
            while (p != nulo) {
                if (p.getValor() == v) {
                    throw new EArvoreRN("Elemento já existe");
                }
                if (p.getValor() < v) {
                    if (p.getFilhoDireita() == nulo) {
                        break;
                    }
                    p = p.getFilhoDireita();
                }
                else {
                    if (p.getFilhoEsquerda() == nulo) {
                        break;
                    }
                    p = p.getFilhoEsquerda();
                }
            }
            RNnode novo = new RNnode(v, "rubro");
            novo.setPai(p);
            novo.setFilhoEsquerda(nulo);
            novo.setFilhoDireita(nulo);
            if (p.getValor() > v) {
                p.setFilhoEsquerda(novo);
            }
            else {
                p.setFilhoDireita(novo);
            }
            tratarInsercao(novo);
        }
    }

    public void tratarInsercao(RNnode noInserido) {
        RNnode pai = noInserido.getPai();

        if (pai.isNegro()) { //Caso 01
            return;
        }

        RNnode vozinho = pai.getPai();
        RNnode tio;
        if (pai.isFilhoEsquerda()) {
            tio = vozinho.getFilhoDireita();
        }
        else {
            tio = vozinho.getFilhoEsquerda();
        }

        if (tio.isRubro()) { //Caso 02
            if (vozinho != raiz) {
                vozinho.setCor("rubro");
            }
            tio.setCor("negro");
            pai.setCor("negro");
            if (vozinho != raiz) {
                tratarInsercao(vozinho);
            }
        }
        else { //Caso 03
            RNnode novaRaiz;
            if (pai.isFilhoEsquerda()) {
                if (noInserido.isFilhoEsquerda()) { //3A
                    rotacaoDireita(vozinho);
                    novaRaiz = pai;
                }
                else { //3D
                    rotacaoDuplaDireita(vozinho);
                    novaRaiz = noInserido;
                }
            }
            else {
                if (noInserido.isFilhoDireita()) { //3B
                    rotacaoEsquerda(vozinho);
                    novaRaiz = pai;
                }
                else { //3C
                    rotacaoDuplaEsquerda(vozinho);
                    novaRaiz = noInserido;
                }
            }
            novaRaiz.setCor("negro");
            vozinho.setCor("rubro");
        }
    }

    public void remover(int v) throws EArvoreRN {
        RNnode no = buscar(v);
        if (no == null) {
            throw new EArvoreRN("Não existe esse elemento");
        }

        RNnode sucessor;
        RNnode duploNegro; //posição que perde um negro na situaçao 3 ou 4
        RNnode paiDuploNegro;
        if (no.getFilhoEsquerda() == nulo || no.getFilhoDireita() == nulo) {
            if (no.getFilhoEsquerda() != nulo) {
                sucessor = no.getFilhoEsquerda();
            }
            else {
                sucessor = no.getFilhoDireita();
            }
            substituir(no, sucessor);
            duploNegro = sucessor;
            paiDuploNegro = no.getPai();
        }
        else {
            sucessor = no.getFilhoDireita();
            while (sucessor.getFilhoEsquerda() != nulo) {
                sucessor = sucessor.getFilhoEsquerda();
            }
            duploNegro = sucessor.getFilhoDireita();
            if (sucessor.getPai() == no) {
                paiDuploNegro = sucessor;
            }
            else {
                paiDuploNegro = sucessor.getPai();
                substituir(sucessor, sucessor.getFilhoDireita());
                sucessor.setFilhoDireita(no.getFilhoDireita());
                sucessor.getFilhoDireita().setPai(sucessor);
            }
            substituir(no, sucessor);
            sucessor.setFilhoEsquerda(no.getFilhoEsquerda());
            sucessor.getFilhoEsquerda().setPai(sucessor);
        }

        if (no.isNegro() && sucessor.isRubro()) { //Situação 2 pintar x de negro e pare
            sucessor.setCor("negro");
        }
        else if (no.isNegro() && sucessor.isNegro()) { //Situação 3
            tratarRemocao(duploNegro, paiDuploNegro);
        }
        else if (no.isRubro() && sucessor.isNegro() && sucessor != nulo) { //Situação 4 pintar x de rubro
            sucessor.setCor("rubro");
            tratarRemocao(duploNegro, paiDuploNegro);
        }
    }

    public void tratarRemocao(RNnode x, RNnode pai) { //x é quem carrega o duplo negro
        while (x != raiz && x.isNegro()) {
            if (x == pai.getFilhoEsquerda()) {
                RNnode w = pai.getFilhoDireita(); //Irmão de x
                if (w.isRubro()) { //Caso 1
                    rotacaoEsquerda(pai);
                    w.setCor("negro");
                    pai.setCor("rubro");
                    w = pai.getFilhoDireita();
                }
                if (w.getFilhoEsquerda().isNegro() && w.getFilhoDireita().isNegro()) {
                    w.setCor("rubro");
                    if (pai.isRubro()) { //Caso 2B
                        pai.setCor("negro");
                        return;
                    }
                    x = pai; //Caso 2A
                    pai = x.getPai();
                }
                else {
                    if (w.getFilhoDireita().isNegro()) { //Caso 3
                        rotacaoDireita(w);
                        w.setCor("rubro");
                        w.getPai().setCor("negro");
                        w = pai.getFilhoDireita();
                    }
                    //Caso 4
                    rotacaoEsquerda(pai);
                    w.setCor(pai.getCor());
                    pai.setCor("negro");
                    w.getFilhoDireita().setCor("negro");
                    return;
                }
            }
            else { //Caso invertido onde x é filho direito
                RNnode w = pai.getFilhoEsquerda();
                if (w.isRubro()) { //Caso 1
                    rotacaoDireita(pai);
                    w.setCor("negro");
                    pai.setCor("rubro");
                    w = pai.getFilhoEsquerda();
                }
                if (w.getFilhoEsquerda().isNegro() && w.getFilhoDireita().isNegro()) {
                    w.setCor("rubro");
                    if (pai.isRubro()) { //Caso 2B
                        pai.setCor("negro");
                        return;
                    }
                    x = pai; //Caso 2A
                    pai = x.getPai();
                }
                else {
                    if (w.getFilhoEsquerda().isNegro()) { //Caso 3
                        rotacaoEsquerda(w);
                        w.setCor("rubro");
                        w.getPai().setCor("negro");
                        w = pai.getFilhoEsquerda();
                    }
                    //Caso 4
                    rotacaoDireita(pai);
                    w.setCor(pai.getCor());
                    pai.setCor("negro");
                    w.getFilhoEsquerda().setCor("negro");
                    return;
                }
            }
        }
        x.setCor("negro");
    }

    public void substituir(RNnode antigo, RNnode novo) {
        if (antigo.getPai() == nulo) {
            raiz = novo;
        }
        else if (antigo.isFilhoEsquerda()) {
            antigo.getPai().setFilhoEsquerda(novo);
        }
        else {
            antigo.getPai().setFilhoDireita(novo);
        }
        if (novo != nulo) {
            novo.setPai(antigo.getPai());
        }
    }

    public void rotacaoEsquerda(RNnode no) {
        RNnode novaRaiz = no.getFilhoDireita();
        RNnode antigoEsquerdo = novaRaiz.getFilhoEsquerda();
        substituir(no, novaRaiz);
        novaRaiz.setFilhoEsquerda(no);
        no.setPai(novaRaiz);
        no.setFilhoDireita(antigoEsquerdo);
        if (antigoEsquerdo != nulo) {
            antigoEsquerdo.setPai(no);
        }
    }

    public void rotacaoDireita(RNnode no) {
        RNnode novaRaiz = no.getFilhoEsquerda();
        RNnode antigoDireito = novaRaiz.getFilhoDireita();
        substituir(no, novaRaiz);
        novaRaiz.setFilhoDireita(no);
        no.setPai(novaRaiz);
        no.setFilhoEsquerda(antigoDireito);
        if (antigoDireito != nulo) {
            antigoDireito.setPai(no);
        }
    }

    public void rotacaoDuplaEsquerda(RNnode no) {
        rotacaoDireita(no.getFilhoDireita());
        rotacaoEsquerda(no);
    }

    public void rotacaoDuplaDireita(RNnode no) {
        rotacaoEsquerda(no.getFilhoEsquerda());
        rotacaoDireita(no);
    }

    public RNnode buscar(int v) {
        RNnode p = raiz;
        while (p != nulo) {
            if (p.getValor() == v) {
                return p;
            }
            if (p.getValor() > v) {
                p = p.getFilhoEsquerda();
            }
            else {
                p = p.getFilhoDireita();
            }
        }
        return null;
    }

    public int profundidade(RNnode no) {
        if (no == raiz) {
            return 0;
        }
        return 1 + profundidade(no.getPai());
    }

    public int altura(RNnode no) {
        if (eFolha(no)) {
            return 0;
        }
        if (no.getFilhoDireita() == nulo) {
            return 1 + altura(no.getFilhoEsquerda());
        }
        if (no.getFilhoEsquerda() == nulo) {
            return 1 + altura(no.getFilhoDireita());
        }
        return 1 + Math.max(altura(no.getFilhoEsquerda()), altura(no.getFilhoDireita()));
    }

    public void exibir() {
        if (raiz == nulo) {
            System.out.println("Árvore vazia");
            return;
        }
        //Cada nível ocupa duas linhas: uma com os nós e outra com os galhos até os filhos
        StringBuilder[] linhas = new StringBuilder[2 * altura(raiz) + 1];
        for (int i = 0; i < linhas.length; i++) {
            linhas[i] = new StringBuilder();
        }
        desenhar(raiz, 0, linhas, new int[] {0});
        for (StringBuilder linha : linhas) {
            System.out.println(linha);
        }
    }

    public int desenhar(RNnode no, int nivel, StringBuilder[] linhas, int[] proximaColuna) {
        int esquerda = -1;
        int direita = -1;
        if (no.getFilhoEsquerda() != nulo) {
            esquerda = desenhar(no.getFilhoEsquerda(), nivel + 1, linhas, proximaColuna);
        }

        String rotulo = no.getValor() + (no.isRubro() ? "(R)" : "(N)");
        int inicio = proximaColuna[0];
        int meio = inicio + (rotulo.length() - 1) / 2;
        StringBuilder linhaNo = linhas[2 * nivel];
        while (linhaNo.length() < inicio) {
            linhaNo.append(' ');
        }
        linhaNo.append(rotulo);
        proximaColuna[0] = inicio + rotulo.length() + 1;

        if (no.getFilhoDireita() != nulo) {
            direita = desenhar(no.getFilhoDireita(), nivel + 1, linhas, proximaColuna);
        }

        if (esquerda != -1 || direita != -1) {
            StringBuilder galho = linhas[2 * nivel + 1];
            int de = (esquerda != -1) ? esquerda : meio;
            int ate = (direita != -1) ? direita : meio;
            while (galho.length() < de) {
                galho.append(' ');
            }
            for (int c = de; c <= ate; c++) {
                if (c == esquerda) {
                    galho.append('┌');
                }
                else if (c == direita) {
                    galho.append('┐');
                }
                else if (c == meio) {
                    if (esquerda != -1 && direita != -1) {
                        galho.append('┴');
                    }
                    else if (esquerda != -1) {
                        galho.append('┘');
                    }
                    else {
                        galho.append('└');
                    }
                }
                else {
                    galho.append('─');
                }
            }
        }
        return meio;
    }

    public int alturaNegra(RNnode no, long min, long max) {
        if (no == null) {
            return 0;
        }
        if (no == nulo) { //Critério I
            return no.isNegro() ? 0 : -1;
        }
        if (no.getValor() <= min || no.getValor() >= max) {
            return -1;
        }
        if (no == raiz && !no.isNegro()) { //Critério II
            return -1;
        }
        if (no.isRubro() && (no.getFilhoEsquerda().isRubro() || no.getFilhoDireita().isRubro())) { //Critério III
            return -1;
        }
        int esquerda = alturaNegra(no.getFilhoEsquerda(), min, no.getValor());
        int direita = alturaNegra(no.getFilhoDireita(), no.getValor(), max);
        if (esquerda == -1 || direita == -1 || esquerda != direita) { //Critério IV
            return -1;
        }
        return esquerda + (no.isNegro() ? 1 : 0);
    }
}
