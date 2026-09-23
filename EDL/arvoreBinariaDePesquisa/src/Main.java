import java.util.Iterator;

public class Main {

    public static void main(String[] args) {
        ArvoreBP arvore = new ArvoreBP();

        System.out.println("isEmpty: " + arvore.isEmpty());

        arvore.insert(10, "A");
        arvore.insert(5, "B");
        arvore.insert(15, "C");
        arvore.insert(2, "D");
        arvore.insert(8, "E");
        arvore.insert(22, "F");
        arvore.mostrar();

        No raiz = arvore.root();
        System.out.println(
            "size: " + arvore.size() +
            " | altura: " + arvore.altura() +
            " | isEmpty: " + arvore.isEmpty()
        );
        System.out.println(
            "root: " + raiz.chave + " -> " + raiz.valor +
            " | isRoot: " + arvore.isRoot(raiz) +
            " | isInterno: " + arvore.isInterno(raiz) +
            " | isExterno: " + arvore.isExterno(raiz)
        );
        System.out.println(
            "temEsq: " + arvore.temEsq(raiz) +
            " | temDir: " + arvore.temDir(raiz) +
            " | filhoEsq: " + arvore.filhoEsq(raiz).chave +
            " | filhoDir: " + arvore.filhoDir(raiz).chave
        );

        No n8 = arvore.find(8);
        System.out.println("find(8): " + n8.chave + " -> " + n8.valor);
        System.out.println(
            "parent(8): " + arvore.parent(n8).chave +
            " | profundidade: " + arvore.profundidade(n8) +
            " | alturaDe: " + arvore.alturaDe(n8) +
            " | isExterno: " + arvore.isExterno(n8)
        );
        System.out.println("find(99): " + arvore.find(99));

        System.out.print("children(raiz): ");
        for (Iterator<No> it = arvore.children(raiz); it.hasNext(); )
            System.out.print(it.next().chave + " ");
        System.out.println();

        System.out.print("elements: ");
        for (Iterator<Object> it = arvore.elements(); it.hasNext(); )
            System.out.print(it.next() + " ");
        System.out.println();

        System.out.print("nos: ");
        for (Iterator<No> it = arvore.nos(); it.hasNext(); )
            System.out.print(it.next().chave + " ");
        System.out.println();

        System.out.print("emOrdem: ");  arvore.emOrdem();
        System.out.print("preOrdem: "); arvore.preOrdem();
        System.out.print("posOrdem: "); arvore.posOrdem();

        System.out.println("replace(8, Z): " + arvore.replace(n8, "Z"));
        arvore.mostrar();

        System.out.println("remove(2):");
        arvore.remove(2);
        arvore.mostrar();

        System.out.println("remove(15):");
        arvore.remove(15);
        arvore.mostrar();

        System.out.println("remove(10):");
        arvore.remove(10);
        arvore.mostrar();

        System.out.println("remove(99): " + arvore.remove(99));

        arvore.remove(8);
        arvore.remove(22);
        arvore.remove(5);
        arvore.mostrar();
        System.out.println("isEmpty: " + arvore.isEmpty() + " | size: " + arvore.size());
    }
}
