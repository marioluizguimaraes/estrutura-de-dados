import java.util.ArrayList;

public class ArvoreRN {
    public static String rubro = "rubro";
    public static String negro = "negro";
    //Cores 

    public RNnode raiz;
    //Raiz
    RNnode nulo;
    //Nó nulo
    ArrayList<ArrayList<RNnode>> arvore; 
    
    public ArvoreRN(){
        this.nulo = new RNnode();
        this.nulo.cor = negro;
        this.raiz = nulo;
        this.arvore = new ArrayList<>();
    }
    //Construtor

    public boolean eExterno(RNnode no){
        return (no.filhoDireita == nulo && no.filhoEsquerda == nulo);
    }

    public RNnode aRaiz(){
        return this.raiz;
    }

    //Métodos gerais 

    // public void rebalancear(RNnode no, String tipo){ //Função que verifica se inserir ou removi
    //     if (tipo == "inserir") tratarInsercao(no);
    //     else tratarRemocao(no);
    // }

    public void tratarInsercao(RNnode noInserido){ //Onde vou verificar casos de inserção 
        //Definindo os parente 
        RNnode pai =  noInserido.pai;//Como essa verificação eu só faço quando não é nulo não preciso verificar s eo pai é nulo
        RNnode vozinho = pai.pai;
        RNnode tio = nulo;
        if (vozinho.filhoEsquerda != nulo){
            if (vozinho.filhoEsquerda == pai){
                if (vozinho.filhoDireita != nulo) tio = vozinho.filhoDireita;
                else tio = nulo;
            }
        }
        if (vozinho.filhoDireita != nulo){
            if (vozinho.filhoDireita == pai){
                if (vozinho.filhoEsquerda != nulo) tio = vozinho.filhoEsquerda;
                else tio = nulo;
            }
        }

        //Vamos verirficar os casos agora 
        if (pai.cor == negro){ //Caso 01  
            System.out.println("Tá de boa precisa fazer nada");
        }
        
        else if (vozinho.cor == negro && tio.cor == rubro && pai.cor == rubro){ //Caso 02
            if (vozinho != raiz && vozinho != nulo) vozinho.cor = rubro;
            tio.cor = negro; //Tio não pode ser nulo se não ele é considerado negro o que não entra no caso 
            pai.cor = negro;
            if (vozinho != aRaiz()) tratarInsercao(vozinho);
            System.out.println("Caso 02 inserção");
        }

        else if (vozinho.cor == negro && tio.cor == negro && pai.cor == rubro){
            RNnode novaRaiz; //Nó que sobe para o lugar do avô
            if (vozinho.filhoEsquerda == pai){
                if (pai.filhoEsquerda == noInserido){ //3A
                    rotacaoDireita(vozinho);
                    novaRaiz = pai;
                }
                else { //3D
                    rotacaoDuplaDireita(vozinho);
                    novaRaiz = noInserido;
                }
            }
            else {
                if (pai.filhoDireita == noInserido){ //3B
                    rotacaoEsquerda(vozinho);
                    novaRaiz = pai;
                }
                else { //3C
                    rotacaoDuplaEsquerda(vozinho);
                    novaRaiz = noInserido;
                }
            }
            novaRaiz.cor = negro;
            vozinho.cor = rubro;
            System.out.println("Caso 03 inserção");
        }
    }

    public void tratarRemocao(RNnode x, RNnode pai){ //x é quem carrega o duplo negro (pode ser o nulo, por isso recebo o pai)
        while (x != aRaiz() && x.cor == negro){
            if (x == pai.filhoEsquerda){
                RNnode w = pai.filhoDireita; //Irmão de x
                if (w.cor == rubro){ //Caso 1
                    rotacaoEsquerda(pai);
                    w.cor = negro;
                    pai.cor = rubro;
                    w = pai.filhoDireita; //Reavalia com o novo irmão
                }
                if (w.filhoEsquerda.cor == negro && w.filhoDireita.cor == negro){
                    w.cor = rubro;
                    if (pai.cor == rubro){ //Caso 2B: duplo negro absorvido
                        pai.cor = negro;
                        return;
                    }
                    x = pai; //Caso 2A: duplo negro passa para o pai e reavalia a partir dele
                    pai = x.pai;
                }
                else {
                    if (w.filhoDireita.cor == negro){ //Caso 3
                        rotacaoDireita(w);
                        w.cor = rubro; //Troca as cores de w com seu filho esquerdo (que agora é pai de w)
                        w.pai.cor = negro;
                        w = pai.filhoDireita; //Reavalia caso 4
                    }
                    //Caso 4
                    rotacaoEsquerda(pai);
                    w.cor = pai.cor; //Cor anterior do pai de x
                    pai.cor = negro;
                    w.filhoDireita.cor = negro;
                    return; //Duplo negro absorvido
                }
            }
            else { //Caso invertido: x é filho direito
                RNnode w = pai.filhoEsquerda;
                if (w.cor == rubro){ //Caso 1
                    rotacaoDireita(pai);
                    w.cor = negro;
                    pai.cor = rubro;
                    w = pai.filhoEsquerda;
                }
                if (w.filhoEsquerda.cor == negro && w.filhoDireita.cor == negro){
                    w.cor = rubro;
                    if (pai.cor == rubro){ //Caso 2B
                        pai.cor = negro;
                        return;
                    }
                    x = pai; //Caso 2A
                    pai = x.pai;
                }
                else {
                    if (w.filhoEsquerda.cor == negro){ //Caso 3
                        rotacaoEsquerda(w);
                        w.cor = rubro;
                        w.pai.cor = negro;
                        w = pai.filhoEsquerda;
                    }
                    //Caso 4
                    rotacaoDireita(pai);
                    w.cor = pai.cor;
                    pai.cor = negro;
                    w.filhoEsquerda.cor = negro;
                    return;
                }
            }
        }
        x.cor = negro; //Duplo negro em nó rubro ou na raiz é absorvido pintando de negro
    }

    public void substituir(RNnode antigo, RNnode novo){ //Coloca novo no lugar de antigo em relação ao pai de antigo
        if (antigo.pai == nulo) raiz = novo;
        else if (antigo.pai.filhoEsquerda == antigo) antigo.pai.filhoEsquerda = novo;
        else antigo.pai.filhoDireita = novo;
        if (novo != nulo) novo.pai = antigo.pai;
    }

    public void inserir(int v){
        RNnode novo = new RNnode();
        novo.valor = v;
        if (aRaiz() == nulo){
            novo.filhoDireita = nulo;
            novo.filhoEsquerda = nulo;
            this.raiz = novo;
            novo.pai = nulo;
            novo.cor = negro; //Todo nó novo é 
        }
        else{
            RNnode p = this.raiz;
            while(p != nulo){
                if (p.valor < v){
                    if (p.filhoDireita == nulo) break;
                    p = p.filhoDireita;
                }
                else{
                    if (p.filhoEsquerda == nulo) break;
                    p = p.filhoEsquerda;
                }
            }
            novo.cor = rubro;
            novo.pai = p;
            if (p.valor > v) p.filhoEsquerda = novo;
            else p.filhoDireita = novo;
            novo.filhoDireita = nulo;
            novo.filhoEsquerda = nulo;
            
            //Agora vamos verificar os casos 
            System.out.println("inserido: " + novo.valor + " Pai: " + novo.pai.valor);
            tratarInsercao(novo);
            System.out.println("inserido: " + novo.valor + " " + novo.cor + " Pai: " + novo.pai.valor + " " + novo.pai.cor);
        } 
    }

    //Os nos que as rotações recebem inicialmente é o "raiz"
    //As rotações só mexem na estrutura, as cores são tratadas em cada caso
    public void rotacaoEsquerda(RNnode no){
        RNnode novaRaiz = no.filhoDireita;
        RNnode antigoEsquerdo = novaRaiz.filhoEsquerda;
        substituir(no, novaRaiz); //O pai do antigo raiz vai ser pai do raiz atual (ou novaRaiz vira o raiz)
        novaRaiz.filhoEsquerda = no;
        no.pai = novaRaiz;
        no.filhoDireita = antigoEsquerdo;
        if (antigoEsquerdo != nulo) antigoEsquerdo.pai = no;
    }

    public void rotacaoDireita(RNnode no){
        RNnode novaRaiz = no.filhoEsquerda;
        RNnode antigoDireito = novaRaiz.filhoDireita;
        substituir(no, novaRaiz);
        novaRaiz.filhoDireita = no;
        no.pai = novaRaiz;
        no.filhoEsquerda = antigoDireito;
        if (antigoDireito != nulo) antigoDireito.pai = no;
    }

    public void rotacaoDuplaEsquerda(RNnode no){
        rotacaoDireita(no.filhoDireita);
        //Filho direita do nó é A e o filho da direita do filho da direita é o B
        rotacaoEsquerda(no);
    }

    public void rotacaoDuplaDireita(RNnode no){
        rotacaoEsquerda(no.filhoEsquerda);
        //Filho esquerda do nó é A e o filho da esquerda do filho da esquerda é o B
        rotacaoDireita(no);
    }

    public void remover(int v) throws EArvoreRN{
        RNnode no = buscar(v);
        if (no == nulo){
            throw new EArvoreRN("Não existe esse elemento");
        }
        else{
            RNnode sucessor; //x: nó que ocupa o lugar de v (pode ser o nulo)
            RNnode duploNegro; //Posição que perde um negro se a situação for 3 ou 4
            RNnode paiDuploNegro;
            if (no.filhoEsquerda == nulo || no.filhoDireita == nulo){ //Folha ou só um filho
                if (no.filhoEsquerda != nulo) sucessor = no.filhoEsquerda;
                else sucessor = no.filhoDireita;
                substituir(no, sucessor);
                duploNegro = sucessor;
                paiDuploNegro = no.pai;
            }
            else{ //Dois filhos: o sucessor é o menor da subárvore direita e vai para o lugar de v
                sucessor = no.filhoDireita;
                while (sucessor.filhoEsquerda != nulo) sucessor = sucessor.filhoEsquerda;
                duploNegro = sucessor.filhoDireita; //Quem fica no lugar antigo do sucessor
                if (sucessor.pai == no) paiDuploNegro = sucessor;
                else{
                    paiDuploNegro = sucessor.pai;
                    substituir(sucessor, sucessor.filhoDireita);
                    sucessor.filhoDireita = no.filhoDireita;
                    sucessor.filhoDireita.pai = sucessor;
                }
                substituir(no, sucessor);
                sucessor.filhoEsquerda = no.filhoEsquerda;
                sucessor.filhoEsquerda.pai = sucessor;
            }

            if (no.cor == rubro && sucessor.cor == rubro){ //Situação 1: nada a fazer
                System.out.println("Situação 1 da remoção");
            }
            else if (no.cor == negro && sucessor.cor == rubro){ //Situação 2: pinte x de negro e pare
                sucessor.cor = negro;
            }
            else if (no.cor == negro && sucessor.cor == negro){ //Situação 3: duplo negro
                tratarRemocao(duploNegro, paiDuploNegro);
            }
            else if (sucessor != nulo){ //Situação 4: pinte x de rubro e proceda como na situação 3
                sucessor.cor = rubro; //(se x é o nulo, v era uma folha rubra e nada muda)
                tratarRemocao(duploNegro, paiDuploNegro);
            }
            System.out.println("removido: " + v + " " + no.cor);
        }
    }
    
    public RNnode buscar(int no){
        RNnode p = this.raiz;
        while (p != nulo){
            if (p.valor == no) break;
            else{
                if (p.valor > no) p = p.filhoEsquerda;
                else p = p.filhoDireita;
            }
        }
        return p;
    }

    public int profundidade(RNnode no){
        if (no == aRaiz()) return 0;
        else return 1 + profundidade(no.pai);
    }

    public int altura(RNnode no){
        if (eExterno(no)) return 0;
        else{
            int cont = 0;
            if (no.filhoDireita == nulo) cont += Math.max(cont, altura(no.filhoEsquerda));
            else if (no.filhoEsquerda == nulo) cont += Math.max(cont, altura(no.filhoDireita));
            else cont += Math.max(cont, (Math.max(altura(no.filhoDireita), altura(no.filhoEsquerda))));
            return 1 + cont;
        }
    }

    public void salvar(RNnode no){
        if (no != nulo){
            salvar(no.filhoEsquerda);
            salvar(no.filhoDireita);
            int profundidade = profundidade(no); 
            this.arvore.get(profundidade).add(no); 
        } 
    }

    public void exibir(){
        if (aRaiz() == nulo) return;
        this.arvore.clear(); //Para não acumular as exibições anteriores
        int altura = altura(aRaiz());
        //Preenche array e chama posteriomente função para salavar elementos na posiçõ correta 
        for (int i = 0; i < altura + 1; i++){
            this.arvore.add(new ArrayList<RNnode>(altura + 1));
        }
        salvar(aRaiz());
        for (int i = 0; i < altura + 1; i++){
            for (RNnode no : arvore.get(i)) { 
               System.out.print("  " + no.valor + "  " + no.cor + "  ");
            }
            System.out.println("  "); 
        }
    }

    public int qNegros(){
        if (aRaiz() == nulo) return 0;
        RNnode p = aRaiz().filhoEsquerda;
        int cont = 0;
        while (p != nulo){
            if (p.cor == negro) cont++;
            p = p.filhoEsquerda;
        }
        return cont;
    }

    public boolean eRubro(RNnode no, int cont){
        if (no == nulo) return true;
        if (no == aRaiz() && no.cor != negro) return false; //Critério ii
        if (no.cor == rubro && (no.filhoEsquerda.cor == rubro || no.filhoDireita.cor == rubro)) return false; //Critério iii
        if (no.filhoEsquerda == nulo || no.filhoDireita == nulo){ //Tem nó externo como filho: critério iv
            int cont2 = 0;
            for (RNnode p = no; p != aRaiz(); p = p.pai){
                if (p.cor == negro) cont2++;
            }
            if (cont2 != cont) return false;
        }
        return eRubro(no.filhoEsquerda, cont) && eRubro(no.filhoDireita, cont);
    }
}

