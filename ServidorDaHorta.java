import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * O ponto de composicao do sistema. E o unico lugar que conhece as classes
 * concretas: aqui escolhemos qual implementacao de repositorio usar e
 * montamos as pecas umas nas outras.
 *
 * Trocar a persistencia e mudar uma linha. O segredo: o servico e o handler
 * nao sabem (nem precisam saber) qual repositorio esta por baixo.
 */
public class ServidorDaHorta {

    public static void main(String[] args) throws IOException {
        // Escolha da implementacao concreta (DIP: so aqui se da new no concreto).
        ProdutoRepositorio repositorio = new ProdutoRepositorioMySQL();
        // Para rodar sem banco, troque a linha acima por:
        // ProdutoRepositorio repositorio = new ProdutoRepositorioMemoria();

        ProdutoServico servico = new ProdutoServico(repositorio);
        ProdutoHandler handler = new ProdutoHandler(servico);

        int porta = 8080;
        HttpServer servidor = HttpServer.create(new InetSocketAddress(porta), 0);
        servidor.createContext("/pratos", handler);
        servidor.setExecutor(null);
        servidor.start();

        System.out.println("DaHorta API no ar em http://localhost:" + porta + "/pratos");
    }
}
