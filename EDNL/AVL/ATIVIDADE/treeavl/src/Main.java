public class Main {
    public static void main(String[] args) {
        ArvoreAVL arvore = new ArvoreAVL();

        for (int chave : new int[]{10, 5, 15, 2, 8, 22}) {
            arvore.insert(chave, chave);
        }
        System.out.println("A árvore abaixo foi resultado de várias inserções e/ou remoções, USANDO O MÉTODO MOSTRAR.");
        arvore.mostrar();

        System.out.println();
        System.out.println("Continuando a inserir e/ou remover");
        System.out.println("Inserir 25");
        arvore.insert(25, 25);
        arvore.mostrar();

        System.out.println();
        System.out.println("remover 5");
        arvore.remove(5);
        arvore.mostrar();
    }
}
