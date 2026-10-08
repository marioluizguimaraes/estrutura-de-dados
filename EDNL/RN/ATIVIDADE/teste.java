public class teste {
    public static void main(String [] args){
        //Slide 16: inserir 1..8 numa árvore vazia
        ArvoreRN lista = new ArvoreRN();
        for (int i = 1; i <= 8; i++) lista.inserir(i);
        lista.exibir();
        System.out.println("Altura negra: " + lista.alturaNegra(lista.aRaiz(), Long.MIN_VALUE, Long.MAX_VALUE) + " (-1 = violou algum critério)");

        try {
            lista.inserir(5);
        } catch (EArvoreRN e) {
            System.out.println("Inserir 5 de novo: " + e.getMessage());
        }

        //Remove tudo, validando a árvore depois de cada remoção
        for (int i = 1; i <= 8; i++){
            lista.remover(i);
            System.out.println("Removido " + i + " -> altura negra: " + lista.alturaNegra(lista.aRaiz(), Long.MIN_VALUE, Long.MAX_VALUE));
        }

        //Slide 34 (exercício 1): letras viram a posição no alfabeto (A=1, B=2, ..., J=10)
        ArvoreRN ex1 = new ArvoreRN();
        int[] chaves1 = {4, 2, 9, 1, 3, 7, 10, 6, 8}; //D B I A C G J F H
        for (int c : chaves1) ex1.inserir(c);
        for (int c : chaves1) ex1.buscar(c).setCor("negro"); //Pinta como no slide: só G rubro
        ex1.buscar(7).setCor("rubro");
        System.out.println("\nExercício 1 (antes):");
        ex1.exibir();
        System.out.println("Altura negra: " + ex1.alturaNegra(ex1.aRaiz(), Long.MIN_VALUE, Long.MAX_VALUE));
        ex1.remover(3); //remover C
        System.out.println("Exercício 1 (depois de remover C=3):");
        ex1.exibir();
        System.out.println("Altura negra: " + ex1.alturaNegra(ex1.aRaiz(), Long.MIN_VALUE, Long.MAX_VALUE));

        //Slide 35 (exercício 2): A=1, B=2, C=3, D=4, H=8, I=9, J=10, N=14, P=16, Q=17, R=18
        ArvoreRN ex2 = new ArvoreRN();
        int[] chaves2 = {4, 2, 14, 1, 3, 9, 17, 8, 10, 16, 18}; //D B N A C I Q H J P R
        for (int c : chaves2) ex2.inserir(c);
        for (int c : chaves2) ex2.buscar(c).setCor("negro"); //Pinta como no slide: só N rubro
        ex2.buscar(14).setCor("rubro");
        System.out.println("\nExercício 2 (antes):");
        ex2.exibir();
        System.out.println("Altura negra: " + ex2.alturaNegra(ex2.aRaiz(), Long.MIN_VALUE, Long.MAX_VALUE));
        ex2.remover(2); //remover B
        System.out.println("Exercício 2 (depois de remover B=2):");
        ex2.exibir();
        System.out.println("Altura negra: " + ex2.alturaNegra(ex2.aRaiz(), Long.MIN_VALUE, Long.MAX_VALUE));
    }
}
