public class ArvoreAVL extends ArvoreBinariaPesquisa {

    // insere o nó com essa chave e rebalanceia a árvore (se já existir, atualiza o valor)
    @Override
    public void insert(int chave, Object valor) {
        if (raiz == null) {
            raiz = new NoAVL(chave, valor);
            qtd++;
            return;
        }

        NoAVL novo = insert(raiz, chave, valor);
        if (novo == null) {
            return;
        }
        qtd++;

        // sobe até a raiz atualizando o FB: +1 se veio da esquerda, -1 se veio da direita
        No node = novo;
        while (node.getPai() != null) {
            NoAVL pai = (NoAVL) node.getPai();
            if (node == pai.getFilhoEsquerdo()) {
                pai.setFb(pai.getFb() + 1);
            } else {
                pai.setFb(pai.getFb() - 1);
            }

            // FB == 0: a altura da subárvore não mudou, os de cima não mudam
            if (pai.getFb() == 0) {
                break;
            }
            // FB == 2 ou -2: rotaciona; a subárvore volta à altura de antes, então para
            if (pai.getFb() == 2 || pai.getFb() == -2) {
                balancear(pai);
                break;
            }
            node = pai;
        }
    }

    // desce recursivamente até achar a posição vazia e pendura o novo nó ali
    // retorna o nó criado (null se a chave já existia e só o valor foi atualizado)
    private NoAVL insert(No atual, int chave, Object valor) {
        if (chave == atual.getChave()) {
            atual.setValor(valor);
            return null;
        }
        if (chave < atual.getChave()) {
            if (atual.getFilhoEsquerdo() == null) {
                NoAVL novo = new NoAVL(chave, valor);
                atual.setFilhoEsquerdo(novo);
                novo.setPai(atual);
                return novo;
            }
            return insert(atual.getFilhoEsquerdo(), chave, valor);
        }
        if (atual.getFilhoDireito() == null) {
            NoAVL novo = new NoAVL(chave, valor);
            atual.setFilhoDireito(novo);
            novo.setPai(atual);
            return novo;
        }
        return insert(atual.getFilhoDireito(), chave, valor);
    }

    // remove o nó com essa chave e rebalanceia a árvore (false se não existir)
    @Override
    public boolean remove(int chave) {
        No alvo = buscar(chave);
        if (alvo == null) {
            return false;
        }

        if (alvo.getFilhoEsquerdo() != null && alvo.getFilhoDireito() != null) {
            No sucessor = alvo.getFilhoDireito();
            while (sucessor.getFilhoEsquerdo() != null) {
                sucessor = sucessor.getFilhoEsquerdo();
            }
            alvo.setChave(sucessor.getChave());
            alvo.setValor(sucessor.getValor());
            alvo = sucessor;
        }

        NoAVL pai = (NoAVL) alvo.getPai();
        boolean veioDaEsquerda = pai != null && alvo == pai.getFilhoEsquerdo();
        No filho = alvo.getFilhoEsquerdo() != null ? alvo.getFilhoEsquerdo() : alvo.getFilhoDireito();
        ligarAoPai(alvo, filho);
        qtd--;

        // sobe até a raiz atualizando o FB: -1 se veio da esquerda, +1 se veio da direita
        NoAVL node = pai;
        while (node != null) {
            if (veioDaEsquerda) {
                node.setFb(node.getFb() - 1);
            } else {
                node.setFb(node.getFb() + 1);
            }

            // FB == 2 ou -2: rotaciona e continua a partir do nó que ficou no lugar
            if (node.getFb() == 2 || node.getFb() == -2) {
                node = balancear(node);
            }
            // FB != 0: a altura da subárvore não mudou, os de cima não mudam
            if (node.getFb() != 0) {
                break;
            }

            // FB == 0: a subárvore ficou mais baixa, continua subindo
            NoAVL acima = (NoAVL) node.getPai();
            if (acima != null) {
                veioDaEsquerda = node == acima.getFilhoEsquerdo();
            }
            node = acima;
        }
        return true;
    }

    // gira o nó para a esquerda: o filho direito sobe e ocupa o lugar dele
    // retorna o nó que ficou no lugar (nova raiz da subárvore)
    protected NoAVL rotacaoEsquerdaSimples(NoAVL desbalanceado) {
        NoAVL filho = (NoAVL) desbalanceado.getFilhoDireito();

        desbalanceado.setFilhoDireito(filho.getFilhoEsquerdo());
        if (filho.getFilhoEsquerdo() != null) {
            filho.getFilhoEsquerdo().setPai(desbalanceado);
        }
        ligarAoPai(desbalanceado, filho);
        filho.setFilhoEsquerdo(desbalanceado);
        desbalanceado.setPai(filho);

        desbalanceado.setFb(desbalanceado.getFb() + 1 - Math.min(filho.getFb(), 0));
        filho.setFb(filho.getFb() + 1 + Math.max(desbalanceado.getFb(), 0));
        return filho;
    }

    // gira o nó para a direita: o filho esquerdo sobe e ocupa o lugar dele
    // retorna o nó que ficou no lugar (nova raiz da subárvore)
    protected NoAVL rotacaoDireitaSimples(NoAVL desbalanceado) {
        NoAVL filho = (NoAVL) desbalanceado.getFilhoEsquerdo();

        desbalanceado.setFilhoEsquerdo(filho.getFilhoDireito());
        if (filho.getFilhoDireito() != null) {
            filho.getFilhoDireito().setPai(desbalanceado);
        }
        ligarAoPai(desbalanceado, filho);
        filho.setFilhoDireito(desbalanceado);
        desbalanceado.setPai(filho);

        desbalanceado.setFb(desbalanceado.getFb() - 1 - Math.max(filho.getFb(), 0));
        filho.setFb(filho.getFb() - 1 + Math.min(desbalanceado.getFb(), 0));
        return filho;
    }

    // rotação direita simples no filho direito, depois rotação esquerda simples no nó
    protected NoAVL rotacaoEsquerdaDupla(NoAVL desbalanceado) {
        rotacaoDireitaSimples((NoAVL) desbalanceado.getFilhoDireito());
        return rotacaoEsquerdaSimples(desbalanceado);
    }

    // rotação esquerda simples no filho esquerdo, depois rotação direita simples no nó
    protected NoAVL rotacaoDireitaDupla(NoAVL desbalanceado) {
        rotacaoEsquerdaSimples((NoAVL) desbalanceado.getFilhoEsquerdo());
        return rotacaoDireitaSimples(desbalanceado);
    }

    // escolhe e aplica a rotação certa para o nó com FB = 2 ou -2
    // retorna o nó que ficou no lugar (nova raiz da subárvore)
    protected NoAVL balancear(NoAVL desbalanceado) {
        if (desbalanceado.getFb() == 2) {
            NoAVL filhoEsquerdo = (NoAVL) desbalanceado.getFilhoEsquerdo();
            if (filhoEsquerdo.getFb() >= 0) {
                return rotacaoDireitaSimples(desbalanceado);
            }
            return rotacaoDireitaDupla(desbalanceado);
        }

        NoAVL filhoDireito = (NoAVL) desbalanceado.getFilhoDireito();
        if (filhoDireito.getFb() <= 0) {
            return rotacaoEsquerdaSimples(desbalanceado);
        }
        return rotacaoEsquerdaDupla(desbalanceado);
    }
}
