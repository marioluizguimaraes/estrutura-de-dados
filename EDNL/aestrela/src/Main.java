import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Labirinto labirinto = new Labirinto("labirinto.dat");
        ExibidorLabirinto exibidor = new ExibidorLabirinto(labirinto);

        Dijkstra dijkstra = new Dijkstra(labirinto);
        dijkstra.executar();
        exibidor.exibir("Dijkstra", dijkstra.getCaminho(), dijkstra.getCusto(), dijkstra.getTempo());

        AEstrela aEstrela = new AEstrela(labirinto);
        aEstrela.executar();
        exibidor.exibir("A*", aEstrela.getCaminho(), aEstrela.getCusto(), aEstrela.getTempo());
    }
}
