public class teste {
    public static void main(String [] args){
        ArvoreRN lista = new ArvoreRN();
        lista.inserir(1);
        lista.inserir(2);
        lista.inserir(3);
        lista.inserir(4);
        lista.inserir(5);
        lista.inserir(6);
        lista.inserir(7);
        lista.inserir(8);
        lista.exibir();
        System.out.println(lista.eRubro(lista.raiz, lista.qNegros()));
    }
}
