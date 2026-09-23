public class Main {
    public static void main(String[] args) {

        FilaPrioridade fila = new FilaPrioridade();

        int[] chaves = {103, 84, 30, 96, 4, 22, 3};

        for (int chave : chaves) {
            fila.insert(chave, "Item " + chave);
            System.out.println("Inseriu " + chave + " (tamanho " + fila.size() + "):");
            fila.mostrar();
            System.out.println();
            System.out.println("-------------");

        }

        No menor = fila.min();
        System.out.println("Menor item -> chave: " + menor.chave + ", valor: " + menor.valor);
        System.out.println();

        while (!fila.isEmpty()) {
            Object removido = fila.removeMin();
            System.out.println("Removeu " + removido + " (tamanho " + fila.size() + "):");
            fila.mostrar();
            System.out.println();
            System.out.println("-------------");

        }
    }
}
