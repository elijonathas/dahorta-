package com.dahorta.cap35_camadas_mvc.aplicacao;

import com.dahorta.cap35_camadas_mvc.dominio.CatalogoProdutos;
import com.dahorta.cap35_camadas_mvc.dominio.Pedido;
import com.dahorta.cap35_camadas_mvc.dominio.PedidoRepositorio;
import com.dahorta.cap35_camadas_mvc.dominio.Produto;

/**
 * Camada de aplicacao fina: coordena o caso de uso sem duplicar regras de dominio.
 */
public class CriarPedidoServico {
    private final CatalogoProdutos catalogo;
    private final PedidoRepositorio repositorio;

    public CriarPedidoServico(CatalogoProdutos catalogo, PedidoRepositorio repositorio) {
        this.catalogo = catalogo;
        this.repositorio = repositorio;
    }

    public ResumoPedido executar(CriarPedidoComando comando) {
        Pedido pedido = new Pedido(comando.pedidoId());
        for (CriarPedidoComando.ItemSolicitado reqItem : comando.itens()) {
            Produto produto = catalogo.porId(reqItem.produtoId())
                    .orElseThrow(() -> new IllegalArgumentException("Produto nao encontrado: " + reqItem.produtoId()));
            pedido.adicionarItem(produto, reqItem.quantidade());
        }
        repositorio.salvar(pedido);
        return new ResumoPedido(pedido.getId(), pedido.total());
    }
}
