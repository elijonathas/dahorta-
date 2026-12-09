package com.dahorta.cap35_camadas_mvc.apresentacao;

import com.dahorta.cap35_camadas_mvc.aplicacao.CriarPedidoComando;
import com.dahorta.cap35_camadas_mvc.aplicacao.CriarPedidoServico;
import com.dahorta.cap35_camadas_mvc.aplicacao.ResumoPedido;
import java.util.List;

/**
 * Controlador na camada de apresentacao (MVC): traduz entrada e delega a aplicacao.
 */
public class PedidoController {
    private final CriarPedidoServico servico;

    public PedidoController(CriarPedidoServico servico) {
        this.servico = servico;
    }

    public ResumoPedido criar(String pedidoId, List<CriarPedidoComando.ItemSolicitado> itens) {
        return servico.executar(new CriarPedidoComando(pedidoId, itens));
    }
}
