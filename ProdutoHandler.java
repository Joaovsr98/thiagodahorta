import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/*
 * DaHorta : Capitulo 04
 * O tratador da rota /pratos. Ele recebe a requisicao HTTP, descobre o que
 * o cliente quer (pelo metodo e pelo caminho), chama o DAO e devolve a
 * resposta com o status certo.
 *
 * Repare quanta coisa um so metodo faz aqui: rota, CORS, status, JSON e
 * tratamento de erro. No Capitulo 06 (SOLID) isso vira um exemplo de classe
 * com responsabilidades demais, e no Capitulo 26 (Chain of Responsibility)
 * os filtros CORS, autenticacao e validacao viram uma fila organizada.
 */
public class ProdutoHandler implements HttpHandler {

    private final ProdutoDao dao = new ProdutoDao();

    @Override
    public void handle(HttpExchange troca) throws IOException {
        adicionarCors(troca);
        String metodo = troca.getRequestMethod();
        try {
            if ("OPTIONS".equals(metodo)) {
                responder(troca, 204, null);
                return;
            }

            // Caminho: /pratos  ou  /pratos/5
            String[] partes = troca.getRequestURI().getPath().split("/");
            Integer id = (partes.length >= 3 && !partes[2].isEmpty())
                ? Integer.valueOf(partes[2])
                : null;

            switch (metodo) {
                case "GET":
                    if (id == null) {
                        responder(troca, 200, Json.paraJson(dao.listarTodos()));
                    } else {
                        Produto p = dao.buscarPorId(id);
                        if (p == null) {
                            responder(troca, 404, erro("prato nao encontrado"));
                        } else {
                            responder(troca, 200, Json.paraJson(p));
                        }
                    }
                    break;

                case "POST": {
                    Produto novo = Json.paraProduto(ler(troca));
                    Produto criado = dao.inserir(novo);
                    responder(troca, 201, Json.paraJson(criado));
                    break;
                }

                case "PUT": {
                    if (id == null) {
                        responder(troca, 400, erro("informe o id do prato na URL"));
                        break;
                    }
                    Produto p = Json.paraProduto(ler(troca));
                    p.setId(id);
                    if (dao.atualizar(p)) {
                        responder(troca, 200, Json.paraJson(p));
                    } else {
                        responder(troca, 404, erro("prato nao encontrado"));
                    }
                    break;
                }

                case "DELETE": {
                    if (id == null) {
                        responder(troca, 400, erro("informe o id do prato na URL"));
                        break;
                    }
                    boolean removido = dao.remover(id);
                    responder(troca, removido ? 204 : 404,
                              removido ? null : erro("prato nao encontrado"));
                    break;
                }

                default:
                    responder(troca, 405, erro("metodo nao suportado"));
            }
        } catch (NumberFormatException e) {
            // id ou numero invalido no caminho ou no corpo
            responder(troca, 400, erro("dado invalido na requisicao"));
        } catch (Exception e) {
            // Nunca devolvemos a stack trace ao cliente: so um status e uma mensagem.
            responder(troca, 500, erro("erro interno no servidor"));
        }
    }

    private void adicionarCors(HttpExchange troca) {
        var cabecalhos = troca.getResponseHeaders();
        cabecalhos.add("Access-Control-Allow-Origin", "*");
        cabecalhos.add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        cabecalhos.add("Access-Control-Allow-Headers", "Content-Type");
    }

    private String ler(HttpExchange troca) throws IOException {
        return new String(troca.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
    }

    private String erro(String mensagem) {
        return "{\"erro\":\"" + mensagem + "\"}";
    }

    private void responder(HttpExchange troca, int status, String corpo) throws IOException {
        if (corpo == null) {
            troca.sendResponseHeaders(status, -1);
            troca.close();
            return;
        }
        byte[] bytes = corpo.getBytes(StandardCharsets.UTF_8);
        troca.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
        troca.sendResponseHeaders(status, bytes.length);
        try (OutputStream saida = troca.getResponseBody()) {
            saida.write(bytes);
        }
    }
}
