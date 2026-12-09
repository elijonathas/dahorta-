import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * O handler depois da refatoracao. Agora ele cuida so do HTTP:
 * rota, CORS, leitura do corpo, status e resposta. A regra de negocio
 * foi para o ProdutoServico, e o acesso ao banco, para o repositorio.
 *
 * Um motivo para mudar (mudou a forma de tratar HTTP) em vez de cinco.
 * Esse e o S do SOLID (SRP).
 */
public class ProdutoHandler implements HttpHandler {

    private final ProdutoServico servico;

    public ProdutoHandler(ProdutoServico servico) {
        this.servico = servico;
    }

    @Override
    public void handle(HttpExchange troca) throws IOException {
        adicionarCors(troca);
        String metodo = troca.getRequestMethod();
        try {
            if ("OPTIONS".equals(metodo)) {
                responder(troca, 204, null);
                return;
            }

            String[] partes = troca.getRequestURI().getPath().split("/");
            Integer id = (partes.length >= 3 && !partes[2].isEmpty())
                ? Integer.valueOf(partes[2])
                : null;

            switch (metodo) {
                case "GET":
                    if (id == null) {
                        responder(troca, 200, Json.paraJson(servico.listar()));
                    } else {
                        Produto p = servico.buscar(id);
                        if (p == null) {
                            responder(troca, 404, erro("prato nao encontrado"));
                        } else {
                            responder(troca, 200, Json.paraJson(p));
                        }
                    }
                    break;

                case "POST": {
                    Produto criado = servico.criar(Json.paraProduto(ler(troca)));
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
                    boolean ok = servico.atualizar(p);
                    responder(troca, ok ? 200 : 404,
                              ok ? Json.paraJson(p) : erro("prato nao encontrado"));
                    break;
                }

                case "DELETE": {
                    if (id == null) {
                        responder(troca, 400, erro("informe o id do prato na URL"));
                        break;
                    }
                    boolean ok = servico.remover(id);
                    responder(troca, ok ? 204 : 404,
                              ok ? null : erro("prato nao encontrado"));
                    break;
                }

                default:
                    responder(troca, 405, erro("metodo nao suportado"));
            }
        } catch (ValidacaoException e) {
            responder(troca, 400, erro(e.getMessage()));
        } catch (NumberFormatException e) {
            responder(troca, 400, erro("dado invalido na requisicao"));
        } catch (Exception e) {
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
