import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

/*
 * DaHorta : Capitulo 04
 * O ponto de partida do servidor. Cria o HttpServer, registra o tratador
 * da rota /pratos e fica no ar esperando requisicoes.
 *
 * O HttpServer faz parte do proprio Java (pacote com.sun.net.httpserver):
 * nenhum framework e necessario para subir um servidor HTTP.
 */
public class ServidorDaHorta {

    public static void main(String[] args) throws IOException {
        int porta = 8080;
        HttpServer servidor = HttpServer.create(new InetSocketAddress(porta), 0);

        servidor.createContext("/pratos", new ProdutoHandler());
        servidor.setExecutor(null);
        servidor.start();

        System.out.println("DaHorta API no ar em http://localhost:" + porta + "/pratos");
    }
}
